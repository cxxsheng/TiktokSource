package X;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.homepage.tab.ab.HpReplaceGetMainActivityMethodExp;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BUc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2209831BUc {
    public static final InterfaceC1340580ksf LIZ = C2399271IpO.LIZIZ.LJIILL();

    public static boolean LJIILIIL() {
        return LIZ.Td();
    }

    public static View LJII() {
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            return bottomTabAbility.getContainerView();
        }
        return null;
    }

    public static View LJIIIIZZ() {
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            return bottomTabAbility.getContentView();
        }
        return null;
    }

    public static void LJ() {
        InterfaceC2254961D7r interfaceC2254961D7rLJIIIZ = LJIIIZ();
        if (interfaceC2254961D7rLJIIIZ != null) {
            interfaceC2254961D7rLJIIIZ.dB0();
            return;
        }
        Activity mainActivity = ActivityStack.getMainActivity();
        if (mainActivity == null) {
            return;
        }
        C1BUX.LIZIZ.LJ(mainActivity, "PUBLISH", null);
    }

    public static InterfaceC2207741BMb LJFF() {
        LifecycleOwner mainActivityLifecycleOwner;
        if (HpReplaceGetMainActivityMethodExp.LIZ()) {
            mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
        } else {
            ComponentCallbacks2 mainActivity = ActivityStack.getMainActivity();
            if (mainActivity instanceof LifecycleOwner) {
                mainActivityLifecycleOwner = (LifecycleOwner) mainActivity;
            }
            return null;
        }
        if (mainActivityLifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            return (InterfaceC2207741BMb) C788130Up6.LJFF(InterfaceC2207741BMb.class, mainActivityLifecycleOwner);
        }
        return null;
    }

    public static C13EV LJI() {
        LifecycleOwner mainActivityLifecycleOwner;
        if (C2250271Cve.LIZIZ.LJJIFFI()) {
            mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
        } else {
            ComponentCallbacks2 mainActivity = ActivityStack.getMainActivity();
            if (mainActivity instanceof LifecycleOwner) {
                mainActivityLifecycleOwner = (LifecycleOwner) mainActivity;
            }
            return null;
        }
        if (mainActivityLifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            return (C13EV) C788130Up6.LJFF(C13EV.class, mainActivityLifecycleOwner);
        }
        return null;
    }

    public static InterfaceC2254961D7r LJIIIZ() {
        LifecycleOwner mainActivityLifecycleOwner;
        if (HpReplaceGetMainActivityMethodExp.LIZ()) {
            mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
        } else {
            ComponentCallbacks2 mainActivity = ActivityStack.getMainActivity();
            if (mainActivity instanceof LifecycleOwner) {
                mainActivityLifecycleOwner = (LifecycleOwner) mainActivity;
            }
            return null;
        }
        if (mainActivityLifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            return (InterfaceC2254961D7r) C788130Up6.LJFF(InterfaceC2254961D7r.class, mainActivityLifecycleOwner);
        }
        return null;
    }

    public static boolean LJIIL() {
        Activity mainActivity;
        if (HpReplaceGetMainActivityMethodExp.LIZ()) {
            Object mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
            if (mainActivityLifecycleOwner instanceof Activity) {
                mainActivity = (Activity) mainActivityLifecycleOwner;
            } else {
                mainActivity = null;
            }
        } else {
            mainActivity = ActivityStack.getMainActivity();
        }
        if (mainActivity instanceof FragmentActivity) {
            AbstractC21647719h2.w.getClass();
            return Intrinsics.areEqual(C565630M0g.LIZ((FragmentActivity) mainActivity).j, "HOME");
        }
        return false;
    }

    public static void LIZIZ(String str) {
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            String strLJIJI = C2250271Cve.LIZIZ.LJIJI("NEARBY");
            if (strLJIJI == null) {
                strLJIJI = "";
            }
            bottomTabAbility.updateTitle(strLJIJI, str, Boolean.FALSE, false);
        }
    }

    public static View LJIIJ(String str) {
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            return bottomTabAbility.getTabView(C2250271Cve.LIZIZ.LJIJI(str));
        }
        return null;
    }

    public static boolean LJIIJJI(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        C13EV c13evLJI = LJI();
        if (c13evLJI != null) {
            return c13evLJI.Mi1(tag);
        }
        return false;
    }

    public static boolean LJIILJJIL(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        C13EV c13evLJI = LJI();
        if (c13evLJI != null) {
            return c13evLJI.Tk0(tag);
        }
        return false;
    }

    public static void LIZ(int i, Function1 function1) {
        C13EV c13evLJI = LJI();
        if (c13evLJI != null) {
            c13evLJI.l30(i, function1);
        }
    }

    public static void LIZJ(String str, boolean z) {
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            String strLJIJI = C2250271Cve.LIZIZ.LJIJI("NEARBY");
            if (strLJIJI == null) {
                strLJIJI = "";
            }
            bottomTabAbility.updateTitle(strLJIJI, str, Boolean.valueOf(z), false);
        }
    }

    public static void LJIILL(String tabId, ViewOnTouchListenerC2209041BRb doubleClickListener) {
        InterfaceC2207741BMb interfaceC2207741BMbLJFF;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(doubleClickListener, "doubleClickListener");
        String strLJII = C1BUX.LIZIZ.LJII(tabId);
        if (strLJII != null && (interfaceC2207741BMbLJFF = LJFF()) != null) {
            interfaceC2207741BMbLJFF.Rx0(strLJII, doubleClickListener);
        }
    }

    public static void LIZLLL(String tag, String componentId, boolean z, Function1 function1) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        C13EV c13evLJI = LJI();
        if (c13evLJI != null) {
            c13evLJI.eb0(tag, componentId, z, function1);
        }
    }
}
