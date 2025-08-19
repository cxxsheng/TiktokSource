package X;

import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.chatroom.utils.VSMediaUIConfigHelper;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06BK, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06BK extends C067E<C1567305y8> {
    @Override // X.C06LK
    public final boolean loadAsync() {
        return false;
    }

    @Override // X.C06LK
    public final Class<? extends Widget> LIZIZ() {
        return C1665206Xf.class;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final boolean LJIILL(LayerContext layerContext) {
        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        return C06AF.LIZIZ(layerContext2);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final ElementType LJIILLIIL(LayerContext layerContext) {
        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        return layerContext2.getElementList().getMediaToolbar();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
    public final double audiencePortraitPriority(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return 0.1d;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final LayerIndex LJIIZILJ(LayerContext layerContext) {
        C1567205y7 layerContext2 = (C1567205y7) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        if (C1618306Fe.LJIIJ(layerContext2)) {
            return LayerIndex.INDEX_5;
        }
        return LayerIndex.INDEX_4;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
    public final ElementConstraint LJIJI(LayerContext layerContext) {
        C1567205y7 layerContext2 = (C1567205y7) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        float f = 20.0f;
        float f2 = 0.0f;
        if (C1618306Fe.LJIIJ(layerContext2)) {
            ElementConstraint elementConstraint = new ElementConstraint(0.0f, 3);
            if (!PadConfigUtils.LIZJ()) {
                f = 8.0f;
            }
            ElementConstraint.Side side = ElementConstraint.Side.BOTTOM;
            elementConstraint.LJ(side, side, f);
            ElementConstraint.Side side2 = ElementConstraint.Side.RIGHT;
            elementConstraint.LJ(side2, side2, 12.0f);
            return elementConstraint;
        }
        if (!PadConfigUtils.LIZJ()) {
            if (VSMediaUIConfigHelper.LIZ(layerContext2)) {
                f = 16.0f;
            } else {
                f = 11.0f;
            }
        }
        if (VSMediaUIConfigHelper.LIZ(layerContext2)) {
            f2 = 16.0f;
        }
        ElementConstraint elementConstraint2 = new ElementConstraint(-2.0f, 36.0f);
        ElementConstraint.Side side3 = ElementConstraint.Side.RIGHT;
        elementConstraint2.LJ(side3, side3, f2);
        ElementConstraint.Side side4 = ElementConstraint.Side.BOTTOM;
        elementConstraint2.LJ(side4, side4, f);
        elementConstraint2.LJIIIIZZ = false;
        return elementConstraint2;
    }
}
