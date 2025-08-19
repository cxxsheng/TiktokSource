package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@ABKey("argus_security")
/* renamed from: X.0WNA, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WNA {

    @Group
    public static final C0WNB LIZ = new C0WNB();

    public static C0WNB LIZ() {
        ABManager aBManager = ABManager.getInstance();
        C0WNB c0wnb = LIZ;
        C0WNB c0wnb2 = (C0WNB) aBManager.getValueSafely(true, "argus_security", 31744, C0WNB.class, c0wnb);
        if (c0wnb2 != null) {
            return c0wnb2;
        }
        return c0wnb;
    }

    @JvmStatic
    public static final boolean LIZIZ(HostLancetType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        C0WNB c0wnbLIZ = LIZ();
        switch (C0WN3.LIZ[type.ordinal()]) {
            case 1:
                return c0wnbLIZ.LJ();
            case 2:
                return c0wnbLIZ.LJII();
            case 3:
                return c0wnbLIZ.LJIIIIZZ();
            case 4:
                return c0wnbLIZ.LJIIIZ();
            case 5:
                return c0wnbLIZ.LJI();
            case 6:
                return c0wnbLIZ.LJFF();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
