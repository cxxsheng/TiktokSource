package X;

import java.security.SecureRandom;

/* renamed from: X.14wW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20469714wW {
    public static boolean LIZ(int i) {
        if (i <= 0) {
            return false;
        }
        if (i < 10000 && new SecureRandom().nextInt(10000) >= i) {
            return false;
        }
        return true;
    }
}
