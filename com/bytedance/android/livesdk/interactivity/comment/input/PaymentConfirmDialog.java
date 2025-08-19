package com.bytedance.android.livesdk.interactivity.comment.input;

import X.C1261570ipE;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class PaymentConfirmDialog extends Dialog {
    public CheckBox checkBox;
    public TextView checkedText;
    public TextView contentText;
    public Button leftButton;
    public Button rightButton;
    public TextView titleText;

    public void com_bytedance_android_livesdk_interactivity_comment_input_PaymentConfirmDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_livesdk_interactivity_comment_input_PaymentConfirmDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_comment_input_PaymentConfirmDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_livesdk_interactivity_comment_input_PaymentConfirmDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_interactivity_comment_input_PaymentConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_interactivity_comment_input_PaymentConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_interactivity_comment_input_PaymentConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final CheckBox getCheckBox() {
        CheckBox checkBox = this.checkBox;
        if (checkBox != null) {
            return checkBox;
        }
        Intrinsics.throwUninitializedPropertyAccessException("checkBox");
        return null;
    }

    public final TextView getCheckedText() {
        TextView textView = this.checkedText;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("checkedText");
        return null;
    }

    public final TextView getContentText() {
        TextView textView = this.contentText;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contentText");
        return null;
    }

    public final Button getLeftButton() {
        Button button = this.leftButton;
        if (button != null) {
            return button;
        }
        Intrinsics.throwUninitializedPropertyAccessException("leftButton");
        return null;
    }

    public final Button getRightButton() {
        Button button = this.rightButton;
        if (button != null) {
            return button;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rightButton");
        return null;
    }

    public final TextView getTitleText() {
        TextView textView = this.titleText;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("titleText");
        return null;
    }

    private final void initView() {
        View viewFindViewById = findViewById(R.id.c___res_0x7f0a196a);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        setTitleText((TextView) viewFindViewById);
        View viewFindViewById2 = findViewById(R.id.c_s_res_0x7f0a1956);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        setContentText((TextView) viewFindViewById2);
        View viewFindViewById3 = findViewById(R.id.c_p_res_0x7f0a1953);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        setCheckBox((CheckBox) viewFindViewById3);
        View viewFindViewById4 = findViewById(R.id.c_q_res_0x7f0a1954);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        setCheckedText((TextView) viewFindViewById4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getCheckedText(), new ACListenerS40S0100000_2(this, 737));
        View viewFindViewById5 = findViewById(R.id.lm__res_0x7f0a4ee3);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        setLeftButton((Button) viewFindViewById5);
        View viewFindViewById6 = findViewById(R.id.r56);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        setRightButton((Button) viewFindViewById6);
    }

    public final void setCheckBox(CheckBox checkBox) {
        Intrinsics.checkNotNullParameter(checkBox, "<set-?>");
        this.checkBox = checkBox;
    }

    public final void setCheckedText(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.checkedText = textView;
    }

    public final void setContentText(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.contentText = textView;
    }

    public final void setLeftButton(Button button) {
        Intrinsics.checkNotNullParameter(button, "<set-?>");
        this.leftButton = button;
    }

    public final void setRightButton(Button button) {
        Intrinsics.checkNotNullParameter(button, "<set-?>");
        this.rightButton = button;
    }

    public final void setTitleText(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.titleText = textView;
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_comment_input_PaymentConfirmDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_interactivity_comment_input_PaymentConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(PaymentConfirmDialog paymentConfirmDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(paymentConfirmDialog, false);
        }
        paymentConfirmDialog.com_bytedance_android_livesdk_interactivity_comment_input_PaymentConfirmDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_interactivity_comment_input_PaymentConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(PaymentConfirmDialog paymentConfirmDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(paymentConfirmDialog, true);
        }
        paymentConfirmDialog.com_bytedance_android_livesdk_interactivity_comment_input_PaymentConfirmDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_interactivity_comment_input_PaymentConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(PaymentConfirmDialog paymentConfirmDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(paymentConfirmDialog, false);
        }
        paymentConfirmDialog.com_bytedance_android_livesdk_interactivity_comment_input_PaymentConfirmDialog__onStop$___twin___();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentConfirmDialog(Context context) {
        super(context, R.style.__res_0x7f120bfa);
        Intrinsics.checkNotNullParameter(context, "context");
        setContentView(R.layout.__res_0x7f0d401c);
        setCanceledOnTouchOutside(true);
        setCancelable(true);
        initView();
    }

    public final void bindData(String str, String str2, String str3) {
        getTitleText().setText(str);
        getContentText().setText(str2);
        getCheckedText().setText(str3);
    }
}
