package com.bytedance.android.livesdk.floatview;

import X.C07F3;
import X.C1261570ipE;
import X.C818860VxZ;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class VideoFloatWindowGuideDialog extends Dialog {
    public TextView actionViewCancel;
    public TextView actionViewOk;
    public View rootView;

    public void com_bytedance_android_livesdk_floatview_VideoFloatWindowGuideDialog__hide$___twin___() {
        super.hide();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_floatview_VideoFloatWindowGuideDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_floatview_VideoFloatWindowGuideDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_floatview_VideoFloatWindowGuideDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public void com_bytedance_android_livesdk_floatview_VideoFloatWindowGuideDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_floatview_VideoFloatWindowGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        C07F3.LIZLLL().LIZ();
    }

    public void com_bytedance_android_livesdk_floatview_VideoFloatWindowGuideDialog__onStop$___twin___() {
        super.onStop();
        C07F3.LIZLLL().LJFF();
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_floatview_VideoFloatWindowGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_floatview_VideoFloatWindowGuideDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(VideoFloatWindowGuideDialog videoFloatWindowGuideDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(videoFloatWindowGuideDialog, false);
        }
        videoFloatWindowGuideDialog.com_bytedance_android_livesdk_floatview_VideoFloatWindowGuideDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_floatview_VideoFloatWindowGuideDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(VideoFloatWindowGuideDialog videoFloatWindowGuideDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(videoFloatWindowGuideDialog, true);
        }
        videoFloatWindowGuideDialog.com_bytedance_android_livesdk_floatview_VideoFloatWindowGuideDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_floatview_VideoFloatWindowGuideDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(VideoFloatWindowGuideDialog videoFloatWindowGuideDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(videoFloatWindowGuideDialog, false);
        }
        videoFloatWindowGuideDialog.com_bytedance_android_livesdk_floatview_VideoFloatWindowGuideDialog__onStop$___twin___();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoFloatWindowGuideDialog(Context context) {
        super(context, R.style.__res_0x7f120bfa);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3abe, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.rootView = viewInflate;
        this.actionViewOk = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0_t_res_0x7f0ab141);
        this.actionViewCancel = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id._0_s_res_0x7f0ab140);
        setContentView(this.rootView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.actionViewCancel, new ACListenerS40S0100000_2(this, 694));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.actionViewOk, new ACListenerS16S0200000_2(this, context, 134));
        setCancelable(false);
        setCanceledOnTouchOutside(false);
    }
}
