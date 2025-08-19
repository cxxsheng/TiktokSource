package com.bytedance.android.gamecp.business.gamedetail.view;

import X.C1254720ieB;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1282904tM;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import X.C824540WGb;
import X.DialogInterfaceOnDismissListenerC824530WGa;
import X.DialogInterfaceOnDismissListenerC826280WMt;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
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
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class OrderCancelTipsDialog extends Dialog {
    public static final C824540WGb Companion = new Object() { // from class: X.0WGb
    };
    public Function0<Unit> cancelBlock;
    public TextView cancelButton;
    public Function0<Unit> confirmBlock;
    public TextView confirmButton;
    public View mContentView;
    public DialogInterface.OnDismissListener mDismissListener;
    public DialogInterface.OnShowListener mShowListener;

    public void com_bytedance_android_gamecp_business_gamedetail_view_OrderCancelTipsDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_gamecp_business_gamedetail_view_OrderCancelTipsDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_gamecp_business_gamedetail_view_OrderCancelTipsDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_gamecp_business_gamedetail_view_OrderCancelTipsDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_gamecp_business_gamedetail_view_OrderCancelTipsDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_gamecp_business_gamedetail_view_OrderCancelTipsDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_gamecp_business_gamedetail_view_OrderCancelTipsDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // android.app.Dialog
    public void show() {
        WindowManager.LayoutParams attributes;
        INVOKESPECIAL_com_bytedance_android_gamecp_business_gamedetail_view_OrderCancelTipsDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        if (getWindow() != null) {
            Window window = getWindow();
            if (window != null) {
                attributes = window.getAttributes();
                if (attributes != null) {
                    attributes.width = (int) C1282904tM.LIZ(getContext(), 280.0f);
                    attributes.height = -2;
                    attributes.gravity = 17;
                }
            } else {
                attributes = null;
            }
            Window window2 = getWindow();
            if (window2 != null) {
                window2.setAttributes(attributes);
            }
        }
    }

    @Override // android.app.Dialog
    public void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.mDismissListener = onDismissListener;
    }

    @Override // android.app.Dialog
    public void setOnShowListener(DialogInterface.OnShowListener onShowListener) {
        this.mShowListener = onShowListener;
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_gamedetail_view_OrderCancelTipsDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public final OrderCancelTipsDialog onCancel(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.cancelBlock = block;
        return this;
    }

    public final OrderCancelTipsDialog onConfirm(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.confirmBlock = block;
        return this;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderCancelTipsDialog(Context context) {
        super(context, R.style.__res_0x7f12081d);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_gamedetail_view_OrderCancelTipsDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_gamecp_business_gamedetail_view_OrderCancelTipsDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(OrderCancelTipsDialog orderCancelTipsDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(orderCancelTipsDialog, false);
        }
        orderCancelTipsDialog.com_bytedance_android_gamecp_business_gamedetail_view_OrderCancelTipsDialog__hide$___twin___();
    }

    public static void com_bytedance_android_gamecp_business_gamedetail_view_OrderCancelTipsDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(OrderCancelTipsDialog orderCancelTipsDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(orderCancelTipsDialog, true);
        }
        orderCancelTipsDialog.com_bytedance_android_gamecp_business_gamedetail_view_OrderCancelTipsDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_gamecp_business_gamedetail_view_OrderCancelTipsDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(OrderCancelTipsDialog orderCancelTipsDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(orderCancelTipsDialog, false);
        }
        orderCancelTipsDialog.com_bytedance_android_gamecp_business_gamedetail_view_OrderCancelTipsDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_gamedetail_view_OrderCancelTipsDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_android_gamecp_business_gamedetail_view_OrderCancelTipsDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_gamedetail_view_OrderCancelTipsDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_gamecp_business_gamedetail_view_OrderCancelTipsDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_gamecp_business_gamedetail_view_OrderCancelTipsDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_gamedetail_view_OrderCancelTipsDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_gamecp_business_gamedetail_view_OrderCancelTipsDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public final void initView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k2t);
        this.confirmButton = textView;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 102));
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k2s);
        this.cancelButton = textView2;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(this, 103));
        }
        DialogInterfaceOnDismissListenerC824530WGa dialogInterfaceOnDismissListenerC824530WGa = new DialogInterfaceOnDismissListenerC824530WGa(this);
        INVOKESPECIAL_com_bytedance_android_gamecp_business_gamedetail_view_OrderCancelTipsDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(this, dialogInterfaceOnDismissListenerC824530WGa);
        super.setOnShowListener(dialogInterfaceOnDismissListenerC824530WGa);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d13ff, (ViewGroup) null);
        this.mContentView = viewInflate;
        Intrinsics.checkNotNull(viewInflate);
        setContentView(viewInflate);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        View view = this.mContentView;
        Intrinsics.checkNotNull(view);
        initView(view);
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_gamedetail_view_OrderCancelTipsDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_android_gamecp_business_gamedetail_view_OrderCancelTipsDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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

    public final void initTrack(View view) {
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        GamecpTracker.LJIJI(this, view, "confirm_cancel_page", MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap(), new TrackRegisterStrategy() { // from class: X.0WGc
            @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
            public final boolean enablePageAutoRouteData() {
                return true;
            }

            @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
            public final int getAutoReportStrategy() {
                return 3;
            }
        }, true);
        TextView textView = this.confirmButton;
        if (textView != null) {
            GamecpTracker.LJIIZILJ(textView, "confirm_cancel_button", MapsKt__MapsKt.emptyMap(), new TrackRegisterStrategy() { // from class: X.0WGd
                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final int getAutoReportStrategy() {
                    return 4;
                }
            }, false, 48);
        }
        TextView textView2 = this.cancelButton;
        if (textView2 != null) {
            GamecpTracker.LJIIZILJ(textView2, "think_again", MapsKt__MapsKt.emptyMap(), new TrackRegisterStrategy() { // from class: X.0WGe
                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final int getAutoReportStrategy() {
                    return 4;
                }
            }, false, 48);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_gamedetail_view_OrderCancelTipsDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(Dialog dialog, DialogInterface.OnDismissListener onDismissListener) {
        if (onDismissListener != null && C1254720ieB.LIZIZ) {
            onDismissListener = new DialogInterfaceOnDismissListenerC826280WMt(onDismissListener);
        }
        super.setOnDismissListener(onDismissListener);
    }
}
