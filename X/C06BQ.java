package X;

import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.ICommentService;
import com.bytedance.android.livesdk.utils.landscape.LandscapePublicScreenUtils;
import com.bytedance.android.livesdk.vscore_api.tab.MultiTabType;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06BQ, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06BQ extends C067E<C1567305y8> implements InterfaceC16047069y<C1567305y8> {
    @Override // X.C06LK
    public final boolean loadAsync() {
        return true;
    }

    @Override // X.C06LK
    public final Class<? extends Widget> LIZIZ() {
        return ((ICommentService) ServiceManager.LJIIJ(ICommentService.class)).getCommentWidgetClass();
    }

    @Override // X.InterfaceC16047069y
    public final MultiTabType LJFF(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return MultiTabType.PUBLIC_INTERACT_TAB;
    }

    @Override // X.InterfaceC16039069q
    public final boolean LJI(LayerContext layerContext) {
        C1567305y8 layerContext2 = (C1567305y8) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        return C06BO.LIZ(layerContext2);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final ElementType LJIILLIIL(LayerContext layerContext) {
        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        return layerContext2.getElementList().getComment();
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

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final boolean LJIILL(LayerContext layerContext) {
        C1567205y7 layerContext2 = (C1567205y7) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        if ((C1618306Fe.LJII(layerContext2) && C06AF.LIZJ(layerContext2)) || (!C1618306Fe.LJIIJ(layerContext2) && LandscapePublicScreenUtils.isSpiltMode(C06AF.LIZ(layerContext2), C1618306Fe.LJIJ(layerContext2)))) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
    public final ElementConstraint LJIJI(LayerContext layerContext) {
        C1567305y8 layerContext2 = (C1567305y8) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        ElementConstraint elementConstraint = new ElementConstraint(0.0f, -2.0f);
        ElementConstraint.Side side = ElementConstraint.Side.BOTTOM;
        elementConstraint.LJ(side, side, 0.0f);
        if (C06AF.LIZIZ(layerContext2)) {
            ElementConstraint.Side side2 = ElementConstraint.Side.RIGHT;
            ElementType mediaToolbar = layerContext2.getElementList().getMediaToolbar();
            ElementConstraint.Side side3 = ElementConstraint.Side.LEFT;
            elementConstraint.LIZJ(side2, mediaToolbar, side3, 0.0f);
            elementConstraint.LJ(side3, side3, 0.0f);
            return elementConstraint;
        }
        if (!C06AF.LIZ(layerContext2) && C1618306Fe.LJIIJ(layerContext2) && C06AF.LIZJ(layerContext2)) {
            return LJIJ(new ALambdaS887S0100000_3(layerContext2, 979));
        }
        if (!C06AF.LIZ(layerContext2) && C1618306Fe.LJIIJ(layerContext2)) {
            ElementConstraint.Side side4 = ElementConstraint.Side.RIGHT;
            ElementType toolbar = layerContext2.getElementList().getToolbar();
            ElementConstraint.Side side5 = ElementConstraint.Side.LEFT;
            elementConstraint.LIZJ(side4, toolbar, side5, 0.0f);
            elementConstraint.LJ(side5, side5, 0.0f);
            return elementConstraint;
        }
        if (!C06AF.LIZ(layerContext2) && C1618306Fe.LJII(layerContext2)) {
            ElementConstraint.Side side6 = ElementConstraint.Side.RIGHT;
            ElementType toolbar2 = layerContext2.getElementList().getToolbar();
            ElementConstraint.Side side7 = ElementConstraint.Side.LEFT;
            elementConstraint.LIZJ(side6, toolbar2, side7, 0.0f);
            elementConstraint.LIZJ(side7, layerContext2.getElementList().getLivePlayerControl(), side6, 0.0f);
            return elementConstraint;
        }
        ElementConstraint.Side side8 = ElementConstraint.Side.LEFT;
        elementConstraint.LJ(side8, side8, 0.0f);
        elementConstraint.LJIIJ = 8;
        return elementConstraint;
    }
}
