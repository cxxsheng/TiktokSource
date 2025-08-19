package com.bytedance.android.livesdk.chatroom.replay.floatwindow;

import X.C07F3;
import X.C1261570ipE;
import X.C1360105Dw;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ReplayFloatWindowOpenDialog extends Dialog {
    public TextView actionView;
    public TextView content;
    public View rootView;
    public TextView title;
    public HSImageView topImage;
    public LinearLayout topImageDialog;

    public void com_bytedance_android_livesdk_chatroom_replay_floatwindow_ReplayFloatWindowOpenDialog__hide$___twin___() {
        super.hide();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_chatroom_replay_floatwindow_ReplayFloatWindowOpenDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_chatroom_replay_floatwindow_ReplayFloatWindowOpenDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_chatroom_replay_floatwindow_ReplayFloatWindowOpenDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public void com_bytedance_android_livesdk_chatroom_replay_floatwindow_ReplayFloatWindowOpenDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_floatwindow_ReplayFloatWindowOpenDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        C07F3.LIZLLL().LIZ();
    }

    public void com_bytedance_android_livesdk_chatroom_replay_floatwindow_ReplayFloatWindowOpenDialog__onStop$___twin___() {
        super.onStop();
        C07F3.LIZLLL().LJFF();
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_floatwindow_ReplayFloatWindowOpenDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_chatroom_replay_floatwindow_ReplayFloatWindowOpenDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(ReplayFloatWindowOpenDialog replayFloatWindowOpenDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(replayFloatWindowOpenDialog, false);
        }
        replayFloatWindowOpenDialog.com_bytedance_android_livesdk_chatroom_replay_floatwindow_ReplayFloatWindowOpenDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_replay_floatwindow_ReplayFloatWindowOpenDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(ReplayFloatWindowOpenDialog replayFloatWindowOpenDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(replayFloatWindowOpenDialog, true);
        }
        replayFloatWindowOpenDialog.com_bytedance_android_livesdk_chatroom_replay_floatwindow_ReplayFloatWindowOpenDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_replay_floatwindow_ReplayFloatWindowOpenDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(ReplayFloatWindowOpenDialog replayFloatWindowOpenDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(replayFloatWindowOpenDialog, false);
        }
        replayFloatWindowOpenDialog.com_bytedance_android_livesdk_chatroom_replay_floatwindow_ReplayFloatWindowOpenDialog__onStop$___twin___();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReplayFloatWindowOpenDialog(Context context) {
        super(context, R.style.__res_0x7f120bfa);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d4109, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.rootView = viewInflate;
        this.topImageDialog = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.f42);
        this.topImage = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.fvj);
        this.title = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.eny);
        this.content = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.d_f);
        this.actionView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.se0);
        setContentView(this.rootView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.actionView, new ACListenerS40S0100000_2(this, 572));
        setCancelable(true);
        C1360105Dw.LIZ().LIZLLL(this.topImage, "/replay/ttlive_dialog_top_image.webp");
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void showDialog(com.bytedance.ies.sdk.widgets.DataCenter r6) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.replay.floatwindow.ReplayFloatWindowOpenDialog.showDialog(com.bytedance.ies.sdk.widgets.DataCenter):void");
    }
}
