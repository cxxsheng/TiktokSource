package com.bytedance.android.livesdk.interactivity.pin.ui;

import X.C1261570ipE;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class RemovePinConfirmDialog extends Dialog {
    public final Function0<Unit> action;

    public void com_bytedance_android_livesdk_interactivity_pin_ui_RemovePinConfirmDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_livesdk_interactivity_pin_ui_RemovePinConfirmDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_pin_ui_RemovePinConfirmDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_livesdk_interactivity_pin_ui_RemovePinConfirmDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_interactivity_pin_ui_RemovePinConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_interactivity_pin_ui_RemovePinConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_interactivity_pin_ui_RemovePinConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final Function0<Unit> getAction() {
        return this.action;
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_pin_ui_RemovePinConfirmDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_interactivity_pin_ui_RemovePinConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(RemovePinConfirmDialog removePinConfirmDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(removePinConfirmDialog, false);
        }
        removePinConfirmDialog.com_bytedance_android_livesdk_interactivity_pin_ui_RemovePinConfirmDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_interactivity_pin_ui_RemovePinConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(RemovePinConfirmDialog removePinConfirmDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(removePinConfirmDialog, true);
        }
        removePinConfirmDialog.com_bytedance_android_livesdk_interactivity_pin_ui_RemovePinConfirmDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_interactivity_pin_ui_RemovePinConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(RemovePinConfirmDialog removePinConfirmDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(removePinConfirmDialog, false);
        }
        removePinConfirmDialog.com_bytedance_android_livesdk_interactivity_pin_ui_RemovePinConfirmDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d40ba, (ViewGroup) null);
        setContentView(viewInflate);
        setCancelable(true);
        setCanceledOnTouchOutside(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.b5b), new ACListenerS40S0100000_2(this, 765));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.d5y), new ACListenerS40S0100000_2(this, 766));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemovePinConfirmDialog(Context context, Function0<Unit> action) {
        super(context, R.style.__res_0x7f120bfa);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(action, "action");
        this.action = action;
    }
}
