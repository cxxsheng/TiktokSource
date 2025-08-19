package com.bytedance.android.live.broadcast.dialog;

import X.C1261570ipE;
import X.C818860VxZ;
import X.InterfaceC1830106zQ;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.widget.CountDownView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;

/* loaded from: classes52.dex */
public class LiveBroadcastWindowDialog extends Dialog {
    public CountDownView countDownView;

    public void com_bytedance_android_live_broadcast_dialog_LiveBroadcastWindowDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_live_broadcast_dialog_LiveBroadcastWindowDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_live_broadcast_dialog_LiveBroadcastWindowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_live_broadcast_dialog_LiveBroadcastWindowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_live_broadcast_dialog_LiveBroadcastWindowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // android.app.Dialog
    public boolean isShowing() {
        return super.isShowing();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showActionMain() {
        dismiss();
        Intent intent = new Intent();
        intent.setAction("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.HOME");
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(getContext(), intent);
    }

    public void com_bytedance_android_live_broadcast_dialog_LiveBroadcastWindowDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_LiveBroadcastWindowDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        this.countDownView.LIZIZ();
        this.countDownView.setCountDownListener(new InterfaceC1830106zQ() { // from class: X.0BqX
            @Override // X.InterfaceC1830106zQ
            public final void LIZJ() {
                this.LIZ.showActionMain();
            }
        });
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_LiveBroadcastWindowDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_live_broadcast_dialog_LiveBroadcastWindowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(LiveBroadcastWindowDialog liveBroadcastWindowDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveBroadcastWindowDialog, false);
        }
        liveBroadcastWindowDialog.com_bytedance_android_live_broadcast_dialog_LiveBroadcastWindowDialog__hide$___twin___();
    }

    public static void com_bytedance_android_live_broadcast_dialog_LiveBroadcastWindowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(LiveBroadcastWindowDialog liveBroadcastWindowDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveBroadcastWindowDialog, true);
        }
        liveBroadcastWindowDialog.com_bytedance_android_live_broadcast_dialog_LiveBroadcastWindowDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_live_broadcast_dialog_LiveBroadcastWindowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(LiveBroadcastWindowDialog liveBroadcastWindowDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveBroadcastWindowDialog, false);
        }
        liveBroadcastWindowDialog.com_bytedance_android_live_broadcast_dialog_LiveBroadcastWindowDialog__onStop$___twin___();
    }

    public LiveBroadcastWindowDialog(Context context) {
        super(context, R.style.__res_0x7f120ba6);
        setContentView(R.layout.__res_0x7f0d3ee8);
        this.countDownView = (CountDownView) findViewById(R.id.e9w);
    }
}
