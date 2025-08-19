package com.bytedance.android.live.liveinteract.voicechat.dialog;

import X.C05F3;
import X.InterfaceC313970CCi;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.voicechat.VoiceChatMuteManager;
import com.bytedance.android.livesdk.common.BaseLiveDialog;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class VoiceChatAnchorManageDialog extends BaseLiveDialog {
    public TextView mCancel;
    public TextView mCancelSilence;
    public TextView mSilence;
    public final VoiceChatMuteManager muteManager;
    public final InterfaceC313970CCi muteObserver;

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.muteManager.LIZ(this.muteObserver);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.muteManager.LJII(this.muteObserver);
    }

    public final void silence() {
        this.muteManager.LJ("self_panel", null);
    }

    public final void unsilence() {
        this.muteManager.LIZJ("self_panel", false, null, true);
    }

    private final void initViews() {
        this.mSilence = (TextView) findViewById(R.id.ybx);
        this.mCancelSilence = (TextView) findViewById(R.id.c2p);
        this.mCancel = (TextView) findViewById(R.id.b5b);
        TextView textView = this.mSilence;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 418)));
        }
        TextView textView2 = this.mCancelSilence;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 419)));
        }
        TextView textView3 = this.mCancel;
        if (textView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 420)));
        }
        if (!this.muteManager.isMute()) {
            TextView textView4 = this.mSilence;
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            TextView textView5 = this.mCancelSilence;
            if (textView5 != null) {
                textView5.setVisibility(8);
                return;
            }
            return;
        }
        TextView textView6 = this.mSilence;
        if (textView6 != null) {
            textView6.setVisibility(8);
        }
        TextView textView7 = this.mCancelSilence;
        if (textView7 == null) {
            return;
        }
        textView7.setVisibility(0);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d399a, (ViewGroup) null));
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
            window.setLayout(-1, -2);
        }
        initViews();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoiceChatAnchorManageDialog(Context context, VoiceChatMuteManager muteManager) {
        super(context, true);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(muteManager, "muteManager");
        this.muteManager = muteManager;
        this.muteObserver = new InterfaceC313970CCi() { // from class: X.0CBx
            @Override // X.InterfaceC313970CCi
            public final void onMuteSuccess(String targetUserId) {
                Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
                ToastUtil.centerToast(R.string.__res_0x7f11a41f);
                this.a.dismiss();
            }

            @Override // X.InterfaceC313970CCi
            public final void onUnMuteSuccess(String targetUserId) {
                Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
                ToastUtil.centerToast(R.string.__res_0x7f11a422);
                this.a.dismiss();
            }

            @Override // X.InterfaceC313970CCi
            public final void onMuteFailed(String targetUserId, Throwable th) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
                ExceptionUtils.handleException(this.a.getContext(), th, R.string.__res_0x7f11a233);
            }

            @Override // X.InterfaceC313970CCi
            public final void onUnMuteFailed(String targetUserId, Throwable th) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
                if ((th instanceof ApiServerException) && ((ApiException) th).getErrorCode() == 4004468) {
                    return;
                }
                ExceptionUtils.handleException(this.a.getContext(), th, R.string.__res_0x7f11a235);
            }
        };
    }
}
