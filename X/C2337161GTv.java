package X;

import java.security.SecureRandom;
import kotlin.jvm.JvmStatic;

/* renamed from: X.1GTv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2337161GTv {
    @JvmStatic
    public static boolean LIZ(int i) {
        if (C1GU1.LIZ || i >= 100) {
            return true;
        }
        if (i > 0 && new SecureRandom().nextInt(100) < i) {
            return true;
        }
        return false;
    }
}
