package X;

import com.adobe.xmp.XMPException;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.w3c.dom.Attr;
import org.w3c.dom.DOMException;
import org.w3c.dom.Node;

/* renamed from: X.1Hsn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2375901Hsn {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(C2375881Hsl c2375881Hsl, String str, String str2) throws XMPException {
        if ("xml:lang".equals(str)) {
            str2 = C2372591HnS.LJ(str2);
        }
        c2375881Hsl.LIZLLL(new C2375881Hsl(str, str2, null));
    }

    public static int LIZLLL(Node node) {
        String localName = node.getLocalName();
        String namespaceURI = node.getNamespaceURI();
        if (namespaceURI == null && (("about".equals(localName) || "ID".equals(localName)) && (node instanceof Attr) && "http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(((Attr) node).getOwnerElement().getNamespaceURI()))) {
            namespaceURI = "http://www.w3.org/1999/02/22-rdf-syntax-ns#";
        }
        if (!"http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(namespaceURI)) {
            return 0;
        }
        if ("li".equals(localName)) {
            return 9;
        }
        if ("parseType".equals(localName)) {
            return 4;
        }
        if ("Description".equals(localName)) {
            return 8;
        }
        if ("about".equals(localName)) {
            return 3;
        }
        if ("resource".equals(localName)) {
            return 5;
        }
        if ("RDF".equals(localName)) {
            return 1;
        }
        if ("ID".equals(localName)) {
            return 2;
        }
        if ("nodeID".equals(localName)) {
            return 6;
        }
        if ("datatype".equals(localName)) {
            return 7;
        }
        if ("aboutEach".equals(localName)) {
            return 10;
        }
        if ("aboutEachPrefix".equals(localName)) {
            return 11;
        }
        return "bagID".equals(localName) ? 12 : 0;
    }

    public static boolean LJ(Node node) throws DOMException {
        if (node.getNodeType() != 3) {
            return false;
        }
        String nodeValue = node.getNodeValue();
        for (int i = 0; i < nodeValue.length(); i++) {
            if (!Character.isWhitespace(nodeValue.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static void LIZJ(C2375881Hsl c2375881Hsl) throws XMPException {
        int size;
        int i = 1;
        C2375881Hsl c2375881HslLJI = c2375881Hsl.LJI(1);
        if (c2375881HslLJI.LJIIIZ().LJII()) {
            if (!c2375881Hsl.LJIIIZ().LJII()) {
                C2375881Hsl c2375881HslLJIIJJI = c2375881HslLJI.LJIIJJI(1);
                c2375881HslLJI.LJIILLIIL(c2375881HslLJIIJJI);
                c2375881Hsl.LIZLLL(c2375881HslLJIIJJI);
            } else {
                throw new XMPException("Redundant xml:lang for rdf:value element", 203);
            }
        }
        while (true) {
            List list = c2375881HslLJI.e;
            if (list != null) {
                size = ((ArrayList) list).size();
            } else {
                size = 0;
            }
            if (i > size) {
                break;
            }
            c2375881Hsl.LIZLLL(c2375881HslLJI.LJIIJJI(i));
            i++;
        }
        for (int i2 = 2; i2 <= c2375881Hsl.LJIIIIZZ(); i2++) {
            c2375881Hsl.LIZLLL(c2375881Hsl.LJI(i2));
        }
        c2375881Hsl.j = false;
        c2375881Hsl.LJIIIZ().LJIIL(false);
        C2375991Hsw c2375991HswLJIIIZ = c2375881Hsl.LJIIIZ();
        C2375991Hsw c2375991HswLJIIIZ2 = c2375881HslLJI.LJIIIZ();
        if (c2375991HswLJIIIZ2 != null) {
            int i3 = c2375991HswLJIIIZ2.LIZ | c2375991HswLJIIIZ.LIZ;
            c2375991HswLJIIIZ.LIZIZ(i3);
            c2375991HswLJIIIZ.LIZ = i3;
        } else {
            c2375991HswLJIIIZ.getClass();
        }
        c2375881Hsl.b = c2375881HslLJI.b;
        c2375881Hsl.d = null;
        Iterator itLJIILJJIL = c2375881HslLJI.LJIILJJIL();
        while (itLJIILJJIL.hasNext()) {
            c2375881Hsl.LIZJ((C2375881Hsl) itLJIILJJIL.next());
        }
    }

    public static void LJI(C2375811Hse c2375811Hse, C2375881Hsl c2375881Hsl, Node node, boolean z) throws XMPException {
        C2375881Hsl c2375881HslLIZ = LIZ(c2375811Hse, c2375881Hsl, node, null, z);
        for (int i = 0; i < node.getAttributes().getLength(); i++) {
            Node nodeItem = node.getAttributes().item(i);
            if (!"xmlns".equals(nodeItem.getPrefix()) && (nodeItem.getPrefix() != null || !"xmlns".equals(nodeItem.getNodeName()))) {
                String namespaceURI = nodeItem.getNamespaceURI();
                String localName = nodeItem.getLocalName();
                if ("xml:lang".equals(nodeItem.getNodeName())) {
                    LIZIZ(c2375881HslLIZ, "xml:lang", nodeItem.getNodeValue());
                } else if (!"http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(namespaceURI) || (!"ID".equals(localName) && !"datatype".equals(localName))) {
                    throw new XMPException("Invalid attribute for literal property element", 202);
                }
            }
        }
        String strRelease = "";
        for (int i2 = 0; i2 < node.getChildNodes().getLength(); i2++) {
            Node nodeItem2 = node.getChildNodes().item(i2);
            if (nodeItem2.getNodeType() == 3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append(nodeItem2.getNodeValue());
                strRelease = StringBuilderCache.release(sb);
            } else {
                throw new XMPException("Invalid child of literal property element", 202);
            }
        }
        c2375881HslLIZ.b = strRelease;
    }

    public static void LJII(C2375811Hse c2375811Hse, C2375881Hsl c2375881Hsl, Node node, boolean z) {
        int iLIZLLL = LIZLLL(node);
        if (iLIZLLL != 8 && iLIZLLL != 0) {
            throw new XMPException("Node element must be rdf:Description or typed node", 202);
        }
        if (z && iLIZLLL == 0) {
            throw new XMPException("Top level typed node not allowed", 203);
        }
        char c = 0;
        for (int i = 0; i < node.getAttributes().getLength(); i++) {
            Node nodeItem = node.getAttributes().item(i);
            if (!"xmlns".equals(nodeItem.getPrefix()) && (nodeItem.getPrefix() != null || !"xmlns".equals(nodeItem.getNodeName()))) {
                int iLIZLLL2 = LIZLLL(nodeItem);
                if (iLIZLLL2 != 0) {
                    if (iLIZLLL2 != 6 && iLIZLLL2 != 2 && iLIZLLL2 != 3) {
                        throw new XMPException("Invalid nodeElement attribute", 202);
                    }
                    if (c <= 0) {
                        c = 1;
                        if (z && iLIZLLL2 == 3) {
                            String str = c2375881Hsl.a;
                            if (str != null && str.length() > 0) {
                                if (!c2375881Hsl.a.equals(nodeItem.getNodeValue())) {
                                    throw new XMPException("Mismatched top level rdf:about values", 203);
                                }
                            } else {
                                c2375881Hsl.a = nodeItem.getNodeValue();
                            }
                        }
                    } else {
                        throw new XMPException("Mutally exclusive about, ID, nodeID attributes", 202);
                    }
                } else {
                    LIZ(c2375811Hse, c2375881Hsl, nodeItem, nodeItem.getNodeValue(), z);
                }
            }
        }
        LJIIIIZZ(c2375811Hse, c2375881Hsl, node, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(X.C2375811Hse r18, X.C2375881Hsl r19, org.w3c.dom.Node r20, boolean r21) throws com.adobe.xmp.XMPException, org.w3c.dom.DOMException {
        /*
            Method dump skipped, instructions count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2375901Hsn.LJFF(X.1Hse, X.1Hsl, org.w3c.dom.Node, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIIZZ(X.C2375811Hse r14, X.C2375881Hsl r15, org.w3c.dom.Node r16, boolean r17) throws org.w3c.dom.DOMException, com.adobe.xmp.XMPException {
        /*
            Method dump skipped, instructions count: 901
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2375901Hsn.LJIIIIZZ(X.1Hse, X.1Hsl, org.w3c.dom.Node, boolean):void");
    }

    public static C2375881Hsl LIZ(C2375811Hse c2375811Hse, C2375881Hsl c2375881Hsl, Node node, String str, boolean z) throws XMPException {
        InterfaceC2376031Ht0 interfaceC2376031Ht0;
        String prefix;
        C2375931Hsq c2375931Hsq = C21742819wN.LIZ;
        String namespaceURI = node.getNamespaceURI();
        if (namespaceURI != null) {
            if ("http://purl.org/dc/1.1/".equals(namespaceURI)) {
                namespaceURI = "http://purl.org/dc/elements/1.1/";
            }
            String strLIZ = c2375931Hsq.LIZ(namespaceURI);
            if (strLIZ == null) {
                if (node.getPrefix() == null) {
                    prefix = "_dflt";
                } else {
                    prefix = node.getPrefix();
                }
                strLIZ = c2375931Hsq.LIZLLL(namespaceURI, prefix);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZ);
            sb.append(node.getLocalName());
            String strRelease = StringBuilderCache.release(sb);
            C2375991Hsw c2375991Hsw = new C2375991Hsw();
            boolean z2 = false;
            if (z) {
                c2375881Hsl = C2375921Hsp.LJ(c2375811Hse.a, namespaceURI, "_dflt", true);
                c2375881Hsl.g = false;
                synchronized (c2375931Hsq) {
                    interfaceC2376031Ht0 = (InterfaceC2376031Ht0) ((HashMap) c2375931Hsq.LIZJ).get(strRelease);
                }
                if (interfaceC2376031Ht0 != null) {
                    c2375811Hse.a.h = true;
                    c2375881Hsl.h = true;
                    z2 = true;
                }
            }
            boolean zEquals = "rdf:li".equals(strRelease);
            boolean zEquals2 = "rdf:value".equals(strRelease);
            C2375881Hsl c2375881Hsl2 = new C2375881Hsl(strRelease, str, c2375991Hsw);
            c2375881Hsl2.i = z2;
            if (!zEquals2) {
                c2375881Hsl.LIZJ(c2375881Hsl2);
            } else {
                c2375881Hsl.LIZIZ(1, c2375881Hsl2);
                if (!z && c2375881Hsl.LJIIIZ().LIZLLL(256)) {
                    c2375881Hsl.j = true;
                } else {
                    throw new XMPException("Misplaced rdf:value element", 202);
                }
            }
            if (zEquals) {
                if (c2375881Hsl.LJIIIZ().LJIIIIZZ()) {
                    c2375881Hsl2.a = "[]";
                } else {
                    throw new XMPException("Misplaced rdf:li element", 202);
                }
            }
            return c2375881Hsl2;
        }
        throw new XMPException("XML namespace required for all elements and attributes", 202);
    }
}
