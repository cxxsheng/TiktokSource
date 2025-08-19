package X;

import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.bytedance.timon.scenecontext.api.SceneInfoType;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* renamed from: X.0Bnj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class ViewOnClickListenerC303160Bnj implements View.OnClickListener {
    public final View.OnClickListener a;

    public ViewOnClickListenerC303160Bnj(View.OnClickListener onClickListener) {
        this.a = onClickListener;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC303160Bnj.class.getName());
            LIZ(this, view);
        }
    }

    public static void LIZ(ViewOnClickListenerC303160Bnj viewOnClickListenerC303160Bnj, View view) {
        String simpleName;
        if (viewOnClickListenerC303160Bnj.a != null) {
            if (view != null && C1254720ieB.LIZIZ) {
                boolean zPush = SceneContextTracker.push(view, "onClick", SceneInfoType.view.name());
                viewOnClickListenerC303160Bnj.a.onClick(view);
                SceneContextTracker.pop(zPush);
            } else {
                viewOnClickListenerC303160Bnj.a.onClick(view);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC303160Bnj.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.tim.scenecontext.la.SceneViewOnClickListener", "com_bytedance_timon_scenecontext_lancet_SceneViewOnClickListener_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
