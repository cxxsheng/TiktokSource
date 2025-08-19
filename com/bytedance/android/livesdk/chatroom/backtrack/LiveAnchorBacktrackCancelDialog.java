package com.bytedance.android.livesdk.chatroom.backtrack;

import X.C07F3;
import X.C1261570ipE;
import X.C818860VxZ;
import X.InterfaceC1265304qW;
import Y.ACListenerS16S0200000_2;
import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.live.IAnchorBacktrackService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class LiveAnchorBacktrackCancelDialog extends Dialog {
    public void com_bytedance_android_livesdk_chatroom_backtrack_LiveAnchorBacktrackCancelDialog__hide$___twin___() {
        super.hide();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_chatroom_backtrack_LiveAnchorBacktrackCancelDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_chatroom_backtrack_LiveAnchorBacktrackCancelDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_chatroom_backtrack_LiveAnchorBacktrackCancelDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public void com_bytedance_android_livesdk_chatroom_backtrack_LiveAnchorBacktrackCancelDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_backtrack_LiveAnchorBacktrackCancelDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        C07F3.LIZLLL().LIZ();
    }

    public void com_bytedance_android_livesdk_chatroom_backtrack_LiveAnchorBacktrackCancelDialog__onStop$___twin___() {
        super.onStop();
        C07F3.LIZLLL().LJFF();
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_backtrack_LiveAnchorBacktrackCancelDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_chatroom_backtrack_LiveAnchorBacktrackCancelDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(LiveAnchorBacktrackCancelDialog liveAnchorBacktrackCancelDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveAnchorBacktrackCancelDialog, false);
        }
        liveAnchorBacktrackCancelDialog.com_bytedance_android_livesdk_chatroom_backtrack_LiveAnchorBacktrackCancelDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_backtrack_LiveAnchorBacktrackCancelDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(LiveAnchorBacktrackCancelDialog liveAnchorBacktrackCancelDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveAnchorBacktrackCancelDialog, true);
        }
        liveAnchorBacktrackCancelDialog.com_bytedance_android_livesdk_chatroom_backtrack_LiveAnchorBacktrackCancelDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_backtrack_LiveAnchorBacktrackCancelDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(LiveAnchorBacktrackCancelDialog liveAnchorBacktrackCancelDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveAnchorBacktrackCancelDialog, false);
        }
        liveAnchorBacktrackCancelDialog.com_bytedance_android_livesdk_chatroom_backtrack_LiveAnchorBacktrackCancelDialog__onStop$___twin___();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveAnchorBacktrackCancelDialog(DataCenter dataCenter, Context context, InterfaceC1265304qW callback) {
        TextView textView;
        IAnchorBacktrackService iAnchorBacktrackService;
        IAnchorBacktrackService.State state;
        super(context, R.style.__res_0x7f120bfa);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3914, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        setContentView(viewInflate);
        if (((dataCenter == null || (iAnchorBacktrackService = (IAnchorBacktrackService) dataCenter.get("data_backtrack_service", (String) null)) == null || (state = iAnchorBacktrackService.getState()) == null) ? IAnchorBacktrackService.State.IDLE : state) == IAnchorBacktrackService.State.BACKTRACK_DONE && (textView = (TextView) findViewById(R.id.e61)) != null) {
            textView.setText(R.string.__res_0x7f11a028);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.zjz), new ACListenerS16S0200000_2(this, callback, 101));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.e61), new ACListenerS16S0200000_2(this, callback, 102));
    }
}
