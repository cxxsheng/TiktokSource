package X;

import java.io.UnsupportedEncodingException;

/* renamed from: X.0wK1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1780380wK1 {
    public static byte[] LIZ(byte b) {
        int i = b & 255;
        if (i >= 128) {
            try {
                return (i == 129 || i == 141 || i == 143 || i == 144 || i == 157) ? new byte[]{32} : new String(new byte[]{b}, "cp1252").getBytes("UTF-8");
            } catch (UnsupportedEncodingException unused) {
            }
        }
        return new byte[]{b};
    }
}
