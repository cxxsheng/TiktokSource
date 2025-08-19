package Y;

import X.C0XNL;
import X.C20286514Jg;
import X.C847370X5w;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes23.dex */
public class ACListenerS1S1210000_2 implements View.OnClickListener {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;
    public boolean z3;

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

    public static final void onClick$0(ACListenerS1S1210000_2 aCListenerS1S1210000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS1S1210000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S1210000_2.class.getName());
            LIZ$0(aCListenerS1S1210000_2, view);
        }
    }

    public static final void onClick$1(ACListenerS1S1210000_2 aCListenerS1S1210000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS1S1210000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S1210000_2.class.getName());
            LIZ$1(aCListenerS1S1210000_2, view);
        }
    }

    public static void LIZ$0(ACListenerS1S1210000_2 aCListenerS1S1210000_2, View view) {
        String simpleName;
        View.OnClickListener onClickListener = (View.OnClickListener) aCListenerS1S1210000_2.l1;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        if (aCListenerS1S1210000_2.z3) {
            C20286514Jg.LIZJ((Aweme) aCListenerS1S1210000_2.l2, "realtime_click", aCListenerS1S1210000_2.s0);
        } else {
            C20286514Jg.LIZJ((Aweme) aCListenerS1S1210000_2.l2, "otherclick", aCListenerS1S1210000_2.s0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S1210000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.im.ui.com1.C2CommercializeOuterMobUtils$bindClickListener$1", "com_ss_android_ugc_aweme_c2page_impl_ui_commercialize_C2CommercializeOuterMobUtils$bindClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS1S1210000_2 aCListenerS1S1210000_2, View view) {
        String simpleName;
        View.OnClickListener onClickListener = (View.OnClickListener) aCListenerS1S1210000_2.l1;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        if (aCListenerS1S1210000_2.z3) {
            C847370X5w.LIZJ((Aweme) aCListenerS1S1210000_2.l2, "realtime_click", aCListenerS1S1210000_2.s0);
        } else {
            C847370X5w.LIZJ((Aweme) aCListenerS1S1210000_2.l2, "otherclick", aCListenerS1S1210000_2.s0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S1210000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.im.ui.com1.C2CommercializeOuterMobUtilsV2$bindClickListener$1", "com_ss_android_ugc_aweme_c2page_impl_ui_commercialize_C2CommercializeOuterMobUtilsV2$bindClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS1S1210000_2(View.OnClickListener onClickListener, boolean z, Aweme aweme, String str, int i) {
        this.$t = i;
        this.l1 = onClickListener;
        this.z3 = z;
        this.l2 = aweme;
        this.s0 = str;
    }
}
