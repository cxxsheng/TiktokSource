package X;

import com.adobe.xmp.XMPException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.1Hss, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2375951Hss {
    public static Map LIZ = new HashMap();

    static {
        C2375991Hsw c2375991Hsw = new C2375991Hsw();
        c2375991Hsw.LJI(512, true);
        ((HashMap) LIZ).put("dc:contributor", c2375991Hsw);
        ((HashMap) LIZ).put("dc:language", c2375991Hsw);
        ((HashMap) LIZ).put("dc:publisher", c2375991Hsw);
        ((HashMap) LIZ).put("dc:relation", c2375991Hsw);
        ((HashMap) LIZ).put("dc:subject", c2375991Hsw);
        ((HashMap) LIZ).put("dc:type", c2375991Hsw);
        C2375991Hsw c2375991Hsw2 = new C2375991Hsw();
        c2375991Hsw2.LJI(512, true);
        c2375991Hsw2.LJI(1024, true);
        ((HashMap) LIZ).put("dc:creator", c2375991Hsw2);
        ((HashMap) LIZ).put("dc:date", c2375991Hsw2);
        C2375991Hsw c2375991Hsw3 = new C2375991Hsw();
        c2375991Hsw3.LJI(512, true);
        c2375991Hsw3.LJI(1024, true);
        c2375991Hsw3.LJI(2048, true);
        c2375991Hsw3.LJI(4096, true);
        ((HashMap) LIZ).put("dc:description", c2375991Hsw3);
        ((HashMap) LIZ).put("dc:rights", c2375991Hsw3);
        ((HashMap) LIZ).put("dc:title", c2375991Hsw3);
    }

    public static void LIZIZ(C2375881Hsl c2375881Hsl) throws XMPException {
        if (c2375881Hsl.LJIIIZ().LJIIIIZZ()) {
            C2375991Hsw c2375991HswLJIIIZ = c2375881Hsl.LJIIIZ();
            c2375991HswLJIIIZ.LJI(1024, true);
            c2375991HswLJIIIZ.LJI(2048, true);
            c2375991HswLJIIIZ.LJI(4096, true);
            Iterator itLJIILJJIL = c2375881Hsl.LJIILJJIL();
            while (itLJIILJJIL.hasNext()) {
                C2375881Hsl c2375881Hsl2 = (C2375881Hsl) itLJIILJJIL.next();
                if (!c2375881Hsl2.LJIIIZ().LJIIJ()) {
                    if (!c2375881Hsl2.LJIIIZ().LJII()) {
                        String str = c2375881Hsl2.b;
                        if (str != null && str.length() != 0) {
                            c2375881Hsl2.LIZLLL(new C2375881Hsl("xml:lang", "x-repair", null));
                        }
                    }
                }
                itLJIILJJIL.remove();
            }
        }
    }

    public static void LIZJ(Iterator it, C2375881Hsl c2375881Hsl, C2375881Hsl c2375881Hsl2) throws XMPException {
        if (c2375881Hsl2.LJIIIZ().LJIIIZ()) {
            if (!c2375881Hsl.LJIIIZ().LJII()) {
                c2375881Hsl.LIZLLL(new C2375881Hsl("xml:lang", "x-default", null));
            } else {
                throw new XMPException("Alias to x-default already has a language qualifier", 203);
            }
        }
        it.remove();
        c2375881Hsl.a = "[]";
        c2375881Hsl2.LIZJ(c2375881Hsl);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0047, code lost:
    
        if (r1 == r0) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(X.C2375881Hsl r5, X.C2375881Hsl r6, boolean r7) throws com.adobe.xmp.XMPException {
        /*
            java.lang.String r1 = r5.b
            java.lang.String r0 = r6.b
            boolean r0 = r1.equals(r0)
            r3 = 203(0xcb, float:2.84E-43)
            java.lang.String r2 = "Mismatch between alias and base nodes"
            if (r0 == 0) goto L9c
            int r1 = r5.LJIIIIZZ()
            int r0 = r6.LJIIIIZZ()
            if (r1 != r0) goto L9c
            r4 = 0
            if (r7 != 0) goto L49
            java.lang.String r1 = r5.a
            java.lang.String r0 = r6.a
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L96
            X.1Hsw r1 = r5.LJIIIZ()
            X.1Hsw r0 = r6.LJIIIZ()
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L96
            java.util.List r0 = r5.e
            if (r0 == 0) goto L6f
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r1 = r0.size()
        L3d:
            java.util.List r0 = r6.e
            if (r0 == 0) goto L6d
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
        L47:
            if (r1 != r0) goto L96
        L49:
            java.util.Iterator r3 = r5.LJIILJJIL()
            java.util.Iterator r2 = r6.LJIILJJIL()
        L51:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L71
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L71
            java.lang.Object r1 = r3.next()
            X.1Hsl r1 = (X.C2375881Hsl) r1
            java.lang.Object r0 = r2.next()
            X.1Hsl r0 = (X.C2375881Hsl) r0
            LIZ(r1, r0, r4)
            goto L51
        L6d:
            r0 = 0
            goto L47
        L6f:
            r1 = 0
            goto L3d
        L71:
            java.util.Iterator r3 = r5.LJIILL()
            java.util.Iterator r2 = r6.LJIILL()
        L79:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L95
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L95
            java.lang.Object r1 = r3.next()
            X.1Hsl r1 = (X.C2375881Hsl) r1
            java.lang.Object r0 = r2.next()
            X.1Hsl r0 = (X.C2375881Hsl) r0
            LIZ(r1, r0, r4)
            goto L79
        L95:
            return
        L96:
            com.adobe.xmp.XMPException r0 = new com.adobe.xmp.XMPException
            r0.<init>(r2, r3)
            throw r0
        L9c:
            com.adobe.xmp.XMPException r0 = new com.adobe.xmp.XMPException
            r0.<init>(r2, r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2375951Hss.LIZ(X.1Hsl, X.1Hsl, boolean):void");
    }
}
