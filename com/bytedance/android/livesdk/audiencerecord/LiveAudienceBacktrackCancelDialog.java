package com.bytedance.android.livesdk.audiencerecord;

import X.C07F3;
import X.C1261570ipE;
import X.C2294091Ek8;
import X.C818860VxZ;
import X.InterfaceC1295804vR;
import X.InterfaceC2294141EkD;
import Y.ACListenerS16S0200000_2;
import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.audiencerecord.api.BacktrackState;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class LiveAudienceBacktrackCancelDialog extends Dialog {
    public void com_bytedance_android_livesdk_audiencerecord_LiveAudienceBacktrackCancelDialog__hide$___twin___() {
        super.hide();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_audiencerecord_LiveAudienceBacktrackCancelDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_audiencerecord_LiveAudienceBacktrackCancelDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_audiencerecord_LiveAudienceBacktrackCancelDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public void com_bytedance_android_livesdk_audiencerecord_LiveAudienceBacktrackCancelDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_audiencerecord_LiveAudienceBacktrackCancelDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        C07F3.LIZLLL().LIZ();
    }

    public void com_bytedance_android_livesdk_audiencerecord_LiveAudienceBacktrackCancelDialog__onStop$___twin___() {
        super.onStop();
        C07F3.LIZLLL().LJFF();
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_audiencerecord_LiveAudienceBacktrackCancelDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_audiencerecord_LiveAudienceBacktrackCancelDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(LiveAudienceBacktrackCancelDialog liveAudienceBacktrackCancelDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveAudienceBacktrackCancelDialog, false);
        }
        liveAudienceBacktrackCancelDialog.com_bytedance_android_livesdk_audiencerecord_LiveAudienceBacktrackCancelDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_audiencerecord_LiveAudienceBacktrackCancelDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(LiveAudienceBacktrackCancelDialog liveAudienceBacktrackCancelDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveAudienceBacktrackCancelDialog, true);
        }
        liveAudienceBacktrackCancelDialog.com_bytedance_android_livesdk_audiencerecord_LiveAudienceBacktrackCancelDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_audiencerecord_LiveAudienceBacktrackCancelDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(LiveAudienceBacktrackCancelDialog liveAudienceBacktrackCancelDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveAudienceBacktrackCancelDialog, false);
        }
        liveAudienceBacktrackCancelDialog.com_bytedance_android_livesdk_audiencerecord_LiveAudienceBacktrackCancelDialog__onStop$___twin___();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveAudienceBacktrackCancelDialog(DataCenter dataCenter, Context context, InterfaceC1295804vR callback) {
        TextView textView;
        InterfaceC2294141EkD interfaceC2294141EkD;
        C2294091Ek8 c2294091Ek8LIZLLL;
        super(context, R.style.__res_0x7f120bfa);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BacktrackState backtrackState = null;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3930, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        setContentView(viewInflate);
        if (dataCenter != null && (interfaceC2294141EkD = (InterfaceC2294141EkD) dataCenter.get("data_audience_backtrace_service")) != null && (c2294091Ek8LIZLLL = interfaceC2294141EkD.LIZLLL()) != null) {
            backtrackState = c2294091Ek8LIZLLL.LIZ;
        }
        if (backtrackState == BacktrackState.DONE && (textView = (TextView) findViewById(R.id.e61)) != null) {
            textView.setText(R.string.__res_0x7f11a028);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.zjz), new ACListenerS16S0200000_2(this, callback, 99));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.e61), new ACListenerS16S0200000_2(this, callback, 100));
    }
}
