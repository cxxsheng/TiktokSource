package com.bytedance.android.livesdk.interactivity.comment.frequentchat.view;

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
public abstract class FrequentChatConfirmDialog extends Dialog {
    public final Function0<Unit> cancelOperation;
    public final Function0<Unit> confirmOperation;

    public void com_bytedance_android_livesdk_interactivity_comment_frequentchat_view_FrequentChatConfirmDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_livesdk_interactivity_comment_frequentchat_view_FrequentChatConfirmDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_comment_frequentchat_view_FrequentChatConfirmDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_livesdk_interactivity_comment_frequentchat_view_FrequentChatConfirmDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_interactivity_comment_frequentchat_view_FrequentChatConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_interactivity_comment_frequentchat_view_FrequentChatConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_interactivity_comment_frequentchat_view_FrequentChatConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public abstract void setViewText(View view);

    public final Function0<Unit> getCancelOperation() {
        return this.cancelOperation;
    }

    public final Function0<Unit> getConfirmOperation() {
        return this.confirmOperation;
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_comment_frequentchat_view_FrequentChatConfirmDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_interactivity_comment_frequentchat_view_FrequentChatConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(FrequentChatConfirmDialog frequentChatConfirmDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(frequentChatConfirmDialog, false);
        }
        frequentChatConfirmDialog.com_bytedance_android_livesdk_interactivity_comment_frequentchat_view_FrequentChatConfirmDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_interactivity_comment_frequentchat_view_FrequentChatConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(FrequentChatConfirmDialog frequentChatConfirmDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(frequentChatConfirmDialog, true);
        }
        frequentChatConfirmDialog.com_bytedance_android_livesdk_interactivity_comment_frequentchat_view_FrequentChatConfirmDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_interactivity_comment_frequentchat_view_FrequentChatConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(FrequentChatConfirmDialog frequentChatConfirmDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(frequentChatConfirmDialog, false);
        }
        frequentChatConfirmDialog.com_bytedance_android_livesdk_interactivity_comment_frequentchat_view_FrequentChatConfirmDialog__onStop$___twin___();
    }

    private final void setAction(View view) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d5y), new ACListenerS40S0100000_2(this, 730));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b5b), new ACListenerS40S0100000_2(this, 731));
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3bf5, (ViewGroup) null);
        setContentView(viewInflate);
        setCancelable(true);
        setCanceledOnTouchOutside(true);
        Intrinsics.checkNotNull(viewInflate);
        setViewText(viewInflate);
        setAction(viewInflate);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FrequentChatConfirmDialog(Context context, Function0<Unit> cancelOperation, Function0<Unit> confirmOperation) {
        super(context, R.style.__res_0x7f120bfa);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cancelOperation, "cancelOperation");
        Intrinsics.checkNotNullParameter(confirmOperation, "confirmOperation");
        this.cancelOperation = cancelOperation;
        this.confirmOperation = confirmOperation;
    }
}
