package com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.setting;

import X.AbstractC1456370ntQ;
import X.C1456390ntS;
import X.C1456410ntU;
import X.C1456980nuP;
import X.C1457010nuS;
import X.C1457030nuU;
import X.C1459130nxs;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class FloatWindowSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(103));

    public static C1456980nuP LJ() {
        return (C1456980nuP) LIZ.getValue();
    }

    @JvmStatic
    public static final int LJII() {
        return LJ().LJII().LJ();
    }

    @JvmStatic
    public static final C1457010nuS LIZLLL() {
        C1457010nuS c1457010nuSLIZ = LJ().LJII().LIZ();
        if (c1457010nuSLIZ == null) {
            return new C1457010nuS(50, 30, 80);
        }
        return c1457010nuSLIZ;
    }

    @JvmStatic
    public static final boolean LJFF() {
        if (LJ().LJII().LJFF() == 2) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJI() {
        if (LJ().LJII().LJFF() == 3) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void LJIIIIZZ(TextView textView) {
        if (LJFF() && LJ().LIZJ() && textView != null) {
            textView.setShadowLayer(1.0f, 1.0f, 1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57000000"));
        }
    }

    @JvmStatic
    public static final C1459130nxs LIZJ(AbstractC1456370ntQ state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (Intrinsics.areEqual(state, C1456410ntU.LIZ)) {
            return LIZIZ(2);
        }
        if (Intrinsics.areEqual(state, C1456390ntS.LIZ)) {
            return LIZIZ(1);
        }
        return LIZ(1);
    }

    public static C1459130nxs LIZ(int i) {
        if (i == 2) {
            return new C1459130nxs("default", 800L, 1000L, 2000L, PageSessionHandleDelay.DEFAULT, 500L, 64);
        }
        if (i == 1) {
            if (LJFF()) {
                return new C1459130nxs("default", 800L, 1000L, 2000L, 8000L, 500L, 64);
            }
            return new C1459130nxs("default", 800L, 1000L, 2000L, 0L, 500L, 64);
        }
        return new C1459130nxs("default", 800L, 1000L, 2000L, 0L, 500L, 64);
    }

    @JvmStatic
    public static final C1459130nxs LIZIZ(int i) {
        Object next;
        Iterator<T> it = LJ().LJII().LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                C1457030nuU c1457030nuU = (C1457030nuU) next;
                if (c1457030nuU.LJ() == i && c1457030nuU.LIZIZ() != 0 && c1457030nuU.LIZLLL() != 0 && c1457030nuU.LJFF() != 0 && c1457030nuU.LJI() != 0) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1457030nuU c1457030nuU2 = (C1457030nuU) next;
        if (c1457030nuU2 == null) {
            return LIZ(i);
        }
        return new C1459130nxs("dynamic", c1457030nuU2.LIZIZ(), c1457030nuU2.LIZLLL(), c1457030nuU2.LJFF(), c1457030nuU2.LIZ(), c1457030nuU2.LJI(), 64);
    }
}
