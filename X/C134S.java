package X;

import android.app.Activity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.134S, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C134S {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ() {
        return C19934412sN.LJ;
    }

    public static int LJIIIIZZ() {
        return C19934412sN.LJI;
    }

    public static int LJIIIZ() {
        return C19934412sN.LJFF;
    }

    public static int LJIJI() {
        return AppMonitor.INSTANCE.isAppBackground() ? 1 : 0;
    }

    public static int LIZIZ() {
        C1259950imc c1259950imc = C997103oM.LIZ;
        return (int) (c1259950imc.LJIIJJI - c1259950imc.LJIIIIZZ);
    }

    public static boolean LIZLLL() {
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            return bottomTabAbility.jg0();
        }
        return false;
    }

    public static int LJ() {
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            return bottomTabAbility.getTabCount();
        }
        return 0;
    }

    public static int LJFF() {
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            return bottomTabAbility.currentTabPosition();
        }
        return 0;
    }

    public static int LJI() {
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            return topTabAbility.getTabCount();
        }
        return 0;
    }

    public static int LJII() {
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            return topTabAbility.currentTabPosition();
        }
        return 0;
    }

    public static String LJIIJJI() {
        C19950012ut.LIZIZ.getClass();
        String str = C19950012ut.LIZJ;
        if (str == null) {
            return "";
        }
        return str;
    }

    public static String LJIILIIL() {
        C1251100iYL c1251100iYL;
        String str;
        C1251120iYN c1251120iYN = C1251150iYQ.LIZLLL;
        if (c1251120iYN == null || (c1251100iYL = c1251120iYN.LIZ) == null || (str = c1251100iYL.LIZ) == null) {
            return "unknown";
        }
        return str;
    }

    public static String LJIILJJIL() {
        return RouteMonitor.LJJJJLL().LJIILIIL();
    }

    public static String LJIILL() {
        return RouteMonitor.LJJJJLL().getUrl();
    }

    public static String LJIILLIIL() {
        return RouteMonitor.LJJJJLL().getReferrer();
    }

    public static boolean LJIJ() {
        return RouteMonitor.LJJJJLL().isColdBoot();
    }

    public static int LJIJJ() {
        return !AppMonitor.INSTANCE.isAppBackground() ? 1 : 0;
    }

    public static String LIZJ() {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            return currentActivity.getClass().getName();
        }
        return "";
    }

    public static int LJIIL() {
        C19950012ut.LIZIZ.getClass();
        C19945612uB c19945612uB = (C19945612uB) CollectionsKt___CollectionsKt.elementAtOrNull(C19950012ut.LIZLLL, 0);
        if (c19945612uB == null) {
            return 0;
        }
        return (int) (System.currentTimeMillis() - c19945612uB.LIZIZ);
    }

    public static long LJIIZILJ() {
        C1252820ib7 c1252820ib7LIZLLL;
        C1251120iYN c1251120iYN = C1251150iYQ.LIZLLL;
        if (c1251120iYN != null && (c1252820ib7LIZLLL = C1252660iar.LIZLLL(c1251120iYN, false)) != null) {
            return c1252820ib7LIZLLL.LJ;
        }
        return -1L;
    }

    public static Object LJIIJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        int iCurrentTimeMillis = 0;
        int iIntValue = -1;
        if (StringsKt__StringsJVMKt.startsWith$default(key, "his_page_gap_", false, 2, null)) {
            String strSubstring = key.substring(13);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            Number numberLIZJ = C620002Nf.LIZJ(strSubstring);
            if (numberLIZJ != null) {
                iIntValue = numberLIZJ.intValue();
            }
            C19950012ut.LIZIZ.getClass();
            C19945612uB c19945612uB = (C19945612uB) CollectionsKt___CollectionsKt.elementAtOrNull(C19950012ut.LIZLLL, iIntValue);
            if (c19945612uB != null) {
                iCurrentTimeMillis = (int) (System.currentTimeMillis() - c19945612uB.LIZIZ);
            }
            return Integer.valueOf(iCurrentTimeMillis);
        }
        String strSubstring2 = key.substring(9);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        Number numberLIZJ2 = C620002Nf.LIZJ(strSubstring2);
        if (numberLIZJ2 != null) {
            iIntValue = numberLIZJ2.intValue();
        }
        C19950012ut.LIZIZ.getClass();
        C19945612uB c19945612uB2 = (C19945612uB) CollectionsKt___CollectionsKt.elementAtOrNull(C19950012ut.LIZLLL, iIntValue);
        if (c19945612uB2 != null) {
            return c19945612uB2.LIZ;
        }
        return "";
    }
}
