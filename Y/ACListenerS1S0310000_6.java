package Y;

import X.C0XNL;
import X.C1691770u16;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnUnitType;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.EntertainmentButtonInfo;
import defpackage.v2;

/* loaded from: classes52.dex */
public class ACListenerS1S0310000_6 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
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

    public static final void onClick$0(ACListenerS1S0310000_6 aCListenerS1S0310000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS1S0310000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0310000_6.class.getName());
            LIZ$0(aCListenerS1S0310000_6, view);
        }
    }

    public static final void onClick$1(ACListenerS1S0310000_6 aCListenerS1S0310000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS1S0310000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0310000_6.class.getName());
            LIZ$1(aCListenerS1S0310000_6, view);
        }
    }

    public static void LIZ$1(ACListenerS1S0310000_6 aCListenerS1S0310000_6, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS1S0310000_6.l0)) {
            ((C1691770u16) aCListenerS1S0310000_6.l1).LJJ((EntertainmentButtonInfo) aCListenerS1S0310000_6.l2, aCListenerS1S0310000_6.z3, BtnUnitType.SINGLE);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0310000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.adc.bot23.newdelegate.AutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$onInitSingleButton$lambda$2$lambda$1$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_payment_adcharge_bottomaction_newdelegate_AutoUnlockCurrentSeriesVipWithIaaBottomActionDelegate$onInitSingleButton$lambda$2$lambda$1$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$0(Y.ACListenerS1S0310000_6 r13, android.view.View r14) {
        /*
            Method dump skipped, instructions count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS1S0310000_6.LIZ$0(Y.ACListenerS1S0310000_6, android.view.View):void");
    }

    public ACListenerS1S0310000_6(Object obj, Object obj2, Object obj3, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.z3 = z;
    }
}
