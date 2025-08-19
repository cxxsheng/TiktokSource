package com.bytedance.android.gamecp.business.gamedetail.component.basicinfo;

import X.C1261570ipE;
import X.C818860VxZ;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ICPRegistrationDialog extends Dialog {
    public TextView confirmText;
    public TextView contentText;
    public TextView titleText;

    public void com_bytedance_android_gamecp_business_gamedetail_component_basicinfo_ICPRegistrationDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_gamecp_business_gamedetail_component_basicinfo_ICPRegistrationDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_gamecp_business_gamedetail_component_basicinfo_ICPRegistrationDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_gamecp_business_gamedetail_component_basicinfo_ICPRegistrationDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_gamecp_business_gamedetail_component_basicinfo_ICPRegistrationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_gamecp_business_gamedetail_component_basicinfo_ICPRegistrationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_gamecp_business_gamedetail_component_basicinfo_ICPRegistrationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final TextView getConfirmText() {
        TextView textView = this.confirmText;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("confirmText");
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

    public final TextView getTitleText() {
        TextView textView = this.titleText;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("titleText");
        return null;
    }

    private final void initView() {
        View viewFindViewById = findViewById(R.id.jvn);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        setTitleText((TextView) viewFindViewById);
        View viewFindViewById2 = findViewById(R.id.jvm);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        setContentText((TextView) viewFindViewById2);
        View viewFindViewById3 = findViewById(R.id.jvo);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        setConfirmText((TextView) viewFindViewById3);
    }

    public final void bindData(String str) {
        getContentText().setText(str);
    }

    public final void setConfirmText(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.confirmText = textView;
    }

    public final void setContentText(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.contentText = textView;
    }

    public final void setTitleText(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.titleText = textView;
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_gamedetail_component_basicinfo_ICPRegistrationDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_gamecp_business_gamedetail_component_basicinfo_ICPRegistrationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(ICPRegistrationDialog iCPRegistrationDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(iCPRegistrationDialog, false);
        }
        iCPRegistrationDialog.com_bytedance_android_gamecp_business_gamedetail_component_basicinfo_ICPRegistrationDialog__hide$___twin___();
    }

    public static void com_bytedance_android_gamecp_business_gamedetail_component_basicinfo_ICPRegistrationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(ICPRegistrationDialog iCPRegistrationDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(iCPRegistrationDialog, true);
        }
        iCPRegistrationDialog.com_bytedance_android_gamecp_business_gamedetail_component_basicinfo_ICPRegistrationDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_gamecp_business_gamedetail_component_basicinfo_ICPRegistrationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(ICPRegistrationDialog iCPRegistrationDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(iCPRegistrationDialog, false);
        }
        iCPRegistrationDialog.com_bytedance_android_gamecp_business_gamedetail_component_basicinfo_ICPRegistrationDialog__onStop$___twin___();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ICPRegistrationDialog(Context context) {
        super(context, R.style.__res_0x7f12081d);
        Intrinsics.checkNotNullParameter(context, "context");
        setContentView(R.layout.__res_0x7f0d1392);
        setCanceledOnTouchOutside(true);
        setCancelable(true);
        initView();
    }
}
