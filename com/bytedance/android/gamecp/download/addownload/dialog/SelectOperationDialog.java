package com.bytedance.android.gamecp.download.addownload.dialog;

import X.C1261570ipE;
import X.C818860VxZ;
import X.InterfaceC1282104tE;
import X.InterfaceC1282204tF;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.app.Dialog;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;

/* loaded from: classes23.dex */
public class SelectOperationDialog extends Dialog {
    public Activity mActivity;
    public TextView mCancelView;
    public TextView mConfirmView;
    public InterfaceC1282204tF mDeleteBtnListener;
    public String mDeleteBtnText;
    public TextView mDeleteView;
    public boolean mIsFromConfirm;
    public boolean mIsFromDelete;
    public String mMessage;
    public TextView mMessageView;
    public String mNegativeBtnText;
    public String mPositiveBtnText;
    public InterfaceC1282104tE mSelectOperationListener;

    public void com_bytedance_android_gamecp_download_addownload_dialog_SelectOperationDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_gamecp_download_addownload_dialog_SelectOperationDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_gamecp_download_addownload_dialog_SelectOperationDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_gamecp_download_addownload_dialog_SelectOperationDialog__onStop$___twin___() {
        super.onStop();
    }

    public int getCancelViewId() {
        return R.id.jqv;
    }

    public int getConfirmViewId() {
        return R.id.jq7;
    }

    public int getDeleteViewId() {
        return R.id.jq__res_0x7f0a4285;
    }

    public int getLayoutId() {
        return R.layout.__res_0x7f0d1469;
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_gamecp_download_addownload_dialog_SelectOperationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_gamecp_download_addownload_dialog_SelectOperationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_gamecp_download_addownload_dialog_SelectOperationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public void clickCancel() {
        dismiss();
    }

    public void confirm() {
        this.mIsFromConfirm = true;
        dismiss();
    }

    public void delete() {
        this.mIsFromDelete = true;
        dismiss();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        if (!this.mActivity.isFinishing()) {
            this.mActivity.finish();
        }
        if (this.mIsFromConfirm) {
            this.mSelectOperationListener.confirm();
        } else if (this.mIsFromDelete) {
            this.mDeleteBtnListener.delete();
        } else {
            this.mSelectOperationListener.cancel();
        }
    }

    private void init() {
        setContentView(LayoutInflater.from(this.mActivity.getApplicationContext()).inflate(getLayoutId(), (ViewGroup) null));
        this.mConfirmView = (TextView) findViewById(getConfirmViewId());
        this.mCancelView = (TextView) findViewById(getCancelViewId());
        this.mMessageView = (TextView) findViewById(R.id.jss);
        this.mDeleteView = (TextView) findViewById(R.id.jq__res_0x7f0a4285);
        if (!TextUtils.isEmpty(this.mPositiveBtnText)) {
            this.mConfirmView.setText(this.mPositiveBtnText);
        }
        if (!TextUtils.isEmpty(this.mNegativeBtnText)) {
            this.mCancelView.setText(this.mNegativeBtnText);
        }
        if (!TextUtils.isEmpty(this.mDeleteBtnText)) {
            this.mDeleteView.setText(this.mDeleteBtnText);
        } else {
            this.mDeleteView.setVisibility(8);
        }
        if (!TextUtils.isEmpty(this.mMessage)) {
            this.mMessageView.setText(this.mMessage);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mConfirmView, new ACListenerS40S0100000_2(this, 134));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mCancelView, new ACListenerS40S0100000_2(this, 135));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mDeleteView, new ACListenerS40S0100000_2(this, 136));
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_download_addownload_dialog_SelectOperationDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_gamecp_download_addownload_dialog_SelectOperationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(SelectOperationDialog selectOperationDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(selectOperationDialog, false);
        }
        selectOperationDialog.com_bytedance_android_gamecp_download_addownload_dialog_SelectOperationDialog__hide$___twin___();
    }

    public static void com_bytedance_android_gamecp_download_addownload_dialog_SelectOperationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(SelectOperationDialog selectOperationDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(selectOperationDialog, true);
        }
        selectOperationDialog.com_bytedance_android_gamecp_download_addownload_dialog_SelectOperationDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_gamecp_download_addownload_dialog_SelectOperationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(SelectOperationDialog selectOperationDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(selectOperationDialog, false);
        }
        selectOperationDialog.com_bytedance_android_gamecp_download_addownload_dialog_SelectOperationDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public SelectOperationDialog(Activity activity, String str, String str2, String str3, String str4, boolean z, InterfaceC1282104tE interfaceC1282104tE, InterfaceC1282204tF interfaceC1282204tF) {
        super(activity, R.style.__res_0x7f12082d);
        this.mActivity = activity;
        this.mSelectOperationListener = interfaceC1282104tE;
        this.mMessage = str;
        this.mPositiveBtnText = str2;
        this.mNegativeBtnText = str3;
        this.mDeleteBtnText = str4;
        this.mDeleteBtnListener = interfaceC1282204tF;
        setCanceledOnTouchOutside(z);
        init();
    }
}
