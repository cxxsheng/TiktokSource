package X;

import com.adobe.xmp.XMPException;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Document;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

/* renamed from: X.1Hsm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2375891Hsm {
    public static final Object LIZ = new Object();
    public static final DocumentBuilderFactory LIZIZ;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object[] LIZ(org.w3c.dom.Node r7, boolean r8, java.lang.Object[] r9) {
        /*
            org.w3c.dom.NodeList r3 = r7.getChildNodes()
            r2 = 0
            r1 = 0
        L6:
            int r0 = r3.getLength()
            if (r1 >= r0) goto L86
            org.w3c.dom.Node r4 = r3.item(r1)
            short r0 = r4.getNodeType()
            r7 = 7
            if (r7 != r0) goto L31
            r6 = r4
            org.w3c.dom.ProcessingInstruction r6 = (org.w3c.dom.ProcessingInstruction) r6
            java.lang.String r5 = r6.getTarget()
            java.lang.String r0 = "xpacket"
            boolean r0 = r0.equals(r5)
            if (r0 == 0) goto L31
            r4 = 2
            java.lang.String r0 = r6.getData()
            r9[r4] = r0
        L2e:
            int r1 = r1 + 1
            goto L6
        L31:
            r5 = 3
            short r0 = r4.getNodeType()
            if (r5 == r0) goto L2e
            short r0 = r4.getNodeType()
            if (r7 == r0) goto L2e
            java.lang.String r5 = r4.getNamespaceURI()
            java.lang.String r6 = r4.getLocalName()
            java.lang.String r0 = "xmpmeta"
            boolean r0 = r0.equals(r6)
            if (r0 != 0) goto L58
            java.lang.String r0 = "xapmeta"
            boolean r0 = r0.equals(r6)
            if (r0 == 0) goto L65
        L58:
            java.lang.String r0 = "adobe:ns:meta/"
            boolean r0 = r0.equals(r5)
            if (r0 == 0) goto L65
            java.lang.Object[] r0 = LIZ(r4, r2, r9)
            return r0
        L65:
            if (r8 != 0) goto L7f
            java.lang.String r0 = "RDF"
            boolean r0 = r0.equals(r6)
            if (r0 == 0) goto L7f
            java.lang.String r0 = "http://www.w3.org/1999/02/22-rdf-syntax-ns#"
            boolean r0 = r0.equals(r5)
            if (r0 == 0) goto L7f
            r9[r2] = r4
            java.lang.Object r1 = X.C2375891Hsm.LIZ
            r0 = 1
            r9[r0] = r1
            return r9
        L7f:
            java.lang.Object[] r0 = LIZ(r4, r8, r9)
            if (r0 == 0) goto L2e
            return r0
        L86:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2375891Hsm.LIZ(org.w3c.dom.Node, boolean, java.lang.Object[]):java.lang.Object[]");
    }

    public static Document LIZJ(InputSource inputSource) throws ParserConfigurationException, XMPException {
        try {
            DocumentBuilder documentBuilderNewDocumentBuilder = LIZIZ.newDocumentBuilder();
            documentBuilderNewDocumentBuilder.setErrorHandler(null);
            return documentBuilderNewDocumentBuilder.parse(inputSource);
        } catch (IOException e) {
            throw new XMPException("Error reading the XML-file", 204, e);
        } catch (ParserConfigurationException e2) {
            throw new XMPException("XML Parser not correctly configured", 0, e2);
        } catch (SAXException e3) {
            throw new XMPException("XML parsing failure", 201, e3);
        }
    }

    static {
        DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
        documentBuilderFactoryNewInstance.setNamespaceAware(true);
        documentBuilderFactoryNewInstance.setIgnoringComments(true);
        try {
            documentBuilderFactoryNewInstance.setFeature("http://javax.xml.XMLConstants/feature/secure-processing", true);
            documentBuilderFactoryNewInstance.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            documentBuilderFactoryNewInstance.setFeature("http://xml.org/sax/features/external-general-entities", false);
            documentBuilderFactoryNewInstance.setFeature("http://xerces.apache.org/xerces2-j/features.html#disallow-doctype-decl", false);
            documentBuilderFactoryNewInstance.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
            documentBuilderFactoryNewInstance.setFeature("http://xerces.apache.org/xerces2-j/features.html#external-parameter-entities", false);
            documentBuilderFactoryNewInstance.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
            documentBuilderFactoryNewInstance.setXIncludeAware(false);
            documentBuilderFactoryNewInstance.setExpandEntityReferences(false);
        } catch (Exception unused) {
        }
        LIZIZ = documentBuilderFactoryNewInstance;
    }

    /* JADX WARN: Removed duplicated region for block: B:265:0x03c1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0382 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.1Hsv, X.1Ht2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C2375811Hse LIZIZ(java.lang.Object r16) throws javax.xml.parsers.ParserConfigurationException, com.adobe.xmp.XMPException {
        /*
            Method dump skipped, instructions count: 1187
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2375891Hsm.LIZIZ(java.lang.Object):X.1Hse");
    }

    public static Document LIZLLL(C1292100jcT c1292100jcT, C2376051Ht2 c2376051Ht2) throws XMPException {
        InputSource inputSource = new InputSource(new ByteArrayInputStream(c1292100jcT.LIZ, 0, c1292100jcT.LIZIZ));
        try {
            if (c2376051Ht2.LIZLLL(64)) {
                try {
                    LIZIZ.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
                } catch (Throwable unused) {
                }
            }
            return LIZJ(inputSource);
        } catch (XMPException e) {
            if (e.getErrorCode() != 201 && e.getErrorCode() != 204) {
                throw e;
            }
            if (c2376051Ht2.LIZLLL(16) && "UTF-8".equals(c1292100jcT.LIZIZ())) {
                byte[] bArr = new byte[8];
                C1292100jcT c1292100jcT2 = new C1292100jcT((c1292100jcT.LIZIZ * 4) / 3);
                int i = 0;
                char c = 0;
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    int i4 = c1292100jcT.LIZIZ;
                    if (i < i4) {
                        if (i < i4) {
                            int i5 = c1292100jcT.LIZ[i] & 255;
                            if (c != 11) {
                                if (i5 < 127) {
                                    byte b = (byte) i5;
                                    c1292100jcT2.LIZ(c1292100jcT2.LIZIZ + 1);
                                    byte[] bArr2 = c1292100jcT2.LIZ;
                                    int i6 = c1292100jcT2.LIZIZ;
                                    c1292100jcT2.LIZIZ = i6 + 1;
                                    bArr2[i6] = b;
                                } else if (i5 >= 192) {
                                    i3 = -1;
                                    for (int i7 = i5; i3 < 8 && (i7 & 128) == 128; i7 <<= 1) {
                                        i3++;
                                    }
                                    bArr[i2] = (byte) i5;
                                    i2++;
                                    c = 11;
                                } else {
                                    byte[] bArrLIZ = C1780380wK1.LIZ((byte) i5);
                                    int length = bArrLIZ.length;
                                    c1292100jcT2.LIZ(c1292100jcT2.LIZIZ + length);
                                    System.arraycopy(bArrLIZ, 0, c1292100jcT2.LIZ, c1292100jcT2.LIZIZ, length);
                                    c1292100jcT2.LIZIZ += length;
                                }
                            } else {
                                if (i3 > 0 && (i5 & 192) == 128) {
                                    int i8 = i2 + 1;
                                    bArr[i2] = (byte) i5;
                                    i3--;
                                    if (i3 == 0) {
                                        c1292100jcT2.LIZ(c1292100jcT2.LIZIZ + i8);
                                        System.arraycopy(bArr, 0, c1292100jcT2.LIZ, c1292100jcT2.LIZIZ, i8);
                                        c1292100jcT2.LIZIZ += i8;
                                    } else {
                                        i2 = i8;
                                    }
                                } else {
                                    byte[] bArrLIZ2 = C1780380wK1.LIZ(bArr[0]);
                                    int length2 = bArrLIZ2.length;
                                    c1292100jcT2.LIZ(c1292100jcT2.LIZIZ + length2);
                                    System.arraycopy(bArrLIZ2, 0, c1292100jcT2.LIZ, c1292100jcT2.LIZIZ, length2);
                                    c1292100jcT2.LIZIZ += length2;
                                    i -= i2;
                                }
                                c = 0;
                                i2 = 0;
                            }
                            i++;
                        } else {
                            throw new IndexOutOfBoundsException("The index exceeds the valid buffer area");
                        }
                    } else {
                        if (c == 11) {
                            for (int i9 = 0; i9 < i2; i9++) {
                                byte[] bArrLIZ3 = C1780380wK1.LIZ(bArr[i9]);
                                int length3 = bArrLIZ3.length;
                                c1292100jcT2.LIZ(c1292100jcT2.LIZIZ + length3);
                                System.arraycopy(bArrLIZ3, 0, c1292100jcT2.LIZ, c1292100jcT2.LIZIZ, length3);
                                c1292100jcT2.LIZIZ += length3;
                            }
                        }
                        c1292100jcT = c1292100jcT2;
                    }
                }
            }
            if (c2376051Ht2.LIZLLL(8)) {
                try {
                    return LIZJ(new InputSource(new C2372601HnT(new InputStreamReader(new ByteArrayInputStream(c1292100jcT.LIZ, 0, c1292100jcT.LIZIZ), c1292100jcT.LIZIZ()))));
                } catch (UnsupportedEncodingException unused2) {
                    throw new XMPException("Unsupported Encoding", 9, e);
                }
            }
            return LIZJ(new InputSource(new ByteArrayInputStream(c1292100jcT.LIZ, 0, c1292100jcT.LIZIZ)));
        }
    }
}
