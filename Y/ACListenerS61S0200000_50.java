package Y;

import X.C0XNL;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.home.HomeController;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.event.EcomModuleClickEvent;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public class ACListenerS61S0200000_50 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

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

    public static final void onClick$0(ACListenerS61S0200000_50 aCListenerS61S0200000_50, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS61S0200000_50, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS61S0200000_50.class.getName());
            LIZ$0(aCListenerS61S0200000_50, view);
        }
    }

    public static final void onClick$1(ACListenerS61S0200000_50 aCListenerS61S0200000_50, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS61S0200000_50, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS61S0200000_50.class.getName());
            LIZ$1(aCListenerS61S0200000_50, view);
        }
    }

    public static final void onClick$2(ACListenerS61S0200000_50 aCListenerS61S0200000_50, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS61S0200000_50, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS61S0200000_50.class.getName());
            LIZ$2(aCListenerS61S0200000_50, view);
        }
    }

    public static void LIZ$0(ACListenerS61S0200000_50 aCListenerS61S0200000_50, final View view) {
        aCListenerS61S0200000_50.getClass();
        view.setEnabled(false);
        TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.1FtH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                view.setEnabled(true);
            }
        }, 800L);
        EcomModuleClickEvent ecomModuleClickEvent = new EcomModuleClickEvent();
        ecomModuleClickEvent.LJI = "close";
        ecomModuleClickEvent.LIZLLL = ((HomeController) aCListenerS61S0200000_50.l1).LJI.LIZ();
        ecomModuleClickEvent.LIZJ(((HomeController) aCListenerS61S0200000_50.l1).LIZLLL, null, null);
        ((HomeController) aCListenerS61S0200000_50.l1).LJIIJJI.invoke();
        Context baseContext = ((HomeController) aCListenerS61S0200000_50.l1).LIZ;
        if (baseContext != null) {
            while (true) {
                if (baseContext instanceof ContextWrapper) {
                    if (baseContext instanceof Activity) {
                        Activity activity = (Activity) baseContext;
                        if (activity != null) {
                            activity.finish();
                        }
                    } else {
                        baseContext = ((ContextWrapper) baseContext).getBaseContext();
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS61S0200000_50.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.aia.hom.HomeController$initExit$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_commerce_sdk_aiassistant_home_HomeController$initExit$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS61S0200000_50 aCListenerS61S0200000_50, final View view) {
        aCListenerS61S0200000_50.getClass();
        view.setEnabled(false);
        TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.1FtI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                view.setEnabled(true);
            }
        }, 800L);
        View view2 = (View) aCListenerS61S0200000_50.l0;
        ((HomeController) aCListenerS61S0200000_50.l1).LJFF.pause(true);
        view2.setVisibility(8);
        EcomModuleClickEvent ecomModuleClickEvent = new EcomModuleClickEvent();
        ecomModuleClickEvent.LJI = "pause_send";
        ecomModuleClickEvent.LIZLLL = ((HomeController) aCListenerS61S0200000_50.l1).LJI.LIZ();
        ecomModuleClickEvent.LIZJ(((HomeController) aCListenerS61S0200000_50.l1).LIZLLL, null, null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS61S0200000_50.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.aia.hom.HomeController$initPause$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_commerce_sdk_aiassistant_home_HomeController$initPause$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$2(Y.ACListenerS61S0200000_50 r4, android.view.View r5) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS61S0200000_50.LIZ$2(Y.ACListenerS61S0200000_50, android.view.View):void");
    }

    public ACListenerS61S0200000_50(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
