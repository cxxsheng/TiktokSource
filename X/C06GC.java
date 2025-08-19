package X;

import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.messagewindow.business.tetris.MsgWindowCardTetris;
import com.bytedance.android.livesdk.vscore_api.tab.MultiTabType;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.MultiTabManagerImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06GC, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06GC extends TetrisDescriptor<MiddlewareBaseLayerContext> implements InterfaceC16047069y<MiddlewareBaseLayerContext> {
    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisElementAttribute
    public final Tetris LIZ() {
        return new MsgWindowCardTetris();
    }

    @Override // X.InterfaceC16047069y
    public final MultiTabType LJFF(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return MultiTabType.PUBLIC_INTERACT_TAB;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final ElementType LJIILLIIL(LayerContext layerContext) {
        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        return layerContext2.getElementList().getMsgWindowCard();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
    public final double anchorPriority(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return 3.1d;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
    public final double audiencePortraitPriority(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return 0.1d;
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
        return C07YC.LIZ();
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
        if (C1619206Fn.LJFF(layerContext2)) {
            return LayerIndex.INDEX_5;
        }
        return LayerIndex.INDEX_6;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
    public final ElementConstraint LJIJI(LayerContext layerContext) {
        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        if (C1619206Fn.LJIIIZ(layerContext2) && C1619206Fn.LJFF(layerContext2)) {
            return LJIJ(new ALambdaS887S0100000_3(layerContext2, 94));
        }
        return C15961066q.LIZ();
    }
}
