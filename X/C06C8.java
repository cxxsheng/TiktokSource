package X;

import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.IDiggService;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06C8, reason: invalid class name */
/* loaded from: classes34.dex */
public class C06C8 extends C067E<C1567305y8> {
    @Override // X.C06LK
    public final boolean loadAsync() {
        return true;
    }

    @Override // X.C06LK
    public final Class<? extends Widget> LIZIZ() {
        return ((IDiggService) ServiceManager.LJIIJ(IDiggService.class)).getDiggWidgetClass();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    /* renamed from: LJJI, reason: merged with bridge method [inline-methods] */
    public LayerIndex LJIIZILJ(C1567305y8 layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return LayerIndex.INDEX_3;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final ElementType LJIILLIIL(LayerContext layerContext) {
        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        return layerContext2.getElementList().getDigg();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    /* renamed from: LJJ, reason: merged with bridge method [inline-methods] */
    public boolean LJIILL(C1567305y8 layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return C1618306Fe.LJIIJ(layerContext);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
    public final double audiencePortraitPriority(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return 1.1d;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
    public final ElementConstraint LJIJI(LayerContext layerContext) {
        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        ElementConstraint elementConstraintLIZ = C15961066q.LIZ();
        if (C06KL.LIZJ(layerContext2.getDataCenter())) {
            ElementConstraint.Side side = ElementConstraint.Side.BOTTOM;
            elementConstraintLIZ.LJ(side, side, 16.0f);
        }
        return elementConstraintLIZ;
    }
}
