package Y;

import X.C0XNL;
import X.C1643606Ox;
import X.C1643706Oy;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes34.dex */
public class ACListenerS259S0000000_3 implements View.OnClickListener {
    public final int $t;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public ACListenerS259S0000000_3(int i) {
        this.$t = i;
    }

    public static final void onClick$0(ACListenerS259S0000000_3 aCListenerS259S0000000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS259S0000000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS259S0000000_3.class.getName());
            LIZ$0(aCListenerS259S0000000_3, view);
        }
    }

    public static final void onClick$1(ACListenerS259S0000000_3 aCListenerS259S0000000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS259S0000000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS259S0000000_3.class.getName());
            LIZ$1(aCListenerS259S0000000_3, view);
        }
    }

    public static void LIZ$0(ACListenerS259S0000000_3 aCListenerS259S0000000_3, View view) {
        String simpleName;
        aCListenerS259S0000000_3.getClass();
        C1643606Ox.LIZ.LIZ();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS259S0000000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.project.ProjectActivity$14", "com_bytedance_ug_sdk_luckycat_impl_project_ProjectActivity$14_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS259S0000000_3 aCListenerS259S0000000_3, View view) {
        String simpleName;
        aCListenerS259S0000000_3.getClass();
        C1643706Oy.LIZ.LIZ();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS259S0000000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.project.ProjectActivity$15", "com_bytedance_ug_sdk_luckycat_impl_project_ProjectActivity$15_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
