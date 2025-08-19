package com.bytedance.android.ec.common.impl.view;

import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C321390Cc2;
import X.C818860VxZ;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.promotion.ECResultDialogContentVO;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class ECShowResultDialog extends Dialog {
    public final Function0<Unit> cancelBtnCallback;
    public final Function0<Unit> confirmBtnCallback;
    public final Function0<Unit> dismissDialogCallback;
    public TextView mConfirmTextView;
    public TextView mContentTextView;
    public TextView mTitleTextView;
    public TextView multiCancelBtn;
    public TextView multiConfirmBtn;
    public ConstraintLayout multipleOptionsLayout;
    public final ECResultDialogContentVO resultDialogContent;
    public final Function0<Unit> showDialogCallback;
    public final int type;

    public void com_bytedance_android_ec_common_impl_view_ECShowResultDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_ec_common_impl_view_ECShowResultDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_ec_common_impl_view_ECShowResultDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_ec_common_impl_view_ECShowResultDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_ec_common_impl_view_ECShowResultDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_ec_common_impl_view_ECShowResultDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_ec_common_impl_view_ECShowResultDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        Function0<Unit> function0 = this.dismissDialogCallback;
        if (function0 != null) {
            function0.invoke();
        }
        dismiss();
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_android_ec_common_impl_view_ECShowResultDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        Function0<Unit> function0 = this.showDialogCallback;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final void setContent() {
        ECResultDialogContentVO eCResultDialogContentVO = this.resultDialogContent;
        if (eCResultDialogContentVO != null) {
            TextView textView = this.mTitleTextView;
            if (textView != null) {
                textView.setText(eCResultDialogContentVO.getTitle());
            }
            TextView textView2 = this.mContentTextView;
            if (textView2 != null) {
                textView2.setText(eCResultDialogContentVO.getContent());
            }
            if (this.type == 0) {
                configSingleOption(eCResultDialogContentVO);
            } else {
                configMultiOption(eCResultDialogContentVO);
            }
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_ec_common_impl_view_ECShowResultDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_ec_common_impl_view_ECShowResultDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_ec_common_impl_view_ECShowResultDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(ECShowResultDialog eCShowResultDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(eCShowResultDialog, false);
        }
        eCShowResultDialog.com_bytedance_android_ec_common_impl_view_ECShowResultDialog__hide$___twin___();
    }

    public static void com_bytedance_android_ec_common_impl_view_ECShowResultDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(ECShowResultDialog eCShowResultDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(eCShowResultDialog, true);
        }
        eCShowResultDialog.com_bytedance_android_ec_common_impl_view_ECShowResultDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_ec_common_impl_view_ECShowResultDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(ECShowResultDialog eCShowResultDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(eCShowResultDialog, false);
        }
        eCShowResultDialog.com_bytedance_android_ec_common_impl_view_ECShowResultDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_bytedance_android_ec_common_impl_view_ECShowResultDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_android_ec_common_impl_view_ECShowResultDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_ec_common_impl_view_ECShowResultDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_ec_common_impl_view_ECShowResultDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_ec_common_impl_view_ECShowResultDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_ec_common_impl_view_ECShowResultDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_ec_common_impl_view_ECShowResultDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    private final void configSingleOption(ECResultDialogContentVO eCResultDialogContentVO) {
        ConstraintLayout constraintLayout = this.multipleOptionsLayout;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
        TextView textView = this.mConfirmTextView;
        if (textView != null) {
            textView.setVisibility(0);
            textView.setText(eCResultDialogContentVO.getConfirm());
            C321390Cc2.LIZIZ(textView, null, null, new ALambdaS890S0100000_6(this, 3));
        }
    }

    private final void setDialogWidth(Context context) {
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
            window.setBackgroundDrawableResource(R.color.transparent);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_ec_common_impl_view_ECShowResultDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_android_ec_common_impl_view_ECShowResultDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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

    private final void configMultiOption(ECResultDialogContentVO eCResultDialogContentVO) {
        ConstraintLayout constraintLayout = this.multipleOptionsLayout;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
            TextView textView = this.multiConfirmBtn;
            if (textView != null) {
                textView.setText(eCResultDialogContentVO.getConfirm());
            }
            TextView textView2 = this.multiCancelBtn;
            if (textView2 != null) {
                textView2.setText(eCResultDialogContentVO.getCancel());
            }
            TextView textView3 = this.multiConfirmBtn;
            if (textView3 != null) {
                C321390Cc2.LIZIZ(textView3, null, null, new ALambdaS890S0100000_6(this, 1));
            }
            TextView textView4 = this.multiCancelBtn;
            if (textView4 != null) {
                C321390Cc2.LIZIZ(textView4, null, null, new ALambdaS890S0100000_6(this, 2));
            }
        }
        TextView textView5 = this.mConfirmTextView;
        if (textView5 != null) {
            textView5.setVisibility(8);
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d345c);
        this.mContentTextView = (TextView) findViewById(R.id.xpe);
        this.mTitleTextView = (TextView) findViewById(R.id.tv_title);
        this.mConfirmTextView = (TextView) findViewById(R.id.tv_confirm);
        this.multipleOptionsLayout = (ConstraintLayout) findViewById(R.id.rv1);
        this.multiConfirmBtn = (TextView) findViewById(R.id.c_b);
        this.multiCancelBtn = (TextView) findViewById(R.id.cancel_btn);
        setDialogWidth(getContext());
        setContent();
        setCanceledOnTouchOutside(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECShowResultDialog(Context mContext, ECResultDialogContentVO eCResultDialogContentVO, int i, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Function0<Unit> function04) {
        super(mContext);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.resultDialogContent = eCResultDialogContentVO;
        this.type = i;
        this.showDialogCallback = function0;
        this.dismissDialogCallback = function02;
        this.cancelBtnCallback = function03;
        this.confirmBtnCallback = function04;
    }
}
