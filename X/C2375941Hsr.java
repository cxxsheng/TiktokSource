package X;

import com.adobe.xmp.XMPException;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Hsr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2375941Hsr {
    public static void LIZIZ(String str) throws XMPException {
        int iIndexOf = str.indexOf(58);
        if (iIndexOf > 0) {
            String strSubstring = str.substring(0, iIndexOf);
            if (C2372591HnS.LIZLLL(strSubstring)) {
                if (C21742819wN.LIZ.LIZIZ(strSubstring) != null) {
                    return;
                } else {
                    throw new XMPException("Unknown namespace prefix for qualified name", 102);
                }
            }
        }
        throw new XMPException("Ill-formed qualified name", 102);
    }

    public static void LIZJ(String str) throws XMPException {
        if (str.length() <= 0 || C2372591HnS.LIZJ(str.charAt(0))) {
            for (int i = 1; i < str.length(); i++) {
                if (C2372591HnS.LIZIZ(str.charAt(i))) {
                }
            }
            return;
        }
        throw new XMPException("Bad XML name", 102);
    }

    public static String LIZLLL(String str, String str2) throws XMPException {
        if (str != null && str.length() != 0) {
            if (str2.charAt(0) != '?' && str2.charAt(0) != '@') {
                if (str2.indexOf(47) < 0 && str2.indexOf(91) < 0) {
                    C2375931Hsq c2375931Hsq = C21742819wN.LIZ;
                    String strLIZ = c2375931Hsq.LIZ(str);
                    if (strLIZ != null) {
                        int iIndexOf = str2.indexOf(58);
                        if (iIndexOf < 0) {
                            LIZJ(str2);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(strLIZ);
                            sb.append(str2);
                            return StringBuilderCache.release(sb);
                        }
                        LIZJ(str2.substring(0, iIndexOf));
                        LIZJ(str2.substring(iIndexOf));
                        String strSubstring = str2.substring(0, iIndexOf + 1);
                        String strLIZ2 = c2375931Hsq.LIZ(str);
                        if (strLIZ2 != null) {
                            if (strSubstring.equals(strLIZ2)) {
                                return str2;
                            }
                            throw new XMPException("Schema namespace URI and prefix mismatch", 101);
                        }
                        throw new XMPException("Unknown schema namespace prefix", 101);
                    }
                    throw new XMPException("Unregistered schema namespace URI", 101);
                }
                throw new XMPException("Top level name must be simple", 102);
            }
            throw new XMPException("Top level name must not be a qualifier", 102);
        }
        throw new XMPException("Schema namespace URI is required", 101);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C2375851Hsi LIZ(java.lang.String r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 874
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2375941Hsr.LIZ(java.lang.String, java.lang.String):X.1Hsi");
    }
}
