package X;

import android.app.Activity;
import android.content.res.Configuration;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.room.Task.api.LiveTaskType;
import com.bytedance.android.livesdkapi.ILiveMiscService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dh1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2266681Dh1 extends C0BC0<C1161304Zk, C2266651Dgy> {
    @Override // X.InterfaceC2270431Dn4
    public final String taskID() {
        return "PlayActivityContainerCallbackTask";
    }

    @Override // X.InterfaceC2270431Dn4
    public final LiveTaskType taskType() {
        return LiveTaskType.MAIN;
    }

    @Override // X.InterfaceC2270431Dn4
    public final void run() {
        LJ().LJJI = new C2266961DhT(this);
    }

    public final void LJII() {
        Activity activity;
        Activity activity2;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Activity activity3;
        Window window2;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
        Activity activity4;
        Window window3;
        C1161304Zk c1161304ZkLJI = LJI();
        if (c1161304ZkLJI != null && (activity4 = c1161304ZkLJI.LJIIJJI) != null && (window3 = activity4.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window3, 1024);
        }
        C1161304Zk c1161304ZkLJI2 = LJI();
        if (c1161304ZkLJI2 != null) {
            activity = c1161304ZkLJI2.LJIIJJI;
        } else {
            activity = null;
        }
        C1314670kCs.LIZIZ(activity);
        ILiveMiscService iLiveMiscServiceLIZJ = C912940Zkv.LIZJ();
        Intrinsics.checkNotNull(iLiveMiscServiceLIZJ);
        if (iLiveMiscServiceLIZJ.getStatusBarAdapterHelper().LIZLLL()) {
            C1161304Zk c1161304ZkLJI3 = LJI();
            if (c1161304ZkLJI3 != null && (activity3 = c1161304ZkLJI3.LJIIJJI) != null && (window2 = activity3.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
                int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2);
                C071K.LIZJ.LIZ();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2, 1024 | iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility);
                return;
            }
            return;
        }
        C1161304Zk c1161304ZkLJI4 = LJI();
        if (c1161304ZkLJI4 == null || (activity2 = c1161304ZkLJI4.LJIIJJI) == null || (window = activity2.getWindow()) == null || (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) == null) {
            return;
        }
        int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
        C071K.LIZJ.LIZ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility2 & (-1025));
    }

    public final void LJIIIIZZ(Configuration configuration) {
        Window window;
        Window window2;
        if (configuration != null && configuration.orientation == 2) {
            C1314670kCs.LIZ(LJI().LJIIJJI);
            Activity activity = LJI().LJIIJJI;
            if (activity != null && (window2 = activity.getWindow()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, 1024);
            }
            Activity activity2 = LJI().LJIIJJI;
            if (activity2 != null && (window = activity2.getWindow()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 2048);
                return;
            }
            return;
        }
        LJII();
    }
}
