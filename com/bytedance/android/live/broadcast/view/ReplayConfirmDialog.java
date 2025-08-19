package com.bytedance.android.live.broadcast.view;

import X.C05GC;
import X.C1261570ipE;
import X.C1621630sBy;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ReplayConfirmDialog extends Dialog {
    public C05GC callback;
    public View view;

    public void com_bytedance_android_live_broadcast_view_ReplayConfirmDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_live_broadcast_view_ReplayConfirmDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_live_broadcast_view_ReplayConfirmDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_live_broadcast_view_ReplayConfirmDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_live_broadcast_view_ReplayConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_live_broadcast_view_ReplayConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_live_broadcast_view_ReplayConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final View getView() {
        return this.view;
    }

    public final void setCallback(C05GC callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callback = callback;
    }

    public final void setView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.view = view;
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcast_view_ReplayConfirmDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_live_broadcast_view_ReplayConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(ReplayConfirmDialog replayConfirmDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(replayConfirmDialog, false);
        }
        replayConfirmDialog.com_bytedance_android_live_broadcast_view_ReplayConfirmDialog__hide$___twin___();
    }

    public static void com_bytedance_android_live_broadcast_view_ReplayConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(ReplayConfirmDialog replayConfirmDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(replayConfirmDialog, true);
        }
        replayConfirmDialog.com_bytedance_android_live_broadcast_view_ReplayConfirmDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_live_broadcast_view_ReplayConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(ReplayConfirmDialog replayConfirmDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(replayConfirmDialog, false);
        }
        replayConfirmDialog.com_bytedance_android_live_broadcast_view_ReplayConfirmDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.view, R.id.o4r);
        textView.setVisibility(0);
        textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11941d));
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.view, R.id.o4n)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11941e));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReplayConfirmDialog(Context ctx) {
        WindowManager.LayoutParams attributes;
        super(ctx, R.style.__res_0x7f120bfa);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d395a, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.view = viewInflate;
        setContentView(viewInflate);
        Window window = getWindow();
        if (window != null && (attributes = window.getAttributes()) != null) {
            attributes.gravity = 17;
        }
        setCancelable(false);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.view, R.id.o3_);
        textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11941c));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 243));
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.view, R.id.o3__res_0x7f0a648a);
        textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11b109));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(this, 244));
    }
}
