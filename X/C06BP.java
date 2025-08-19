package X;

import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.IRoomChannelService;
import com.bytedance.android.livesdk.vscore_api.tab.MultiTabType;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06BP, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06BP extends C067E<C1567305y8> implements InterfaceC16047069y<C1567305y8> {
    @Override // X.C06LK
    public final boolean loadAsync() {
        return true;
    }

    @Override // X.C06LK
    public final Class<? extends Widget> LIZIZ() {
        return ((IRoomChannelService) ServiceManager.LJIIJ(IRoomChannelService.class)).getChannelLinkStatusWidget(false);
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
        return layerContext2.getElementList().getChannelLinkSingleTab();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
    public final double audiencePortraitPriority(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return 0.1d;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final boolean LJIILL(LayerContext layerContext) {
        C1567205y7 layerContext2 = (C1567205y7) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        if (C1618306Fe.LJIIJ(layerContext2) && C06AF.LIZJ(layerContext2)) {
            return true;
        }
        return false;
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
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return LJIJ(AFLambdaS355S0000000_3.get$arr$(584));
    }
}
