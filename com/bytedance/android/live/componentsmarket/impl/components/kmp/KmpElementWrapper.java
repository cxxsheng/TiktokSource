package com.bytedance.android.live.componentsmarket.impl.components.kmp;

import X.C0FAK;
import X.C1528505rs;
import X.C1559205wp;
import X.C1567205y7;
import X.InterfaceC1631406Kf;
import android.content.Context;
import android.view.View;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.kmp.live.room.media.MediaTopAreaElement;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS329S0300000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class KmpElementWrapper<T> extends LiveRecyclableWidget implements InterfaceC1631406Kf {
    public final Function2<View, C1567205y7, T> a;
    public final C0FAK<T> b;
    public ComposeView c;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    @Override // X.InterfaceC1631406Kf
    public final List<Class<? extends C1528505rs>> Cc() {
        return CollectionsKt__CollectionsJVMKt.listOf(C1559205wp.class);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final View getLayoutView() {
        ComposeView composeView = this.c;
        if (composeView != null) {
            return composeView;
        }
        Context context = this.context;
        if (context != null) {
            this.c = new ComposeView(context);
        }
        return this.c;
    }

    @Override // X.InterfaceC1631406Kf
    public void onEvent(C1528505rs event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C1559205wp) {
            int i = ((C1559205wp) event).LIZ;
            ComposeView composeView = this.c;
            if (composeView != null) {
                composeView.setTranslationY(i);
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        C1567205y7 c1567205y7;
        ComposeView composeView = this.c;
        LayerContext componentContext = getComponentContext();
        if (componentContext instanceof C1567205y7) {
            c1567205y7 = (C1567205y7) componentContext;
        } else {
            c1567205y7 = null;
        }
        if (composeView != null && c1567205y7 != null) {
            composeView.setContent(new ComposableLambdaImpl(399724389, new ALambdaS329S0300000_8((KmpElementWrapper) this, composeView, (ComposeView) c1567205y7, (C1567205y7) 3), true));
        }
    }

    public KmpElementWrapper(Function2 paramsInitializer, MediaTopAreaElement kmpElement) {
        Intrinsics.checkNotNullParameter(paramsInitializer, "paramsInitializer");
        Intrinsics.checkNotNullParameter(kmpElement, "kmpElement");
        this.a = paramsInitializer;
        this.b = kmpElement;
    }
}
