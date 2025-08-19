package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* renamed from: X.08h1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class ViewOnClickListenerC2225608h1 extends MainThreadDisposable implements View.OnClickListener {
    public final View b;
    public final Observer<? super Object> c;

    @Override // io.reactivex.android.MainThreadDisposable
    public final void onDispose() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, null);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC2225608h1.class.getName());
            LIZ(this, view);
        }
    }

    public ViewOnClickListenerC2225608h1(View view, Observer<? super Object> observer) {
        this.b = view;
        this.c = observer;
    }

    public static void LIZ(ViewOnClickListenerC2225608h1 viewOnClickListenerC2225608h1, View view) {
        String simpleName;
        if (!viewOnClickListenerC2225608h1.isDisposed()) {
            viewOnClickListenerC2225608h1.c.onNext(C2225708h2.LIZ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC2225608h1.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.rx.rxbinding.ViewClickObservable$Listener", "com_bytedance_android_live_core_utils_rxutils_rxbinding_ViewClickObservable$Listener_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
