package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.widgetdescriptor.delegate.element.GameCastScreenElementDelegate;
import com.bytedance.android.livesdk.widgetdescriptor.delegate.element.ShadowPlayerElementDelegate;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06EN, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06EN extends ViewLayerDelegate<C1567305y8> {
    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void LJI(Element<?> element) {
        Intrinsics.checkNotNullParameter(element, "element");
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void LJII(Element<?> element) {
        Intrinsics.checkNotNullParameter(element, "element");
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate, com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate
    public final void LJIIL() {
        LJIIIIZZ(new ShadowPlayerElementDelegate(((MiddlewareBaseLayerContext) LJFF()).getElementList().getShadowPlayer()));
        if (C15825061k.LIZ.getValue().booleanValue()) {
            LJIIIIZZ(new GameCastScreenElementDelegate(((MiddlewareBaseLayerContext) LJFF()).getElementList().getCastScreen()));
        }
    }
}
