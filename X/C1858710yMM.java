package X;

import com.bytedance.im.core.proto.ConsultConversationRole;

/* renamed from: X.0yMM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1858710yMM {
    public static final int LIZ = ConsultConversationRole.Customer.getValue();
    public static final int LIZIZ = ConsultConversationRole.Staff.getValue();
    public static final int LIZJ = ConsultConversationRole.Robot.getValue();

    public static boolean LIZ(int i) {
        if (LIZ == i) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ(int i) {
        if (LIZIZ == i) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(int i) {
        if (i != LIZ && i != LIZIZ) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL(int i) {
        if (LIZIZ != i && LIZJ != i) {
            return false;
        }
        return true;
    }
}
