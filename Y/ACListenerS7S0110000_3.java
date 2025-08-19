package Y;

import X.C0XNL;
import X.C1438100nPx;
import X.C15791060c;
import X.C18573079c;
import android.view.View;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.update.UpdateLogKt;
import com.ss.android.ugc.aweme.update.dialog.ui.UpdateNotifyDialog;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes34.dex */
public class ACListenerS7S0110000_3 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public boolean z1;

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

    public static final void onClick$0(ACListenerS7S0110000_3 aCListenerS7S0110000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS7S0110000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0110000_3.class.getName());
            LIZ$0(aCListenerS7S0110000_3, view);
        }
    }

    public static final void onClick$1(ACListenerS7S0110000_3 aCListenerS7S0110000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS7S0110000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0110000_3.class.getName());
            LIZ$1(aCListenerS7S0110000_3, view);
        }
    }

    public static void LIZ$0(ACListenerS7S0110000_3 aCListenerS7S0110000_3, View view) {
        if (aCListenerS7S0110000_3.z1) {
            RxBus.LIZJ().LIZ(new C15791060c("guide_bubble"));
        }
        C18573079c c18573079c = (C18573079c) aCListenerS7S0110000_3.l0;
        C1438100nPx c1438100nPx = c18573079c.LJI;
        if (c1438100nPx != null) {
            c1438100nPx.LIZLLL();
        }
        String simpleName = null;
        c18573079c.LJI = null;
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0110000_3.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.MoreBehaviorBubbleHelper$showAnchorAsrPopup$1", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_MoreBehaviorBubbleHelper$showAnchorAsrPopup$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS7S0110000_3 aCListenerS7S0110000_3, View view) {
        String simpleName;
        ((UpdateNotifyDialog) aCListenerS7S0110000_3.l0).updateDialogActionHandler.LIZIZ();
        if (!aCListenerS7S0110000_3.z1) {
            UpdateLogKt.LJFF("dialog dismiss");
            ((UpdateNotifyDialog) aCListenerS7S0110000_3.l0).dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S0110000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.upd.di.ui.UpdateNotifyDialog$initData$3", "com_ss_android_ugc_aweme_update_dialog_ui_UpdateNotifyDialog$initData$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS7S0110000_3(Object obj, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z1 = z;
    }
}
