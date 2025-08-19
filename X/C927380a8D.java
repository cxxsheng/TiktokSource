package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("live_external_room_opt")
/* renamed from: X.0a8D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C927380a8D {
    public static final C927390a8E LIZ;

    public static boolean LIZJ() {
        C927390a8E c927390a8E = LIZ;
        if (c927390a8E != null) {
            return c927390a8E.LJII();
        }
        return false;
    }

    static {
        C927390a8E c927390a8E = new C927390a8E();
        C927390a8E c927390a8E2 = (C927390a8E) ABManager.getInstance().getValueSafely(true, "live_external_room_opt", 31744, C927390a8E.class, c927390a8E);
        if (c927390a8E2 != null) {
            c927390a8E = c927390a8E2;
        }
        LIZ = c927390a8E;
    }

    public static boolean LIZ() {
        C927390a8E c927390a8E;
        if (!LIZJ() || (c927390a8E = LIZ) == null || !c927390a8E.LIZLLL()) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ() {
        C927390a8E c927390a8E;
        if (!LIZJ() || !LIZ() || (c927390a8E = LIZ) == null || !c927390a8E.LJFF()) {
            return false;
        }
        return true;
    }
}
