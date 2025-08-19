package X;

import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS415S0000000_2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AtS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C281230AtS extends C1627510sLS {
    public static final /* synthetic */ int g = 0;
    public int b = -1;
    public long c = -1;
    public int d = -1;
    public boolean e;
    public C281260AtV f;

    @JvmStatic
    public static final void LLFFF(FragmentActivity fragmentActivity) {
        AFLambdaS415S0000000_2 logger = AFLambdaS415S0000000_2.get$arr$(8);
        Intrinsics.checkNotNullParameter(logger, "logger");
        if (C281180AtN.LIZ() && C281180AtN.LIZLLL() == null && fragmentActivity != null) {
            C183P.LIZLLL("LandscapeLiveMonitor", C183P.LIZJ(fragmentActivity, null).LIZ(C281190AtO.class));
            C281190AtO c281190AtOLIZLLL = C281180AtN.LIZLLL();
            if (c281190AtOLIZLLL != null) {
                c281190AtOLIZLLL.j = logger;
            }
        }
        if (C281240AtT.LIZJ() == null && fragmentActivity != null) {
            C183P.LIZLLL("PreRoomInfoContext", C183P.LIZJ(fragmentActivity, null).LIZ(C281230AtS.class));
        }
    }

    @JvmStatic
    public static final void Zk1(int i, long j) {
        C281230AtS c281230AtSLIZJ = C281240AtT.LIZJ();
        int i2 = 1;
        if (c281230AtSLIZJ != null && j == c281230AtSLIZJ.c) {
            if (i == 1) {
                i2 = 0;
            }
            C281230AtS c281230AtSLIZJ2 = C281240AtT.LIZJ();
            if (c281230AtSLIZJ2 != null) {
                c281230AtSLIZJ2.d = i2;
            }
        }
    }
}
