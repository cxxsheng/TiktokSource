package Y;

import X.C0N1O;
import X.C0XNL;
import X.C591020Mzx;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.mall.homepage.card.flexible.ECMallFlexibleNativeCard;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes7.dex */
public class ACListenerS15S0300000_14 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static final void onClick$0(ACListenerS15S0300000_14 aCListenerS15S0300000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS15S0300000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS15S0300000_14.class.getName());
            LIZ$0(aCListenerS15S0300000_14, view);
        }
    }

    public static final void onClick$1(ACListenerS15S0300000_14 aCListenerS15S0300000_14, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS15S0300000_14, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS15S0300000_14.class.getName());
            LIZ$1(aCListenerS15S0300000_14, view);
        }
    }

    public static void LIZ$1(ACListenerS15S0300000_14 aCListenerS15S0300000_14, View view) {
        String simpleName;
        ((C0N1O) aCListenerS15S0300000_14.l0).onComponentClick();
        ((C591020Mzx) aCListenerS15S0300000_14.l1).LIZ.LIZ((ECMallFlexibleNativeCard) aCListenerS15S0300000_14.l2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS15S0300000_14.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.flexible.ev.EventBinder$bindEvents$3", "com_bytedance_android_shopping_mall_homepage_card_flexible_event_EventBinder$bindEvents$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e A[PHI: r1
      0x004e: PHI (r1v16 android.app.Activity) = (r1v5 android.app.Activity), (r1v2 android.app.Activity) binds: [B:12:0x004c, B:7:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$0(Y.ACListenerS15S0300000_14 r11, android.view.View r12) {
        /*
            Method dump skipped, instructions count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS15S0300000_14.LIZ$0(Y.ACListenerS15S0300000_14, android.view.View):void");
    }

    public ACListenerS15S0300000_14(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
