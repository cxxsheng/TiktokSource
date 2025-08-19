package Y;

import X.C0RZ0;
import X.C0XNL;
import X.C702060RYz;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes9.dex */
public class ACListenerS261S0000000_16 implements View.OnClickListener {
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
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
            case 5:
                onClick$5(this, view);
                break;
        }
    }

    public ACListenerS261S0000000_16(int i) {
        this.$t = i;
    }

    public static final void onClick$0(ACListenerS261S0000000_16 aCListenerS261S0000000_16, View view) {
        C702060RYz.LIZIZ = true;
        if (C702060RYz.LJII != null) {
            CreativeMonitorExperiment.LJII("loading_window_close", new AObjectS110S0000000_16(26));
        }
    }

    public static final void onClick$1(ACListenerS261S0000000_16 aCListenerS261S0000000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS261S0000000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS261S0000000_16.class.getName());
            LIZ$0(aCListenerS261S0000000_16, view);
        }
    }

    public static final void onClick$2(ACListenerS261S0000000_16 aCListenerS261S0000000_16, View view) {
        C0RZ0.LIZIZ = true;
        if (C0RZ0.LJ != null) {
            CreativeMonitorExperiment.LJII("loading_window_close", new AObjectS110S0000000_16(29));
        }
    }

    public static final void onClick$3(ACListenerS261S0000000_16 aCListenerS261S0000000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS261S0000000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS261S0000000_16.class.getName());
            LIZ$1(aCListenerS261S0000000_16, view);
        }
    }

    public static final void onClick$4(ACListenerS261S0000000_16 aCListenerS261S0000000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS261S0000000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS261S0000000_16.class.getName());
            LIZ$2(aCListenerS261S0000000_16, view);
        }
    }

    public static final void onClick$5(ACListenerS261S0000000_16 aCListenerS261S0000000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS261S0000000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS261S0000000_16.class.getName());
            LIZ$3(aCListenerS261S0000000_16, view);
        }
    }

    public static void LIZ$0(ACListenerS261S0000000_16 aCListenerS261S0000000_16, View view) {
        String simpleName;
        aCListenerS261S0000000_16.getClass();
        C702060RYz.LIZIZ = true;
        if (C702060RYz.LJII != null) {
            CreativeMonitorExperiment.LJII("loading_window_close", new AObjectS110S0000000_16(26));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS261S0000000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.AVToolsHelper$5", "com_ss_android_ugc_aweme_shortvideo_util_AVToolsHelper$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS261S0000000_16 aCListenerS261S0000000_16, View view) {
        String simpleName;
        aCListenerS261S0000000_16.getClass();
        C702060RYz.LIZIZ = true;
        if (C702060RYz.LJII != null) {
            CreativeMonitorExperiment.LJII("loading_window_close", new AObjectS110S0000000_16(26));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS261S0000000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.AVToolsHelper$7", "com_ss_android_ugc_aweme_shortvideo_util_AVToolsHelper$7_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS261S0000000_16 aCListenerS261S0000000_16, View view) {
        String simpleName;
        aCListenerS261S0000000_16.getClass();
        C0RZ0.LIZIZ = true;
        if (C0RZ0.LJ != null) {
            CreativeMonitorExperiment.LJII("loading_window_close", new AObjectS110S0000000_16(29));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS261S0000000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.ScanToolsHelper$5", "com_ss_android_ugc_aweme_shortvideo_util_ScanToolsHelper$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS261S0000000_16 aCListenerS261S0000000_16, View view) {
        String simpleName;
        aCListenerS261S0000000_16.getClass();
        C0RZ0.LIZIZ = true;
        if (C0RZ0.LJ != null) {
            CreativeMonitorExperiment.LJII("loading_window_close", new AObjectS110S0000000_16(29));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS261S0000000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.ScanToolsHelper$7", "com_ss_android_ugc_aweme_shortvideo_util_ScanToolsHelper$7_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
