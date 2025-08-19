package com.bytedance.android.live.broadcast.widget;

import X.C1424300n3h;
import X.C1448370ngW;
import X.C1486130ofQ;
import X.C1606010rmm;
import Y.AConsumerS117S0100000_30;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.livehostapi.business.IHostLiveOpenPlatform;
import com.bytedance.android.livesdk.config.setting.NewStartLiveFragmentConfig;
import com.bytedance.android.livesdk.rxbus.RxBus;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PreviewInteractToolServiceWidget extends AbsPreviewWidget {
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 295));

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "PreviewInteractToolServiceWidget";
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        C1486130ofQ c1486130ofQ;
        IHostLiveOpenPlatform iHostLiveOpenPlatformLJIJJ;
        Lazy lazy = NewStartLiveFragmentConfig.LIZ;
        if (!NewStartLiveFragmentConfig.LIZ(null) && (c1486130ofQ = C1606010rmm.LIZIZ) != null && (iHostLiveOpenPlatformLJIJJ = c1486130ofQ.LJIJJ()) != null) {
            iHostLiveOpenPlatformLJIJJ.unregisterLiveMethod("createLiveCard");
        }
        super.onDestroy();
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        IHostLiveOpenPlatform iHostLiveOpenPlatformLJIJJ;
        super.onCreate();
        C1486130ofQ c1486130ofQ = C1606010rmm.LIZIZ;
        if (c1486130ofQ != null && (iHostLiveOpenPlatformLJIJJ = c1486130ofQ.LJIJJ()) != null) {
            iHostLiveOpenPlatformLJIJJ.registerLiveMethod("createLiveCard", (C1448370ngW) this.p.getValue());
        }
        Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(C1424300n3h.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 401), 192));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
    }
}
