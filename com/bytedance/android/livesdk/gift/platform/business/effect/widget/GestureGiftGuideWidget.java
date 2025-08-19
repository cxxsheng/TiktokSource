package com.bytedance.android.livesdk.gift.platform.business.effect.widget;

import X.InterfaceC918970Zue;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.gift.event.GestureGiftGuideEvent;
import com.bytedance.android.livesdk.gift.platform.business.effect.giftview.GestureGiftGuideView;
import com.bytedance.android.livesdk.rxbus.RxBus;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GestureGiftGuideWidget extends LiveRecyclableWidget {
    public GestureGiftGuideView a;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        GestureGiftGuideView gestureGiftGuideView = this.a;
        if (gestureGiftGuideView != null) {
            gestureGiftGuideView.LIZ();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        this.a = new GestureGiftGuideView(context);
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(GestureGiftGuideEvent.class).as(autoDispose())).LIZ(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 382), 207));
    }
}
