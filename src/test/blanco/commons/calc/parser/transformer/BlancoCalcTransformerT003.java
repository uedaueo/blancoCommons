/*
 * blanco Framework
 * Copyright (C) 2004-2009 IGA Tosiki
 * 
 * This library is free software; you can redistribute it and/or
 * modify it under the terms of the GNU Lesser General Public
 * License as published by the Free Software Foundation; either
 * version 2.1 of the License, or (at your option) any later version.
 */
/*******************************************************************************
 * Copyright (c) 2009 IGA Tosiki, NTT DATA BUSINESS BRAINS Corp.
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License v1.0
 * which accompanies this distribution, and is available at
 * http://www.eclipse.org/legal/epl-v10.html
 *
 * Contributors:
 *    IGA Tosiki (NTT DATA BUSINESS BRAINS Corp.) - initial API and implementation
 *******************************************************************************/
package blanco.commons.calc.parser.transformer;

import blanco.commons.calc.parser.BlancoCalcTransformer;
import junit.framework.TestCase;

import java.io.*;

/**
 * blancoResourceBundle <br>
 * Auto-generates property files and resource bundle accessor Java source code from meta information.<br>
 *
 * Inputs meta information and outputs XML (converts to XML).<br>
 *
 *If there are two <propertydata><propertydata/> in "CarecoApiTest process definition Common", they will be inserted in a new line.
 *
 * @author IGA Tosiki
 */
public class BlancoCalcTransformerT003 extends TestCase {

    public void testBlancoCalcTransformer() throws Exception {
        new File("tmp/test/calc/parser/transformer").mkdirs();

        InputStream inStream = null;
        OutputStream outStream = null;
        InputStream inStreamDef = null;
        OutputStream outStreamExcel = null;
        try {
            inStream = new BufferedInputStream(new FileInputStream(
                    "./test/calc/parser/transformer/templateT003.xlsx"));
            outStream = new BufferedOutputStream(new FileOutputStream(
                    "./tmp/test/calc/parser/transformer/t003x.out.xml"));
            inStreamDef = new BufferedInputStream(new FileInputStream(
                    "./test/calc/parser/transformer/BlancoCarecoApiTestMeta2MetaT003.xml"));
            outStreamExcel = new BufferedOutputStream(new FileOutputStream(
                    "./tmp/test/calc/parser/transformer/t003x.out.xlsx"));

            new BlancoCalcTransformer().process(inStreamDef, inStream, outStream, outStreamExcel);
            outStream.flush();
        } finally {
            if (inStream != null) {
                inStream.close();
            }
            if (outStream != null) {
                outStream.close();
            }
            if (inStreamDef != null) {
                inStreamDef.close();
            }
            if (outStreamExcel != null) {
                outStreamExcel.close();
            }
        }
    }
}