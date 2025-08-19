package X;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06FY, reason: invalid class name */
/* loaded from: classes34.dex */
public abstract class C06FY<T extends LayerContext> extends LayerDescriptor<T> implements C06LK {
    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
    public final C1627306Iq LJIJJ(T layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return null;
    }

    @Override // X.C06LK
    public final /* synthetic */ Object[] getArgs() {
        return null;
    }

    @Override // X.C06LK
    public final boolean isHighPriorityAsyncLoad() {
        return false;
    }

    @Override // X.C06LK
    public final boolean isServiceWidget() {
        return true;
    }

    public boolean loadAsync() {
        return false;
    }

    @Override // X.C06LK
    public final /* synthetic */ boolean needBuildContainer() {
        return true;
    }

    @Override // X.C06LK
    public final ViewGroup widgetContainer(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // X.C06LK
    public final /* synthetic */ InterfaceC15965066u widgetFactory() {
        return null;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public LayerIndex LJIIZILJ(T layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return LayerIndex.INDEX_SERVICE;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
    public final ElementConstraint LJIJI(T layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return ElementConstraint.LJIILIIL;
    }
}
