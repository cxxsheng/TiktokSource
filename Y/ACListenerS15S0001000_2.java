package Y;

import X.C0XNL;
import X.C1229604kl;
import X.C1621630sBy;
import android.view.View;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes23.dex */
public class ACListenerS15S0001000_2 implements View.OnClickListener {
    public final int $t;
    public int i0;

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
        }
    }

    public ACListenerS15S0001000_2(int i, int i2) {
        this.$t = i2;
        this.i0 = i;
    }

    public static final void onClick$0(ACListenerS15S0001000_2 aCListenerS15S0001000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS15S0001000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS15S0001000_2.class.getName());
            LIZ$0(aCListenerS15S0001000_2, view);
        }
    }

    public static final void onClick$1(ACListenerS15S0001000_2 aCListenerS15S0001000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS15S0001000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS15S0001000_2.class.getName());
            LIZ$1(aCListenerS15S0001000_2, view);
        }
    }

    public static final void onClick$2(ACListenerS15S0001000_2 aCListenerS15S0001000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS15S0001000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS15S0001000_2.class.getName());
            LIZ$2(aCListenerS15S0001000_2, view);
        }
    }

    public static void LIZ$0(ACListenerS15S0001000_2 aCListenerS15S0001000_2, View view) {
        String simpleName;
        ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a674, C1229604kl.LIZ(aCListenerS15S0001000_2.i0)));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS15S0001000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.v.DefaultOpenFirstExplainCardSettingItemView$getRightView$1", "com_bytedance_android_live_openplatform_impl_miniappanchor_view_DefaultOpenFirstExplainCardSettingItemView$getRightView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS15S0001000_2 aCListenerS15S0001000_2, View view) {
        String simpleName;
        ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a674, C1229604kl.LIZ(aCListenerS15S0001000_2.i0)));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS15S0001000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.cho1.w.MiniAppChooseSettingDialog$onViewCreated$2$1", "com_bytedance_android_live_openplatform_impl_miniappanchor_choose_widget_MiniAppChooseSettingDialog$onViewCreated$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS15S0001000_2 aCListenerS15S0001000_2, View view) {
        String simpleName;
        ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a674, C1229604kl.LIZ(aCListenerS15S0001000_2.i0)));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS15S0001000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.exp8.ExplainCardSettingDialog$initShowExplainCardLayout$1", "com_bytedance_android_live_openplatform_impl_miniappanchor_explaincardsetting_ExplainCardSettingDialog$initShowExplainCardLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
