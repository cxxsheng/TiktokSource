package X;

import android.animation.AnimatorSet;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qPe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1553230qPe {
    public final View LIZ;
    public final Bundle LIZIZ;
    public String LIZJ;
    public AnimatorSet LIZLLL;

    public final void LIZ(String str) {
        InterfaceC1553080qPP depend;
        IAdContainerService iAdContainerServiceLIZIZ = AdContainerServiceProvider.LIZIZ();
        if (iAdContainerServiceLIZIZ != null && (depend = iAdContainerServiceLIZIZ.getDepend()) != null) {
            String string = this.LIZIZ.getString("creative_id");
            if (string == null) {
                string = "";
            }
            depend.LIZJ(str, string, this.LIZIZ.getString("bundle_download_app_log_extra"), this.LIZIZ.getString("group_id"));
        }
    }

    public C1553230qPe(View labelView, Bundle bundle) {
        Intrinsics.checkNotNullParameter(labelView, "labelView");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.LIZ = labelView;
        this.LIZIZ = bundle;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(labelView, new View.OnClickListener() { // from class: X.0qPd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1553220qPd.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1553220qPd viewOnClickListenerC1553220qPd, View view) {
                Bundle bundle2;
                viewOnClickListenerC1553220qPd.getClass();
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C1550360qL1 c1550360qL1 = new C1550360qL1(context);
                C1553230qPe c1553230qPe = viewOnClickListenerC1553220qPd.a;
                Object objClone = c1553230qPe.LIZIZ.clone();
                if ((objClone instanceof Bundle) && (bundle2 = (Bundle) objClone) != null) {
                    bundle2.remove("qpon_landing_bg_url");
                } else {
                    bundle2 = null;
                }
                c1550360qL1.LIZJ = bundle2;
                c1550360qL1.LJ = new C1554480qRf(new C1554000qQt(null, null, c1553230qPe.LIZIZ.getString("qpon_landing_label_url")), (String) null, 6);
                c1550360qL1.LIZLLL = "lp_qpon_landing_light";
                IAdContainerService iAdContainerServiceLIZIZ = AdContainerServiceProvider.LIZIZ();
                if (iAdContainerServiceLIZIZ != null) {
                    iAdContainerServiceLIZIZ.LJIJJLI(c1550360qL1);
                }
                viewOnClickListenerC1553220qPd.a.LIZ("debug_otherclick");
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC1553220qPd.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.con.bot2.QponSurpriseLabelPresenter$setClickListener$1", "com_ss_android_ugc_aweme_ad_container_bottomsheet_QponSurpriseLabelPresenter$setClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }
}
