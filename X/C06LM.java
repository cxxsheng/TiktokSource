package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06LM, reason: invalid class name */
/* loaded from: classes34.dex */
public abstract class C06LM<T> extends Element<T> {
    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element
    public final View LIZLLL(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    public abstract void LJIIJJI();

    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element
    public final void onViewCreated(View view) {
        LJIIJJI();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C06LM(LayerContext layerContext) {
        super(layerContext);
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
    }
}
