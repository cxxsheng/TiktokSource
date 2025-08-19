package com.bytedance.android.livesdk.chatroom.ui;

import X.C1261570ipE;
import X.C818860VxZ;
import Y.ACListenerS62S0100000_25;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import java.io.PrintWriter;
import java.io.StringWriter;

/* loaded from: classes19.dex */
public class ThrowableRemindDialog extends Dialog {
    public Throwable mThrowable;

    public void com_bytedance_android_livesdk_chatroom_ui_ThrowableRemindDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_livesdk_chatroom_ui_ThrowableRemindDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_ThrowableRemindDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_livesdk_chatroom_ui_ThrowableRemindDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_chatroom_ui_ThrowableRemindDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_chatroom_ui_ThrowableRemindDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_chatroom_ui_ThrowableRemindDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(View view) {
        dismiss();
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_ThrowableRemindDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_ThrowableRemindDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(ThrowableRemindDialog throwableRemindDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(throwableRemindDialog, false);
        }
        throwableRemindDialog.com_bytedance_android_livesdk_chatroom_ui_ThrowableRemindDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_ThrowableRemindDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(ThrowableRemindDialog throwableRemindDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(throwableRemindDialog, true);
        }
        throwableRemindDialog.com_bytedance_android_livesdk_chatroom_ui_ThrowableRemindDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_ThrowableRemindDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(ThrowableRemindDialog throwableRemindDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(throwableRemindDialog, false);
        }
        throwableRemindDialog.com_bytedance_android_livesdk_chatroom_ui_ThrowableRemindDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d42e6);
        StringWriter stringWriter = new StringWriter();
        this.mThrowable.printStackTrace(new PrintWriter(stringWriter));
        TextView textView = (TextView) findViewById(R.id.xn5);
        TextView textView2 = (TextView) findViewById(R.id.tv_description);
        View viewFindViewById = findViewById(R.id.be9);
        Throwable th = this.mThrowable;
        if (th instanceof CustomApiServerException) {
            textView.setText(((CustomApiServerException) th).getUrl());
            textView2.setText("ApiServerException");
        } else {
            textView.setText(stringWriter.toString());
            textView2.setText(this.mThrowable.getClass().getName());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS62S0100000_25(this, 3));
    }

    public ThrowableRemindDialog(Context context, Throwable th) {
        super(context);
        this.mThrowable = th;
    }
}
