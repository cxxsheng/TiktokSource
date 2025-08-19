package X;

import Y.AObjectS143S0100000_3;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.element.delegate.ElementDelegate;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06EK, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06EK extends ElementDelegate<C1567305y8> {
    @Override // com.bytedance.android.live.core.tetris.layer.core.element.delegate.ElementDelegate
    public final void LIZLLL() {
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.element.delegate.ElementDelegate
    public final void LIZJ() {
        MutableLiveData<C060J> mutableLiveData = ((C15837061w) getViewModel(C15837061w.class)).b;
        LifecycleOwner lifecycleOwner = this.d;
        if (lifecycleOwner == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lifecycleOwner");
            lifecycleOwner = null;
        }
        mutableLiveData.observe(lifecycleOwner, new AObjectS143S0100000_3(this, 142));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C06EK(ElementType elementType) {
        super(elementType);
        Intrinsics.checkNotNullParameter(elementType, "elementType");
    }
}
