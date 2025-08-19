package X;

import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.chatroom.playback4live.tetris.LivePlaybackTetris;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Fm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1619106Fm extends TetrisDescriptor<C1567205y7> {
    public final float LIZJ = 8.0f;
    public final float LIZLLL = 44.0f;

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisElementAttribute
    public final Tetris LIZ() {
        return new LivePlaybackTetris();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final LayerIndex LJIIZILJ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return LayerIndex.INDEX_4;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final ElementType LJIILLIIL(LayerContext layerContext) {
        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        return layerContext2.getElementList().getPlayerProgressBarTetris();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final boolean LJIILL(LayerContext layerContext) {
        C1567205y7 layerContext2 = (C1567205y7) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        if (!C06HF.LIZLLL(layerContext2.LIZIZ(), layerContext2.getDataCenter())) {
            if ((C1618306Fe.LJIIJ(layerContext2) || (!C1618306Fe.LJIIJ(layerContext2) && C1619206Fn.LIZIZ(layerContext2))) && !C1618306Fe.LIZJ(layerContext2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
    public final ElementConstraint LJIJI(LayerContext layerContext) {
        C1567205y7 layerContext2 = (C1567205y7) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        ElementConstraint elementConstraintLJIJ = LJIJ(new ALambdaS887S0100000_3(layerContext2, 207));
        if (C1618306Fe.LJIIJ(layerContext2)) {
            elementConstraintLJIJ.LJIIIZ(layerContext2.getElementList().getShadowPlayer(), new ALambdaS887S0100000_3(this, 205));
            elementConstraintLJIJ.LJI(layerContext2.getElementList().getShadowPlayer(), null);
            elementConstraintLJIJ.LIZ(layerContext2.getElementList().getShadowPlayer(), new ALambdaS887S0100000_3(this, 206));
            return elementConstraintLJIJ;
        }
        if (!C1618306Fe.LJIIJ(layerContext2)) {
            ElementConstraint.Side side = ElementConstraint.Side.LEFT;
            elementConstraintLJIJ.LJ(side, side, 8.0f);
            ElementConstraint.Side side2 = ElementConstraint.Side.RIGHT;
            elementConstraintLJIJ.LJ(side2, side2, 8.0f);
            ElementConstraint.Side side3 = ElementConstraint.Side.BOTTOM;
            elementConstraintLJIJ.LJ(side3, side3, 20.0f);
            return elementConstraintLJIJ;
        }
        elementConstraintLJIJ.LJIIIZ(layerContext2.getElementList().getShadowPlayer(), null);
        elementConstraintLJIJ.LJI(layerContext2.getElementList().getShadowPlayer(), null);
        elementConstraintLJIJ.LIZ(layerContext2.getElementList().getShadowPlayer(), null);
        return elementConstraintLJIJ;
    }
}
