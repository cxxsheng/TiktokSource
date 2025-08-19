package com.bytedance.android.livesdk.chatroom.replay.delegate;

import X.C06IF;
import X.C06IK;
import X.C15839061y;
import Y.AObjectS143S0100000_3;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayPortrait0thDelegate extends ViewLayerDelegate<C06IF> {

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f6290m = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 118));

    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate, com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate, com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void onDestroy() {
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void LJI(Element<?> element) {
        Intrinsics.checkNotNullParameter(element, "element");
        ElementType elementType = element.e;
        ((C06IF) LJFF()).LJ.getClass();
        if (Intrinsics.areEqual(elementType, C06IK.LJIILLIIL)) {
            ((C15839061y) this.f6290m.getValue()).a.observe(this, new AObjectS143S0100000_3(this, 36));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void LJII(Element<?> element) {
        Intrinsics.checkNotNullParameter(element, "element");
        ElementType elementType = element.e;
        ((C06IF) LJFF()).LJ.getClass();
        if (Intrinsics.areEqual(elementType, C06IK.LJIILLIIL)) {
            ((C15839061y) this.f6290m.getValue()).a.removeObservers(this);
        }
    }
}
