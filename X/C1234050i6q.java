package X;

import android.content.ComponentCallbacks2;
import android.view.View;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.nonetopt.FeedNetworkStateManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.network.observer.NetworkState;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i6q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1234050i6q {
    public static WeakReference<DmtStatusView> LIZIZ;
    public static WeakReference<DmtStatusView> LIZJ;
    public static boolean LJII;
    public static boolean LJIIIIZZ;
    public static final C1234050i6q LIZ = new C1234050i6q();
    public static String LIZLLL = "";
    public static String LJ = "";
    public static String LJFF = "";
    public static String LJI = "";

    public static boolean LIZJ() {
        DmtStatusView dmtStatusView;
        WeakReference<DmtStatusView> weakReference = LIZJ;
        if (weakReference != null && (dmtStatusView = weakReference.get()) != null && dmtStatusView.getVisibility() == 0 && LJIIIIZZ) {
            return true;
        }
        return false;
    }

    public static boolean LJFF() {
        DmtStatusView dmtStatusView;
        WeakReference<DmtStatusView> weakReference = LIZIZ;
        if (weakReference != null && (dmtStatusView = weakReference.get()) != null && dmtStatusView.getVisibility() == 0 && LJII) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL() {
        IMFPageAbility iMFPageAbility;
        ComponentCallbacks2 topActivity = ActivityStack.getTopActivity();
        if (topActivity == null || !(topActivity instanceof IMainActivity) || !(((IMainActivity) topActivity).getCurFragment() instanceof InterfaceC2209291BSa) || (iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility()) == null) {
            return false;
        }
        return iMFPageAbility.mM();
    }

    public static boolean LJ() {
        IMFPageAbility iMFPageAbility;
        ComponentCallbacks2 topActivity = ActivityStack.getTopActivity();
        if (topActivity == null || !(topActivity instanceof IMainActivity) || !(((IMainActivity) topActivity).getCurFragment() instanceof InterfaceC2209291BSa) || (iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility()) == null) {
            return false;
        }
        return iMFPageAbility.onFeedPage();
    }

    public static void LIZ() {
        DmtStatusView dmtStatusView;
        WeakReference<DmtStatusView> weakReference = LIZIZ;
        DmtStatusView dmtStatusView2 = null;
        if (weakReference != null) {
            dmtStatusView2 = weakReference.get();
        }
        if (dmtStatusView2 instanceof C566090M2a) {
            View viewLIZ = ((C566090M2a) dmtStatusView2).LIZ(2);
            if (viewLIZ instanceof DmtDefaultView) {
                LJII = true;
                FeedNetworkStateManager.LIZ.getClass();
                if (!FeedNetworkStateManager.LJ()) {
                    DmtDefaultView dmtDefaultView = (DmtDefaultView) viewLIZ;
                    dmtDefaultView.LJIIJJI(LIZIZ(R.string.__res_0x7f111b37));
                    dmtDefaultView.LJIIIZ(LIZIZ(R.string.__res_0x7f111b57));
                } else if (FeedNetworkStateManager.LIZIZ == NetworkState.NO_NETWORK) {
                    DmtDefaultView dmtDefaultView2 = (DmtDefaultView) viewLIZ;
                    dmtDefaultView2.LJIIJJI(LIZIZ(R.string.__res_0x7f111a2b));
                    dmtDefaultView2.LJIIIZ(LIZIZ(R.string.__res_0x7f111a1e));
                }
            }
        }
        WeakReference<DmtStatusView> weakReference2 = LIZJ;
        if (weakReference2 != null && (dmtStatusView = weakReference2.get()) != null) {
            View statusView = dmtStatusView.getStatusView(2);
            if (statusView instanceof DmtDefaultView) {
                LJIIIIZZ = true;
                FeedNetworkStateManager.LIZ.getClass();
                if (!FeedNetworkStateManager.LJ()) {
                    DmtDefaultView dmtDefaultView3 = (DmtDefaultView) statusView;
                    dmtDefaultView3.LJIIJJI(LIZIZ(R.string.__res_0x7f111b37));
                    dmtDefaultView3.LJIIIZ(LIZIZ(R.string.__res_0x7f111b57));
                } else {
                    if (FeedNetworkStateManager.LIZIZ != NetworkState.NO_NETWORK) {
                        return;
                    }
                    DmtDefaultView dmtDefaultView4 = (DmtDefaultView) statusView;
                    dmtDefaultView4.LJIIJJI(LIZIZ(R.string.__res_0x7f111a2b));
                    dmtDefaultView4.LJIIIZ(LIZIZ(R.string.__res_0x7f111a1e));
                }
            }
        }
    }

    public static String LIZIZ(int i) {
        String string = AppContextManager.INSTANCE.getApplicationContext().getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static void LJI(boolean z) {
        String str;
        if (z) {
            str = "homepage_follow";
        } else {
            str = "homepage_hot";
        }
        if (LIZJ() || LJFF()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
            FeedNetworkStateManager.LIZ.getClass();
            eventMapBuilderNewBuilder.appendParam("no_network_type", FeedNetworkStateManager.LIZLLL());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("network_broken_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.nonetopt.NoNetDetectUIContainer", "com.ss.android.ugc.aweme.nonetopt.NoNetDetectUIContainer", "tryDotNoFeedLayoutShow", "(Z)V", "0");
        }
    }
}
