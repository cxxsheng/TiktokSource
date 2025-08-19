package com.bytedance.android.live.broadcast.widget;

import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.livesdk.widget.LiveLoadingDialog;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PreviewVisibilityGroupLiveSchemaHandlerWidget extends AbsPreviewWidget {
    public final String p = "PreviewVisibilityGroupLiveSchemaHandlerWidget";
    public boolean q;
    public boolean r;
    public LiveLoadingDialog s;

    /* renamed from: t, reason: collision with root package name */
    public final TransmitHandler f5700t;
    public final Lazy u;
    public final Function0<Unit> v;

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return this.p;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        TransmitHandler transmitHandler = this.f5700t;
        final Function0<Unit> function0 = this.v;
        QmiHandler.removeCallbacks2(transmitHandler, new Runnable(function0) { // from class: X.0nUN
            public CallbackRunnable _d_p;
            public final /* synthetic */ Function0 a;

            {
                Intrinsics.checkNotNullParameter(function0, "function");
                this.a = function0;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.a.invoke();
            }
        });
    }

    public PreviewVisibilityGroupLiveSchemaHandlerWidget() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PreviewVisibilityGroupLiveSchemaHandlerWidget_<init>_mHandler");
        this.f5700t = transmitHandler;
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 317));
        this.v = new ALambdaS861S0100000_30(this, 318);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        Context context = this.context;
        if (context instanceof Activity) {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            Activity activity = (Activity) context;
            if (activity != null && !activity.isFinishing()) {
                LiveLoadingDialog liveLoadingDialog = new LiveLoadingDialog(activity);
                liveLoadingDialog.setCancelable(false);
                liveLoadingDialog.setCanceledOnTouchOutside(false);
                liveLoadingDialog.setLoadingText("加载中");
                this.s = liveLoadingDialog;
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(liveLoadingDialog);
                Jg().bl1(new ALambdaS914S0100000_30(this, 474));
                this.r = false;
                this.f5700t.postDelayed(new Runnable() { // from class: X.0nUO
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                    }
                }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
            }
        }
    }
}
