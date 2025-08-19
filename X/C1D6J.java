package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D6J, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D6J {
    public static final /* synthetic */ int LIZ = 0;

    public static C1D6Y LIZIZ() {
        C1D6Y c1d6y;
        C1D6Q c1d6qLIZ = C1D6N.LIZJ.LIZ();
        if (c1d6qLIZ != null && (c1d6y = c1d6qLIZ.LIZJ) != null) {
            return c1d6y;
        }
        return new C1D6Y() { // from class: X.1D6W
            @Override // X.C1D6Y
            public final void LIZ(int i, String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }
        };
    }

    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        LIZIZ().LIZ(6, msg);
    }

    public static void LIZLLL(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        LIZIZ().LIZ(4, msg);
    }

    public static void LIZJ(C2254471D5u ruleConfig, String msg) {
        Intrinsics.checkNotNullParameter(ruleConfig, "ruleConfig");
        Intrinsics.checkNotNullParameter(msg, "msg");
        LIZLLL(LJFF(ruleConfig, msg));
    }

    public static void LJ(C2254471D5u ruleConfig, String msg) {
        Intrinsics.checkNotNullParameter(ruleConfig, "ruleConfig");
        Intrinsics.checkNotNullParameter(msg, "msg");
        String msg2 = LJFF(ruleConfig, msg);
        Intrinsics.checkNotNullParameter(msg2, "msg");
        LIZIZ().LIZ(5, msg2);
    }

    public static String LJFF(C2254471D5u c2254471D5u, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("beat_");
        sb.append(c2254471D5u.LIZ.LIZ);
        sb.append(": strategy=");
        sb.append(c2254471D5u.LIZJ.LIZ);
        sb.append(", id=");
        sb.append(c2254471D5u.LIZIZ);
        sb.append(", ");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
