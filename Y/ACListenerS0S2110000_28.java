package Y;

import X.C0XNL;
import X.C1315250kDo;
import X.C817760Vvn;
import X.C840820Wrt;
import android.content.Context;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;
import com.ss.android.ugc.aweme.compliance.common.ComplianceManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes22.dex */
public class ACListenerS0S2110000_28 implements View.OnClickListener {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;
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

    public static final void onClick$0(ACListenerS0S2110000_28 aCListenerS0S2110000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS0S2110000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S2110000_28.class.getName());
            LIZ$0(aCListenerS0S2110000_28, view);
        }
    }

    public static final void onClick$1(ACListenerS0S2110000_28 aCListenerS0S2110000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS0S2110000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S2110000_28.class.getName());
            LIZ$1(aCListenerS0S2110000_28, view);
        }
    }

    public static void LIZ$0(ACListenerS0S2110000_28 aCListenerS0S2110000_28, View view) {
        String simpleName;
        aCListenerS0S2110000_28.getClass();
        if (!NoDoubleClickUtils.LIZ(view, 2000L)) {
            CrashlyticsWrapper.log("TimeLockHelper", "click forget btn");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("qa_enter_passport_appeal", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.compliance.protection.timelock.TimeLockHelper", "com.ss.android.ugc.aweme.compliance.protection.timelock.TimeLockHelper$2", "com_ss_android_ugc_aweme_compliance_protection_timelock_TimeLockHelper$2__onClick$___twin___", "(Landroid/view/View;)V", "0");
            if (aCListenerS0S2110000_28.s0.equals("teen_mode") && !aCListenerS0S2110000_28.z3) {
                C1315250kDo.LJII(aCListenerS0S2110000_28.s1);
            }
            Context contextLIZJ = C840820Wrt.LIZJ();
            if (!NetworkUtils.isNetworkAvailable(contextLIZJ)) {
                DmtToast.makeNeutralToast(contextLIZJ.getApplicationContext(), C817760Vvn.LJFF(R.string.__res_0x7f11891f)).show();
            } else {
                ComplianceManager complianceManager = ComplianceManager.LIZ;
                if (ComplianceManager.LJIIJ() && TeenModeServiceProxy.INSTANCE.isTeenModeON() && !ComplianceManager.LJIIL()) {
                    C1315250kDo.LJIIIZ(((View) aCListenerS0S2110000_28.l2).getContext());
                } else {
                    C1315250kDo.LJIIIIZZ(aCListenerS0S2110000_28.s0, "reset");
                }
            }
            if (aCListenerS0S2110000_28.z3) {
                C1315250kDo.LIZJ = true;
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S2110000_28.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tim6.TimeLockHelper$2", "com_ss_android_ugc_aweme_compliance_protection_timelock_TimeLockHelper$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS0S2110000_28 aCListenerS0S2110000_28, View view) {
        String simpleName;
        aCListenerS0S2110000_28.getClass();
        if (!NoDoubleClickUtils.LIZ(view, 2000L)) {
            CrashlyticsWrapper.log("TimeLockHelper", "click forget btn");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("qa_enter_passport_appeal", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.compliance.protection.timelock.TimeLockHelper", "com.ss.android.ugc.aweme.compliance.protection.timelock.TimeLockHelper$3", "com_ss_android_ugc_aweme_compliance_protection_timelock_TimeLockHelper$3__onClick$___twin___", "(Landroid/view/View;)V", "0");
            if (aCListenerS0S2110000_28.s0.equals("teen_mode") && !aCListenerS0S2110000_28.z3) {
                C1315250kDo.LJII(aCListenerS0S2110000_28.s1);
            }
            Context contextLIZJ = C840820Wrt.LIZJ();
            if (!NetworkUtils.isNetworkAvailable(contextLIZJ)) {
                DmtToast.makeNeutralToast(contextLIZJ.getApplicationContext(), C817760Vvn.LJFF(R.string.__res_0x7f11891f)).show();
            } else {
                ComplianceManager complianceManager = ComplianceManager.LIZ;
                if (ComplianceManager.LJIIJ() && !ComplianceManager.LJIIL() && TeenModeServiceProxy.INSTANCE.isTeenModeON()) {
                    C1315250kDo.LJIIIZ(((View) aCListenerS0S2110000_28.l2).getContext());
                } else {
                    C1315250kDo.LJIIIIZZ(aCListenerS0S2110000_28.s0, "reset");
                }
            }
            if (aCListenerS0S2110000_28.z3) {
                C1315250kDo.LIZJ = true;
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S2110000_28.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tim6.TimeLockHelper$3", "com_ss_android_ugc_aweme_compliance_protection_timelock_TimeLockHelper$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS0S2110000_28(View view, String str, String str2, int i) {
        this.$t = i;
        this.s0 = str;
        this.z3 = false;
        this.s1 = str2;
        this.l2 = view;
    }

    public ACListenerS0S2110000_28(View view, String str, String str2, boolean z, int i) {
        this.$t = i;
        this.s0 = str;
        this.z3 = z;
        this.s1 = str2;
        this.l2 = view;
    }
}
