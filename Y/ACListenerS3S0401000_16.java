package Y;

import X.C0XNL;
import X.C21292518Ee;
import X.C2324461Fs1;
import X.C2324481Fs3;
import X.C2324491Fs4;
import X.C2324521Fs7;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import t.TimonTransmit;

/* loaded from: classes9.dex */
public class ACListenerS3S0401000_16 implements View.OnClickListener {
    public final int $t;
    public int i4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static final void onClick$0(ACListenerS3S0401000_16 aCListenerS3S0401000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS3S0401000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0401000_16.class.getName());
            LIZ$0(aCListenerS3S0401000_16, view);
        }
    }

    public static final void onClick$1(ACListenerS3S0401000_16 aCListenerS3S0401000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS3S0401000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0401000_16.class.getName());
            LIZ$1(aCListenerS3S0401000_16, view);
        }
    }

    public static void LIZ$0(ACListenerS3S0401000_16 aCListenerS3S0401000_16, final View view) {
        aCListenerS3S0401000_16.getClass();
        view.setEnabled(false);
        TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0QPI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                view.setEnabled(true);
            }
        }, 800L);
        ((C2324461Fs1) aCListenerS3S0401000_16.l1).LIZIZ.LIZ((View) aCListenerS3S0401000_16.l0, (C21292518Ee) aCListenerS3S0401000_16.l2, (C2324481Fs3) aCListenerS3S0401000_16.l3, aCListenerS3S0401000_16.i4);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS3S0401000_16.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ass1.lis.hol.ReceiveBottomSugListViewBinder$ViewHolder$onBind$lambda$1$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_commerce_sdk_assistant_list_holder_ReceiveBottomSugListViewBinder$ViewHolder$onBind$lambda$1$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS3S0401000_16 aCListenerS3S0401000_16, final View view) {
        aCListenerS3S0401000_16.getClass();
        view.setEnabled(false);
        TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0QPK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                view.setEnabled(true);
            }
        }, 800L);
        ((C2324521Fs7) aCListenerS3S0401000_16.l1).LIZIZ.LIZIZ((View) aCListenerS3S0401000_16.l0, (C21292518Ee) aCListenerS3S0401000_16.l2, (C2324491Fs4) aCListenerS3S0401000_16.l3, aCListenerS3S0401000_16.i4);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS3S0401000_16.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ass1.lis.hol.ReceiveBottomTryAskingViewBinder$ViewHolder$onBind$lambda$1$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_commerce_sdk_assistant_list_holder_ReceiveBottomTryAskingViewBinder$ViewHolder$onBind$lambda$1$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS3S0401000_16(Object obj, Object obj2, Object obj3, Object obj4, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
        this.i4 = i;
    }
}
