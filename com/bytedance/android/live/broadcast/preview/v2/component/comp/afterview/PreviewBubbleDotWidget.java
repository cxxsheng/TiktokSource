package com.bytedance.android.live.broadcast.preview.v2.component.comp.afterview;

import X.C302980BnR;
import Y.AConsumerS109S0100000_22;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.api.BroadcastBubbleDotApi;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.PreviewDataContext;
import com.bytedance.android.live.broadcast.utils.LiveBroadcastBaseClient;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PreviewBubbleDotWidget extends AbsPreviewWidget {
    public final String p = "PreviewBubbleDotWidget";

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return this.p;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        PreviewDataContext.c.getClass();
        Disposable disposableSubscribe = ((BroadcastBubbleDotApi) LiveBroadcastBaseClient.LIZ(BroadcastBubbleDotApi.class)).getBubbleDotList("room_toolbar_anchor,room_toolbar_anchor_more,room_toolbar_decoration,room_toolbar_interaction", "").subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22((StartLiveViewModel) C302980BnR.LIZ(StartLiveViewModel.class), 64), 3), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(28), 3));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
    }
}
