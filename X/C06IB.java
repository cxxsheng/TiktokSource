package X;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06IB, reason: invalid class name */
/* loaded from: classes34.dex */
public abstract class C06IB<T extends LayerContext> extends LayerDescriptor<T> implements InterfaceC1631006Kb {
    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
    public final C1627306Iq LJIJJ(T layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return null;
    }

    @Override // X.InterfaceC1631006Kb
    public final /* synthetic */ Object[] getArgs() {
        return null;
    }

    @Override // X.InterfaceC1631006Kb
    public final boolean isHighPriorityAsyncLoad() {
        return false;
    }

    @Override // X.InterfaceC1631006Kb
    public final boolean isServiceWidget() {
        return true;
    }

    @Override // X.InterfaceC1631006Kb
    public boolean loadAsync() {
        return false;
    }

    @Override // X.InterfaceC1631006Kb
    public final /* synthetic */ boolean needBuildContainer() {
        return true;
    }

    @Override // X.InterfaceC1631006Kb
    public final ViewGroup widgetContainer(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // X.InterfaceC1631006Kb
    public final /* synthetic */ InterfaceC1629306Jk widgetFactory() {
        return null;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public LayerIndex LJIIZILJ(T layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return LayerIndex.INDEX_SERVICE;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
    public ElementConstraint LJIJI(T layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return ElementConstraint.LJIILIIL;
    }
}
