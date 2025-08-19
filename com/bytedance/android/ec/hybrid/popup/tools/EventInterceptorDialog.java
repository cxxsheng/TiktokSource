package com.bytedance.android.ec.hybrid.popup.tools;

import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C1889207Lj;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.ECHybridExtensionsKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class EventInterceptorDialog extends Dialog {
    public static final C1889207Lj Companion = new Object() { // from class: X.07Lj
    };
    public static final Lazy<Integer> switch$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(100));
    public boolean enableEventDispatchToActivity;

    public void com_bytedance_android_ec_hybrid_popup_tools_EventInterceptorDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_ec_hybrid_popup_tools_EventInterceptorDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_ec_hybrid_popup_tools_EventInterceptorDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_ec_hybrid_popup_tools_EventInterceptorDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_ec_hybrid_popup_tools_EventInterceptorDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_ec_hybrid_popup_tools_EventInterceptorDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_ec_hybrid_popup_tools_EventInterceptorDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final boolean getEnableEventDispatchToActivity() {
        return this.enableEventDispatchToActivity;
    }

    @Override // android.app.Dialog
    public void show() {
        Companion.getClass();
        Integer value = switch$delegate.getValue();
        if (value != null && value.intValue() == 1) {
            requestWindowFeature(1);
        }
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 131072);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window2, 8, 8);
        }
        INVOKESPECIAL_com_bytedance_android_ec_hybrid_popup_tools_EventInterceptorDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        Window window3 = getWindow();
        if (window3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window3, 8);
        }
    }

    public final void setEnableEventDispatchToActivity(boolean z) {
        this.enableEventDispatchToActivity = z;
    }

    public static void INVOKESPECIAL_com_bytedance_android_ec_hybrid_popup_tools_EventInterceptorDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventInterceptorDialog(Context context) {
        super(context, R.style.__res_0x7f120461);
        Intrinsics.checkNotNullParameter(context, "context");
        setCancelable(false);
    }

    public static void INVOKESPECIAL_com_bytedance_android_ec_hybrid_popup_tools_EventInterceptorDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_ec_hybrid_popup_tools_EventInterceptorDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(EventInterceptorDialog eventInterceptorDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(eventInterceptorDialog, false);
        }
        eventInterceptorDialog.com_bytedance_android_ec_hybrid_popup_tools_EventInterceptorDialog__hide$___twin___();
    }

    public static void com_bytedance_android_ec_hybrid_popup_tools_EventInterceptorDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(EventInterceptorDialog eventInterceptorDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(eventInterceptorDialog, true);
        }
        eventInterceptorDialog.com_bytedance_android_ec_hybrid_popup_tools_EventInterceptorDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_ec_hybrid_popup_tools_EventInterceptorDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(EventInterceptorDialog eventInterceptorDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(eventInterceptorDialog, false);
        }
        eventInterceptorDialog.com_bytedance_android_ec_hybrid_popup_tools_EventInterceptorDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_bytedance_android_ec_hybrid_popup_tools_EventInterceptorDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_android_ec_hybrid_popup_tools_EventInterceptorDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_ec_hybrid_popup_tools_EventInterceptorDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_ec_hybrid_popup_tools_EventInterceptorDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_ec_hybrid_popup_tools_EventInterceptorDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 32, 32);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_ec_hybrid_popup_tools_EventInterceptorDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_ec_hybrid_popup_tools_EventInterceptorDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
        if (dialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((dialog instanceof BottomSheetDialog) || (dialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (dialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        DialogLancet.addEyeProtectionMaskView(dialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_ec_hybrid_popup_tools_EventInterceptorDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_android_ec_hybrid_popup_tools_EventInterceptorDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((dialog instanceof Dialog) && dialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(dialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (dialog instanceof Dialog) && dialog != null) {
                c2252541CzJ.LJIIIIZZ(dialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (dialog instanceof Dialog) && dialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(dialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (dialog instanceof Dialog) && dialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(dialog));
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (this.enableEventDispatchToActivity) {
            Activity activityFindActivity = ECHybridExtensionsKt.findActivity(getContext());
            if (activityFindActivity != null) {
                MotionEvent motionEventObtain = MotionEvent.obtain(ev);
                motionEventObtain.setLocation(ev.getRawX() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activityFindActivity.getWindow()).getX(), ev.getRawY() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activityFindActivity.getWindow()).getY());
                activityFindActivity.dispatchTouchEvent(motionEventObtain);
            } else {
                dismiss();
            }
        }
        return super.dispatchTouchEvent(ev);
    }
}
