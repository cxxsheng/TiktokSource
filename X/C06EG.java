package X;

import Y.AObjectS143S0100000_3;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.layer.core.viewproxy.ViewProxy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06EG, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06EG extends ViewLayerDelegate<C1567305y8> {
    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void LJI(Element<?> element) {
        Intrinsics.checkNotNullParameter(element, "element");
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void LJII(Element<?> element) {
        Intrinsics.checkNotNullParameter(element, "element");
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate
    public final void LJIIL() {
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate, com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void onCreate() {
        super.onCreate();
        MutableLiveData<AnonymousClass0639> mutableLiveData = ((C15874063h) getViewModel(C15874063h.class)).a;
        ViewProxy viewProxy = LJIIJJI();
        Intrinsics.checkNotNullParameter(viewProxy, "viewProxy");
        mutableLiveData.observe(this, new AObjectS143S0100000_3(viewProxy, 140));
    }
}
