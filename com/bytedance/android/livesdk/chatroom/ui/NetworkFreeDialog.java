package com.bytedance.android.livesdk.chatroom.ui;

import X.AnonymousClass0566;
import X.C1261570ipE;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.log.MobLogger;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;

/* loaded from: classes23.dex */
public class NetworkFreeDialog extends Dialog {
    public String freeButtonText;
    public AnonymousClass0566 mOnclick;
    public String topText;

    public void com_bytedance_android_livesdk_chatroom_ui_NetworkFreeDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_livesdk_chatroom_ui_NetworkFreeDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_NetworkFreeDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_livesdk_chatroom_ui_NetworkFreeDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_chatroom_ui_NetworkFreeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_chatroom_ui_NetworkFreeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_chatroom_ui_NetworkFreeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_NetworkFreeDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_NetworkFreeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(NetworkFreeDialog networkFreeDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(networkFreeDialog, false);
        }
        networkFreeDialog.com_bytedance_android_livesdk_chatroom_ui_NetworkFreeDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_NetworkFreeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(NetworkFreeDialog networkFreeDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(networkFreeDialog, true);
        }
        networkFreeDialog.com_bytedance_android_livesdk_chatroom_ui_NetworkFreeDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_NetworkFreeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(NetworkFreeDialog networkFreeDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(networkFreeDialog, false);
        }
        networkFreeDialog.com_bytedance_android_livesdk_chatroom_ui_NetworkFreeDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d3fb7);
        if (!TextUtils.isEmpty(this.topText)) {
            ((TextView) findViewById(R.id._2as_res_0x7f0ab829)).setText(this.topText);
        }
        TextView textView = (TextView) findViewById(R.id.r39);
        if (!TextUtils.isEmpty(this.freeButtonText)) {
            textView.setText(this.freeButtonText);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.r39), new ACListenerS40S0100000_2(this, 606));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.sjt), new ACListenerS40S0100000_2(this, 607));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.b5b), new ACListenerS40S0100000_2(this, 608));
    }

    public NetworkFreeDialog(Context context, int i) {
        super(context, i);
    }

    public NetworkFreeDialog(Context context, AnonymousClass0566 anonymousClass0566) {
        super(context);
        setCanceledOnTouchOutside(false);
        MobLogger.with(context).send("network_change_popup", "show");
    }

    public NetworkFreeDialog(Context context, boolean z, DialogInterface.OnCancelListener onCancelListener) {
        super(context, z, onCancelListener);
    }

    public NetworkFreeDialog(Context context, String str, String str2, AnonymousClass0566 anonymousClass0566) {
        this(context, anonymousClass0566);
        this.topText = str;
        this.freeButtonText = str2;
    }
}
