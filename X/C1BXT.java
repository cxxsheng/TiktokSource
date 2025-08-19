package X;

import android.graphics.Color;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.homepage.tab.IHomePageTabConfigApi;
import com.ss.android.ugc.aweme.homepage.tab.defaultimpl.HomePageTabConfigApiDefaultImpl;
import com.ss.android.ugc.aweme.lego.experiment.EnvExperiment;
import kotlin.jvm.internal.Intrinsics;

@ABKey("homepage_tab_ui_config")
/* renamed from: X.1BXT, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BXT {

    @Group("首页tab文字样式")
    public static C1BXR LIZ;
    public static Boolean LIZIZ;

    public static C1BXR LIZ() {
        C1BXR c1bxr = LIZ;
        if (c1bxr != null) {
            return c1bxr;
        }
        C1BXR c1bxr2 = (C1BXR) ABManager.getInstance().getValueSafely(true, "homepage_tab_ui_config", 31744, C1BXR.class, LIZ);
        LIZ = c1bxr2;
        return c1bxr2;
    }

    public static float LIZIZ(String str) {
        return Color.alpha(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str)) / 255.0f;
    }

    public static int LIZJ(String str) {
        return (int) (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str) | EnvExperiment.NORMAL_THREAD_COUNT_MASK);
    }

    public static C1BXS LIZLLL(C1BXV c1bxv) {
        C1BXU c1bxuLIZLLL;
        C1BXU c1bxu;
        boolean z;
        C1BXU c1bxuLJ = null;
        if (c1bxv != null) {
            c1bxuLIZLLL = c1bxv.LIZIZ();
            c1bxu = c1bxv.LIZ();
        } else {
            c1bxuLIZLLL = null;
            c1bxu = null;
        }
        IHomePageTabConfigApi iHomePageTabConfigApiLJII = HomePageTabConfigApiDefaultImpl.LJII();
        if (c1bxuLIZLLL == null || !c1bxuLIZLLL.LJFF()) {
            if (iHomePageTabConfigApiLJII != null) {
                c1bxuLIZLLL = iHomePageTabConfigApiLJII.LIZLLL();
            } else {
                c1bxuLIZLLL = null;
            }
        }
        if (c1bxu == null || !c1bxu.LJFF()) {
            if (iHomePageTabConfigApiLJII != null) {
                c1bxuLJ = iHomePageTabConfigApiLJII.LJ();
            }
            c1bxu = c1bxuLJ;
        }
        if (c1bxuLIZLLL != null && c1bxuLIZLLL.LJFF()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            c1bxuLIZLLL = new C1BXU("#FFFFFFFF", "#FF161823", "#99FFFFFF", "#99161823");
        }
        if (c1bxu == null || !c1bxu.LJFF()) {
            c1bxu = new C1BXU("#FFFFFFFF", "#FF161823", "#99FFFFFF", "#99161823");
        }
        LIZIZ = Boolean.TRUE;
        String strLIZ = c1bxuLIZLLL.LIZ();
        Intrinsics.checkNotNull(strLIZ);
        int iLIZJ = LIZJ(strLIZ);
        String strLIZIZ = c1bxuLIZLLL.LIZIZ();
        Intrinsics.checkNotNull(strLIZIZ);
        int iLIZJ2 = LIZJ(strLIZIZ);
        String strLIZJ = c1bxuLIZLLL.LIZJ();
        Intrinsics.checkNotNull(strLIZJ);
        int iLIZJ3 = LIZJ(strLIZJ);
        String strLIZLLL = c1bxuLIZLLL.LIZLLL();
        Intrinsics.checkNotNull(strLIZLLL);
        C20299214Od c20299214Od = new C20299214Od(iLIZJ, iLIZJ2, iLIZJ3, LIZJ(strLIZLLL));
        String strLIZ2 = c1bxuLIZLLL.LIZ();
        Intrinsics.checkNotNull(strLIZ2);
        float fLIZIZ = LIZIZ(strLIZ2);
        String strLIZIZ2 = c1bxuLIZLLL.LIZIZ();
        Intrinsics.checkNotNull(strLIZIZ2);
        float fLIZIZ2 = LIZIZ(strLIZIZ2);
        String strLIZJ2 = c1bxuLIZLLL.LIZJ();
        Intrinsics.checkNotNull(strLIZJ2);
        float fLIZIZ3 = LIZIZ(strLIZJ2);
        String strLIZLLL2 = c1bxuLIZLLL.LIZLLL();
        Intrinsics.checkNotNull(strLIZLLL2);
        C1758810vlE c1758810vlE = new C1758810vlE(fLIZIZ, fLIZIZ2, fLIZIZ3, LIZIZ(strLIZLLL2));
        String strLIZ3 = c1bxu.LIZ();
        Intrinsics.checkNotNull(strLIZ3);
        int iLIZJ4 = LIZJ(strLIZ3);
        String strLIZIZ3 = c1bxu.LIZIZ();
        Intrinsics.checkNotNull(strLIZIZ3);
        int iLIZJ5 = LIZJ(strLIZIZ3);
        String strLIZJ3 = c1bxu.LIZJ();
        Intrinsics.checkNotNull(strLIZJ3);
        int iLIZJ6 = LIZJ(strLIZJ3);
        String strLIZLLL3 = c1bxu.LIZLLL();
        Intrinsics.checkNotNull(strLIZLLL3);
        C20299214Od c20299214Od2 = new C20299214Od(iLIZJ4, iLIZJ5, iLIZJ6, LIZJ(strLIZLLL3));
        String strLIZ4 = c1bxu.LIZ();
        Intrinsics.checkNotNull(strLIZ4);
        float fLIZIZ4 = LIZIZ(strLIZ4);
        String strLIZIZ4 = c1bxu.LIZIZ();
        Intrinsics.checkNotNull(strLIZIZ4);
        float fLIZIZ5 = LIZIZ(strLIZIZ4);
        String strLIZJ4 = c1bxu.LIZJ();
        Intrinsics.checkNotNull(strLIZJ4);
        float fLIZIZ6 = LIZIZ(strLIZJ4);
        String strLIZLLL4 = c1bxu.LIZLLL();
        Intrinsics.checkNotNull(strLIZLLL4);
        return new C1BXS(c20299214Od, c1758810vlE, c20299214Od2, new C1758810vlE(fLIZIZ4, fLIZIZ5, fLIZIZ6, LIZIZ(strLIZLLL4)));
    }
}
