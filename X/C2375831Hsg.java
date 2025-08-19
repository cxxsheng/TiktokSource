package X;

import com.adobe.xmp.XMPException;

/* renamed from: X.1Hsg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2375831Hsg {
    public static void LIZ(String str) throws XMPException {
        if (str == null || str.length() == 0) {
            throw new XMPException("Empty array name", 4);
        }
    }

    public static void LIZIZ(String str) throws XMPException {
        if (str == null || str.length() == 0) {
            throw new XMPException("Empty property name", 4);
        }
    }

    public static void LIZJ(String str) throws XMPException {
        if (str == null || str.length() == 0) {
            throw new XMPException("Empty schema namespace URI", 4);
        }
    }
}
