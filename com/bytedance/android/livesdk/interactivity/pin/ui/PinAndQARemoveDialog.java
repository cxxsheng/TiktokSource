package com.bytedance.android.livesdk.interactivity.pin.ui;

import X.InterfaceC1245504nK;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class PinAndQARemoveDialog extends AppCompatDialog {
    public final InterfaceC1245504nK callback;
    public final Lazy cancelView$delegate;
    public final Lazy tvRemoveAll$delegate;
    public final Lazy tvRemoveItem$delegate;

    private final TextView getCancelView() {
        return (TextView) this.cancelView$delegate.getValue();
    }

    private final TextView getTvRemoveAll() {
        return (TextView) this.tvRemoveAll$delegate.getValue();
    }

    private final TextView getTvRemoveItem() {
        return (TextView) this.tvRemoveItem$delegate.getValue();
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
        }
        setContentView(R.layout.__res_0x7f0d401e);
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setLayout(-1, -2);
        }
        TextView tvRemoveItem = getTvRemoveItem();
        if (tvRemoveItem != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(tvRemoveItem, new ACListenerS40S0100000_2(this, 761));
        }
        TextView tvRemoveAll = getTvRemoveAll();
        if (tvRemoveAll != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(tvRemoveAll, new ACListenerS40S0100000_2(this, 762));
        }
        TextView cancelView = getCancelView();
        if (cancelView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(cancelView, new ACListenerS40S0100000_2(this, 763));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PinAndQARemoveDialog(Context context, InterfaceC1245504nK callback) {
        super(context, R.style.__res_0x7f120bb7);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callback = callback;
        this.tvRemoveItem$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 116));
        this.tvRemoveAll$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 115));
        this.cancelView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 114));
    }
}
