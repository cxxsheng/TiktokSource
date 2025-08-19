package Y;

import X.C05I6;
import X.C0XNL;
import X.C1114390ezq;
import X.C15GE;
import X.C15GI;
import X.C439840H6l;
import X.C463080Hz5;
import android.app.Activity;
import android.app.Dialog;
import android.content.ComponentName;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.service.shortcut.AddShortcutExperiment;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.shortcut.BdpShortcutService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.user.engagement.common.settings.widget.WidgetAddAbilityType;
import com.bytedance.user.engagement.widget.add.ability.AppDialogAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.awemepushapi.IPushPermissionGuideData;
import com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback;
import com.ss.android.ugc.push.permission_dialog.popupnotice.PushPermissionPopupNoticeManager$setUserSetting$1;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes3.dex */
public class ACListenerS11S0300000_10 implements View.OnClickListener {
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
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS11S0300000_10 aCListenerS11S0300000_10, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS11S0300000_10, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS11S0300000_10.class.getName());
            LIZ$0(aCListenerS11S0300000_10, view);
        }
    }

    public static final void onClick$3(ACListenerS11S0300000_10 aCListenerS11S0300000_10, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS11S0300000_10, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS11S0300000_10.class.getName());
            LIZ$1(aCListenerS11S0300000_10, view);
        }
    }

    public static final void onClick$4(ACListenerS11S0300000_10 aCListenerS11S0300000_10, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS11S0300000_10, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS11S0300000_10.class.getName());
            LIZ$2(aCListenerS11S0300000_10, view);
        }
    }

    public static final void onClick$1(ACListenerS11S0300000_10 aCListenerS11S0300000_10, View view) {
        AppDialogAbility this$0 = (AppDialogAbility) aCListenerS11S0300000_10.l0;
        ComponentName widgetComponent = (ComponentName) aCListenerS11S0300000_10.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(widgetComponent, "$widgetComponent");
        C463080Hz5.LIZ(this$0.n, "user reject widget add request");
        this$0.LJIILLIIL("cancel");
        this$0.LIZ(widgetComponent, 2, "user_reject", true);
    }

    public static final void onClick$2(ACListenerS11S0300000_10 aCListenerS11S0300000_10, View view) {
        AppDialogAbility this$0 = (AppDialogAbility) aCListenerS11S0300000_10.l0;
        ComponentName widgetComponent = (ComponentName) aCListenerS11S0300000_10.l1;
        Function3<? super WidgetAddAbilityType, ? super Integer, ? super String, Unit> function3 = (Function3) aCListenerS11S0300000_10.l2;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(widgetComponent, "$widgetComponent");
        C463080Hz5.LIZ(this$0.n, "user agree widget add request");
        this$0.k = System.currentTimeMillis();
        this$0.LJIILLIIL("confirm");
        this$0.LJIILJJIL(widgetComponent, function3);
    }

    public static void LIZ$0(ACListenerS11S0300000_10 aCListenerS11S0300000_10, View view) {
        String simpleName;
        ((Dialog) aCListenerS11S0300000_10.l0).dismiss();
        if (((Boolean) AddShortcutExperiment.LJ.getValue()).booleanValue()) {
            ((BdpShortcutService) BdpManager.getInst().getService(BdpShortcutService.class)).goAddDesktopPermissionSettingsPage((Activity) aCListenerS11S0300000_10.l1);
        } else {
            C439840H6l.LIZ((Activity) aCListenerS11S0300000_10.l1);
        }
        C05I6 c05i6 = (C05I6) aCListenerS11S0300000_10.l2;
        if (c05i6 != null) {
            c05i6.onClickEvent(1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS11S0300000_10.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.bd.app.se.sho2.ShortcutGuideDialogUtil$5", "com_bytedance_bdp_appbase_service_shortcut_ShortcutGuideDialogUtil$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$1(ACListenerS11S0300000_10 aCListenerS11S0300000_10, View view) {
        DuxPopupNotice duxPopupNotice = (DuxPopupNotice) ((Ref.ObjectRef) aCListenerS11S0300000_10.l0).element;
        String simpleName = null;
        if (duxPopupNotice != null) {
            duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
        C1114390ezq.LIZ.getClass();
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new PushPermissionPopupNoticeManager$setUserSetting$1(null), 3, null);
        IPushPermissionGuideData iPushPermissionGuideData = (IPushPermissionGuideData) aCListenerS11S0300000_10.l1;
        final FragmentActivity fragmentActivity = (FragmentActivity) aCListenerS11S0300000_10.l2;
        C15GI.LJIIL(iPushPermissionGuideData, "bottom_banner", "popup_notice", null, new IPushPermissionRequestCallback() { // from class: X.0Hyf
            @Override // com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback
            public final void onPermissionDenied() {
                DuxToast.showText(fragmentActivity, R.string.__res_0x7f117268);
            }

            @Override // com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback
            public final void onPermissionGranted() {
                DuxToast.showText(fragmentActivity, R.string.__res_0x7f11726a);
            }
        });
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS11S0300000_10.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.pus.per3.pop21.PushPermissionPopupNoticeManager$makeDefaultPushBottomNotice$1$2$1", "com_ss_android_ugc_push_permission_dialog_popupnotice_PushPermissionPopupNoticeManager$makeDefaultPushBottomNotice$1$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$2(ACListenerS11S0300000_10 aCListenerS11S0300000_10, View view) {
        DuxPopupNotice duxPopupNotice = (DuxPopupNotice) ((Ref.ObjectRef) aCListenerS11S0300000_10.l0).element;
        String simpleName = null;
        if (duxPopupNotice != null) {
            duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
        DuxToast.showText((FragmentActivity) aCListenerS11S0300000_10.l1, R.string.__res_0x7f117268);
        C15GE.LIZ(((IPushPermissionGuideData) aCListenerS11S0300000_10.l2).getEnterFrom(), "bottom_banner", "close", "popup_notice", null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS11S0300000_10.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.pus.per3.pop21.PushPermissionPopupNoticeManager$makeDefaultPushBottomNotice$1$3$1", "com_ss_android_ugc_push_permission_dialog_popupnotice_PushPermissionPopupNoticeManager$makeDefaultPushBottomNotice$1$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS11S0300000_10(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
