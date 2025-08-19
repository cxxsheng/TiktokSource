package X;

import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.tetris.utils.TetrisOptABHelper;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.tetris.PublicScreenTetrominoV2;
import com.bytedance.android.livesdk.vscore_api.tab.MultiTabType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Ds, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1614506Ds extends TetrisDescriptor<C1567305y8> implements InterfaceC16047069y<C1567305y8> {
    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisElementAttribute
    public final Tetris LIZ() {
        return new PublicScreenTetrominoV2();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisElementAttribute
    public final boolean recyclable() {
        return TetrisOptABHelper.INSTANCE.enableRecyclable();
    }

    @Override // X.InterfaceC16047069y
    public final MultiTabType LJFF(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return MultiTabType.PUBLIC_INTERACT_TAB;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final LayerIndex LJIIZILJ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return LayerIndex.INDEX_2;
    }

    @Override // X.InterfaceC16039069q
    public final boolean LJI(LayerContext layerContext) {
        C1567305y8 layerContext2 = (C1567305y8) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        return C06BO.LIZ(layerContext2);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final boolean LJIILL(LayerContext layerContext) {
        C1567205y7 layerContext2 = (C1567205y7) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        return C1618306Fe.LJIIJ(layerContext2);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final ElementType LJIILLIIL(LayerContext layerContext) {
        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        return layerContext2.getElementList().getPortraitPublicScreen();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
    public final double anchorPriority(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return 1.1d;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
    public final double audiencePortraitPriority(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return 0.2d;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
    public final ElementConstraint LJIJI(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        ElementConstraint elementConstraint = new ElementConstraint(-1.0f, -1.0f);
        ElementConstraint.Side side = ElementConstraint.Side.BOTTOM;
        elementConstraint.LJ(side, side, 0.0f);
        return elementConstraint;
    }
}
