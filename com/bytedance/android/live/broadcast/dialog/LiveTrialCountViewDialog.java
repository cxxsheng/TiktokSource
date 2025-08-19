package com.bytedance.android.live.broadcast.dialog;

import X.C1261570ipE;
import X.C818860VxZ;
import X.InterfaceC1830106zQ;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.livesdk.chatroom.widget.CountDownView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;

/* loaded from: classes34.dex */
public class LiveTrialCountViewDialog extends Dialog {
    public final CountDownView countDownView;

    public void com_bytedance_android_live_broadcast_dialog_LiveTrialCountViewDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_live_broadcast_dialog_LiveTrialCountViewDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_live_broadcast_dialog_LiveTrialCountViewDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_live_broadcast_dialog_LiveTrialCountViewDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_live_broadcast_dialog_LiveTrialCountViewDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public void com_bytedance_android_live_broadcast_dialog_LiveTrialCountViewDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_LiveTrialCountViewDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        CountDownView countDownView = this.countDownView;
        if (countDownView != null) {
            countDownView.LIZIZ();
            this.countDownView.setCountDownListener(new InterfaceC1830106zQ() { // from class: X.07CG
                @Override // X.InterfaceC1830106zQ
                public final void LIZJ() {
                    this.LIZ.dismiss();
                }
            });
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_LiveTrialCountViewDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_live_broadcast_dialog_LiveTrialCountViewDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(LiveTrialCountViewDialog liveTrialCountViewDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveTrialCountViewDialog, false);
        }
        liveTrialCountViewDialog.com_bytedance_android_live_broadcast_dialog_LiveTrialCountViewDialog__hide$___twin___();
    }

    public static void com_bytedance_android_live_broadcast_dialog_LiveTrialCountViewDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(LiveTrialCountViewDialog liveTrialCountViewDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveTrialCountViewDialog, true);
        }
        liveTrialCountViewDialog.com_bytedance_android_live_broadcast_dialog_LiveTrialCountViewDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_live_broadcast_dialog_LiveTrialCountViewDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(LiveTrialCountViewDialog liveTrialCountViewDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveTrialCountViewDialog, false);
        }
        liveTrialCountViewDialog.com_bytedance_android_live_broadcast_dialog_LiveTrialCountViewDialog__onStop$___twin___();
    }

    public LiveTrialCountViewDialog(Context context) {
        super(context, R.style.__res_0x7f120ba6);
        setContentView(R.layout.__res_0x7f0d3ee7);
        this.countDownView = (CountDownView) findViewById(R.id.e9w);
    }
}
