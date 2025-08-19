package com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ScreenLiveCancelLinkDialog extends CommonBottomDialog {
    public Runnable mOnCancelFinishListener;
    public Runnable mOnFinishListener;
    public TextView tvCancel;
    public TextView tvConfirm;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d383b;
    }

    public final void setOnCancelFinishListener(Runnable listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mOnCancelFinishListener = listener;
    }

    public final void setOnFinishListener(Runnable listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mOnFinishListener = listener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenLiveCancelLinkDialog(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.tvCancel = (TextView) findViewById(R.id._28f_res_0x7f0abd7b);
        this.tvConfirm = (TextView) findViewById(R.id._28g_res_0x7f0abd7c);
        TextView textView = this.tvCancel;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 159));
        }
        TextView textView2 = this.tvConfirm;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(this, BalanceExecutionNormalLow.ID));
        }
    }
}
