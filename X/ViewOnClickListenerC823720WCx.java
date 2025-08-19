package X;

import android.view.View;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.bst.api.click.AutoClickFrom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* renamed from: X.0WCx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class ViewOnClickListenerC823720WCx extends C822130W6u<View.OnClickListener> implements View.OnClickListener {
    public ViewOnClickListenerC823720WCx(View.OnClickListener onClickListener) {
        super(onClickListener);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC823720WCx.class.getName());
            LIZ(this, view);
        }
    }

    public static void LIZ(ViewOnClickListenerC823720WCx viewOnClickListenerC823720WCx, View view) {
        String simpleName;
        View.OnClickListener onClickListener = (View.OnClickListener) viewOnClickListenerC823720WCx.a;
        if (onClickListener != null && view != null) {
            BstSDK.LIZIZ().getClickCatchGlue().LIZ(view, AutoClickFrom.LANCET);
            onClickListener.onClick(view);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC823720WCx.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.bst.hoo.ClickProxy$OnClickListenerProxy", "com_bytedance_android_bst_hook_ClickProxy$OnClickListenerProxy_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
