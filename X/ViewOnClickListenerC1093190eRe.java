package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.AutoPlayViewModel;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eRe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class ViewOnClickListenerC1093190eRe implements View.OnClickListener {
    public Aweme a;
    public final View b;
    public final AutoPlayViewModel c;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1093190eRe.class.getName());
            LIZ(this, view);
        }
    }

    public ViewOnClickListenerC1093190eRe(View rootView, Aweme aweme) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = aweme;
        this.b = rootView;
        this.c = C1093450eS4.LIZ(rootView.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(rootView, this);
    }

    public static void LIZ(ViewOnClickListenerC1093190eRe viewOnClickListenerC1093190eRe, View view) {
        String simpleName;
        viewOnClickListenerC1093190eRe.b.setVisibility(8);
        AutoPlayViewModel autoPlayViewModel = viewOnClickListenerC1093190eRe.c;
        if (autoPlayViewModel != null) {
            AutoPlayViewModel.cl1(autoPlayViewModel);
        }
        C1093160eRb.LIZIZ(viewOnClickListenerC1093190eRe.a, "direct", false);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC1093190eRe.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.autoplay.ui.AutoPlayCloseView", "com_ss_android_ugc_aweme_feed_plato_business_contentconsumption_autoplay_ui_AutoPlayCloseView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
