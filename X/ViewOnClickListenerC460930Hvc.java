package X;

import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.project.ProjectActivity;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* renamed from: X.0Hvc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class ViewOnClickListenerC460930Hvc implements View.OnClickListener {
    public boolean a;
    public final /* synthetic */ Button b;
    public final /* synthetic */ ProjectActivity c;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC460930Hvc.class.getName());
            LIZ(this, view);
        }
    }

    public ViewOnClickListenerC460930Hvc(ProjectActivity projectActivity, Button button) {
        this.c = projectActivity;
        this.b = button;
    }

    public static void LIZ(final ViewOnClickListenerC460930Hvc viewOnClickListenerC460930Hvc, View view) {
        String simpleName;
        try {
            if (!viewOnClickListenerC460930Hvc.a) {
                if (!LuckyCatConfigManager.getInstance().isSupportPedometer()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(viewOnClickListenerC460930Hvc.c.getApplicationContext(), "not support", 0));
                    if (!ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC460930Hvc.toString());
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
                        return;
                    }
                    return;
                }
                LuckyCatConfigManager.getInstance().startStepMonitor(new InterfaceC1160070gBW() { // from class: X.0Hvd
                    @Override // X.InterfaceC1160070gBW
                    public final void LIZ(int i) {
                        Button button = this.LIZ.b;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("current steps :");
                        sb2.append(i);
                        sb2.append("step : (fake:");
                        sb2.append(LuckyCatConfigManager.getInstance().getTodayFakeSteps());
                        sb2.append("step , actual steps :");
                        sb2.append(i - LuckyCatConfigManager.getInstance().getTodayFakeSteps());
                        sb2.append(")");
                        button.setText(StringBuilderCache.release(sb2));
                    }
                });
            } else {
                if (LuckyCatConfigManager.getInstance().isSupportPedometer()) {
                    LuckyCatConfigManager.getInstance().stopStepMonitor();
                }
                viewOnClickListenerC460930Hvc.b.setText("pedometer closed");
            }
            if (!ReplayContext.LJFF.LIZIZ) {
                return;
            } else {
                return;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.project.ProjectActivity$9", "com_bytedance_ug_sdk_luckycat_impl_project_ProjectActivity$9_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
            return;
        }
        viewOnClickListenerC460930Hvc.a = !viewOnClickListenerC460930Hvc.a;
    }
}
