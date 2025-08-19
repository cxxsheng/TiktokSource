package com.bytedance.android.livesdk.chatroom.ui;

import X.C1261570ipE;
import X.C818860VxZ;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.Window;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;

/* loaded from: classes23.dex */
public class HintKickedOutDialog extends Dialog {
    public void com_bytedance_android_livesdk_chatroom_ui_HintKickedOutDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_livesdk_chatroom_ui_HintKickedOutDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_HintKickedOutDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_livesdk_chatroom_ui_HintKickedOutDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_chatroom_ui_HintKickedOutDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_chatroom_ui_HintKickedOutDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_chatroom_ui_HintKickedOutDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public HintKickedOutDialog(Context context) {
        super(context, R.style.__res_0x7f120bef);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_HintKickedOutDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_HintKickedOutDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(HintKickedOutDialog hintKickedOutDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(hintKickedOutDialog, false);
        }
        hintKickedOutDialog.com_bytedance_android_livesdk_chatroom_ui_HintKickedOutDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_HintKickedOutDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(HintKickedOutDialog hintKickedOutDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(hintKickedOutDialog, true);
        }
        hintKickedOutDialog.com_bytedance_android_livesdk_chatroom_ui_HintKickedOutDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_HintKickedOutDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(HintKickedOutDialog hintKickedOutDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(hintKickedOutDialog, false);
        }
        hintKickedOutDialog.com_bytedance_android_livesdk_chatroom_ui_HintKickedOutDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3992, (ViewGroup) null));
        Window window = getWindow();
        if (window != null) {
            window.setGravity(17);
        }
    }
}
