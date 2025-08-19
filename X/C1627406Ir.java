package X;

import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Ir, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1627406Ir extends C06FY<C06IF> {
    public final String LIZJ = "Descriptor兜底";

    @Override // X.C06LK
    public final Class<? extends Widget> LIZIZ() {
        return null;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final boolean LJIILL(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return false;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final ElementType LJIILLIIL(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return new ElementType(this.LIZJ, "ReplayFallBackDescriptor");
    }
}
