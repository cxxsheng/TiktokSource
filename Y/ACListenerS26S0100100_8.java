package Y;

import X.C0FTC;
import X.C0FTD;
import X.C0FTE;
import X.C0XNL;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.module.subscription.SubscriptionAction;
import com.ss.android.ugc.aweme.im.sdk.module.subscription.SubscriptionMoreDialog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public class ACListenerS26S0100100_8 implements View.OnClickListener {
    public final int $t;
    public long j1;
    public Object l0;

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

    public static final void onClick$0(ACListenerS26S0100100_8 aCListenerS26S0100100_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS26S0100100_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS26S0100100_8.class.getName());
            LIZ$0(aCListenerS26S0100100_8, view);
        }
    }

    public static final void onClick$1(ACListenerS26S0100100_8 aCListenerS26S0100100_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS26S0100100_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS26S0100100_8.class.getName());
            LIZ$1(aCListenerS26S0100100_8, view);
        }
    }

    public static void LIZ$0(ACListenerS26S0100100_8 aCListenerS26S0100100_8, View view) {
        String simpleName;
        aCListenerS26S0100100_8.getClass();
        C0FTD c0ftdLIZ = C0FTC.LIZ(((SubscriptionMoreDialog) aCListenerS26S0100100_8.l0).getContext());
        if (c0ftdLIZ != null) {
            SubscriptionAction action = SubscriptionAction.DELETE;
            long j = aCListenerS26S0100100_8.j1;
            Intrinsics.checkNotNullParameter(action, "action");
            c0ftdLIZ.a.setValue(new C0FTE(action, j));
        }
        ((SubscriptionMoreDialog) aCListenerS26S0100100_8.l0).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS26S0100100_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.sub12.SubscriptionMoreDialog$onViewCreated$1", "com_ss_android_ugc_aweme_im_sdk_module_subscription_SubscriptionMoreDialog$onViewCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS26S0100100_8 aCListenerS26S0100100_8, View view) {
        String simpleName;
        aCListenerS26S0100100_8.getClass();
        C0FTD c0ftdLIZ = C0FTC.LIZ(((SubscriptionMoreDialog) aCListenerS26S0100100_8.l0).getContext());
        if (c0ftdLIZ != null) {
            SubscriptionAction action = SubscriptionAction.UN_FOLLOW;
            long j = aCListenerS26S0100100_8.j1;
            Intrinsics.checkNotNullParameter(action, "action");
            c0ftdLIZ.a.setValue(new C0FTE(action, j));
        }
        ((SubscriptionMoreDialog) aCListenerS26S0100100_8.l0).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS26S0100100_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.sub12.SubscriptionMoreDialog$onViewCreated$2", "com_ss_android_ugc_aweme_im_sdk_module_subscription_SubscriptionMoreDialog$onViewCreated$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS26S0100100_8(SubscriptionMoreDialog subscriptionMoreDialog, long j, int i) {
        this.$t = i;
        this.l0 = subscriptionMoreDialog;
        this.j1 = j;
    }
}
