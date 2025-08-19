package X;

import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.messagewindow.business.tetris.TopLeftWindowCardTetris;
import com.bytedance.android.livesdk.config.LIVE_PLAYER_LAYOUT_OPT_V1;
import com.bytedance.android.livesdk.vscore_api.tab.MultiTabType;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.MultiTabManagerImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06GA, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06GA extends TetrisDescriptor<MiddlewareBaseLayerContext> implements InterfaceC16047069y<MiddlewareBaseLayerContext> {
    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisElementAttribute
    public final Tetris LIZ() {
        return new TopLeftWindowCardTetris();
    }

    @Override // X.InterfaceC16047069y
    public final MultiTabType LJFF(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return MultiTabType.PUBLIC_INTERACT_TAB;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
    public final double anchorPriority(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return 2.1d;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
    public final double audiencePortraitPriority(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return 0.1d;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final ElementType LJIILLIIL(LayerContext layerContext) {
        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        layerContext2.getElementList().getClass();
        return MiddlewareBaseLayerContext.MiddlewareElements.LLJJLIIIJLLLLLLLZ;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final LayerIndex LJIIZILJ(LayerContext layerContext) {
        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        if (C07YC.LJ()) {
            if (C1619206Fn.LJFF(layerContext2)) {
                return LayerIndex.INDEX_6;
            }
            return LayerIndex.INDEX_7;
        }
        return LayerIndex.INDEX_5;
    }

    @Override // X.InterfaceC16039069q
    public final boolean LJI(LayerContext layerContext) {
        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        InterfaceC1754706nG interfaceC1754706nGLJIILJJIL = C1756906nc.LJIILJJIL();
        if (interfaceC1754706nGLJIILJJIL != null) {
            interfaceC1754706nGLJIILJJIL.LIZ();
            if (MultiTabManagerImpl.LIZ.LJI(layerContext2.getDataCenter()) && C1619206Fn.LJIIIIZZ(layerContext2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final boolean LJIILL(LayerContext layerContext) {
        Map<String, String> mapIb;
        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        InterfaceC1591810rPs interfaceC1591810rPsLJFF = C1689206ch.LJFF(0L, layerContext2.getDataCenter());
        if (interfaceC1591810rPsLJFF != null && (mapIb = interfaceC1591810rPsLJFF.ib()) != null) {
            mapIb.put("hasCheckedLoadContainer", ProfileManager.VERSION);
        }
        if (C1624460sGX.LIZLLL() && C1619206Fn.LJIIIIZZ(layerContext2)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
    public final ElementConstraint LJIJI(LayerContext layerContext) {
        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        float fLJIIL = 124.0f;
        if (LIVE_PLAYER_LAYOUT_OPT_V1.INSTANCE.getValue().booleanValue() && !C1619206Fn.LIZ(layerContext2) && C1503405np.LIZIZ && C1503405np.LIZJ && C1503405np.LIZJ()) {
            fLJIIL = 124.0f + UtilityKotlinExtentionsKt.LJIIL(C1503405np.LIZ(layerContext2.LIZ));
        }
        ElementConstraint elementConstraint = new ElementConstraint(-1.0f, -1.0f);
        ElementConstraint.Side side = ElementConstraint.Side.TOP;
        elementConstraint.LJ(side, side, fLJIIL);
        ElementConstraint.Side side2 = ElementConstraint.Side.BOTTOM;
        elementConstraint.LJ(side2, side2, 52.0f);
        ElementConstraint.Side side3 = ElementConstraint.Side.LEFT;
        elementConstraint.LJ(side3, side3, 12.0f);
        ElementConstraint.Side side4 = ElementConstraint.Side.RIGHT;
        elementConstraint.LJ(side4, side4, 12.0f);
        return elementConstraint;
    }
}
