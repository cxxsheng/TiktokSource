package com.bytedance.android.livesdk.chatroom.ui;

import X.C1261570ipE;
import X.C818860VxZ;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class BannedTipsDialog extends Dialog {
    public TextView mContentText;
    public Button mLeftButton;
    public Button mRightButton;
    public TextView mRoomCenterPadding;
    public View mTipsContainer;
    public View mTipsIcon;
    public TextView mTipsText;
    public TextView mTitleText;

    public void com_bytedance_android_livesdk_chatroom_ui_BannedTipsDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_livesdk_chatroom_ui_BannedTipsDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_BannedTipsDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_livesdk_chatroom_ui_BannedTipsDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_chatroom_ui_BannedTipsDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_chatroom_ui_BannedTipsDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_chatroom_ui_BannedTipsDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final TextView getMContentText() {
        return this.mContentText;
    }

    public final Button getMLeftButton() {
        return this.mLeftButton;
    }

    public final Button getMRightButton() {
        return this.mRightButton;
    }

    public final TextView getMRoomCenterPadding() {
        return this.mRoomCenterPadding;
    }

    public final View getMTipsContainer() {
        return this.mTipsContainer;
    }

    public final View getMTipsIcon() {
        return this.mTipsIcon;
    }

    public final TextView getMTipsText() {
        return this.mTipsText;
    }

    public final TextView getMTitleText() {
        return this.mTitleText;
    }

    private final void initView() {
        this.mTitleText = (TextView) findViewById(R.id.wfg);
        this.mContentText = (TextView) findViewById(R.id.wfb);
        this.mTipsText = (TextView) findViewById(R.id._0lq_res_0x7f0aad3e);
        this.mRightButton = (Button) findViewById(R.id.wgn);
        this.mTipsContainer = findViewById(R.id._0lr_res_0x7f0aad3f);
        this.mTipsIcon = findViewById(R.id._0ls_res_0x7f0aad40);
        this.mLeftButton = (Button) findViewById(R.id.wgc);
        this.mRoomCenterPadding = (TextView) findViewById(R.id.wff);
    }

    public final void setMContentText(TextView textView) {
        this.mContentText = textView;
    }

    public final void setMLeftButton(Button button) {
        this.mLeftButton = button;
    }

    public final void setMRightButton(Button button) {
        this.mRightButton = button;
    }

    public final void setMRoomCenterPadding(TextView textView) {
        this.mRoomCenterPadding = textView;
    }

    public final void setMTipsContainer(View view) {
        this.mTipsContainer = view;
    }

    public final void setMTipsIcon(View view) {
        this.mTipsIcon = view;
    }

    public final void setMTipsText(TextView textView) {
        this.mTipsText = textView;
    }

    public final void setMTitleText(TextView textView) {
        this.mTitleText = textView;
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_BannedTipsDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_BannedTipsDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(BannedTipsDialog bannedTipsDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(bannedTipsDialog, false);
        }
        bannedTipsDialog.com_bytedance_android_livesdk_chatroom_ui_BannedTipsDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_BannedTipsDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(BannedTipsDialog bannedTipsDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(bannedTipsDialog, true);
        }
        bannedTipsDialog.com_bytedance_android_livesdk_chatroom_ui_BannedTipsDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_BannedTipsDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(BannedTipsDialog bannedTipsDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(bannedTipsDialog, false);
        }
        bannedTipsDialog.com_bytedance_android_livesdk_chatroom_ui_BannedTipsDialog__onStop$___twin___();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannedTipsDialog(Context context) {
        super(context, R.style.__res_0x7f120bfa);
        Intrinsics.checkNotNullParameter(context, "context");
        setContentView(R.layout.__res_0x7f0d393c);
        setCanceledOnTouchOutside(false);
        initView();
    }
}
