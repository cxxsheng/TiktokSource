package X;

import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* renamed from: X.04qZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class ViewOnClickListenerC1265604qZ implements View.OnClickListener {
    public boolean a;
    public View b;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1265604qZ.class.getName());
            LIZ(this, view);
        }
    }

    public static void LIZ(ViewOnClickListenerC1265604qZ viewOnClickListenerC1265604qZ, View view) {
        String simpleName = null;
        if (!viewOnClickListenerC1265604qZ.a) {
            viewOnClickListenerC1265604qZ.a = true;
            XQContext.INSTANCE.getMainHandler().postDelayed(null, 0L);
        }
        viewOnClickListenerC1265604qZ.b = view;
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC1265604qZ.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.xrs.bu.w.RocketOnDoubleClickListener", "com_bytedance_android_xr_xrsdk_api_business_widget_RocketOnDoubleClickListener_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
