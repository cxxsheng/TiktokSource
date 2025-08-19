package com.bytedance.android.live.browser.jsbridge.dialog;

import X.C1261570ipE;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.widget.Button;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class HighlightPermissionDialog extends Dialog {
    public Button cancelButton;
    public Function0<Unit> cancelButtonClick;
    public Button settingButton;
    public Function0<Unit> settingButtonClick;

    public void com_bytedance_android_live_browser_jsbridge_dialog_HighlightPermissionDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_live_browser_jsbridge_dialog_HighlightPermissionDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_live_browser_jsbridge_dialog_HighlightPermissionDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_live_browser_jsbridge_dialog_HighlightPermissionDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_live_browser_jsbridge_dialog_HighlightPermissionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_live_browser_jsbridge_dialog_HighlightPermissionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_live_browser_jsbridge_dialog_HighlightPermissionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final Function0<Unit> getCancelButtonClick() {
        return this.cancelButtonClick;
    }

    public final Function0<Unit> getSettingButtonClick() {
        return this.settingButtonClick;
    }

    private final void initListener() {
        Button button = this.cancelButton;
        if (button != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS40S0100000_2(this, 303));
        }
        Button button2 = this.settingButton;
        if (button2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button2, new ACListenerS40S0100000_2(this, 304));
        }
    }

    private final void initView() {
        this.cancelButton = (Button) findViewById(R.id.lm__res_0x7f0a4ee3);
        this.settingButton = (Button) findViewById(R.id.r56);
    }

    public final void setCancelButtonClick(Function0<Unit> function0) {
        this.cancelButtonClick = function0;
    }

    public final void setSettingButtonClick(Function0<Unit> function0) {
        this.settingButtonClick = function0;
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_browser_jsbridge_dialog_HighlightPermissionDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_live_browser_jsbridge_dialog_HighlightPermissionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(HighlightPermissionDialog highlightPermissionDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(highlightPermissionDialog, false);
        }
        highlightPermissionDialog.com_bytedance_android_live_browser_jsbridge_dialog_HighlightPermissionDialog__hide$___twin___();
    }

    public static void com_bytedance_android_live_browser_jsbridge_dialog_HighlightPermissionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(HighlightPermissionDialog highlightPermissionDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(highlightPermissionDialog, true);
        }
        highlightPermissionDialog.com_bytedance_android_live_browser_jsbridge_dialog_HighlightPermissionDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_live_browser_jsbridge_dialog_HighlightPermissionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(HighlightPermissionDialog highlightPermissionDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(highlightPermissionDialog, false);
        }
        highlightPermissionDialog.com_bytedance_android_live_browser_jsbridge_dialog_HighlightPermissionDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d3991);
        setCanceledOnTouchOutside(false);
        initView();
        initListener();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HighlightPermissionDialog(Context context, Function0<Unit> function0, Function0<Unit> function02) {
        super(context, R.style.__res_0x7f120be3);
        Intrinsics.checkNotNullParameter(context, "context");
        this.settingButtonClick = function0;
        this.cancelButtonClick = function02;
    }
}
