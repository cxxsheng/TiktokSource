package com.bytedance.android.live.componentsmarket.impl.components.toparea;

import X.C067E;
import X.C06EH;
import X.C1503405np;
import X.C1567205y7;
import X.C15821061g;
import X.C1618306Fe;
import X.C1619206Fn;
import X.C970950bGU;
import X.InterfaceC15965066u;
import X.InterfaceC969610bEK;
import com.bytedance.android.live.componentsmarket.impl.components.kmp.KmpElementWrapper;
import com.bytedance.android.live.core.tetris.componentx.layout.LayerType;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.kmp.live.base.RoomBaseContext;
import com.bytedance.kmp.live.room.media.MediaTopAreaElement;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.AFLambdaS416S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LiveMediaTopAreaDescriptor extends C067E<C1567205y7> {
    @Override // X.C06LK
    public final Class<? extends Widget> LIZIZ() {
        return null;
    }

    @Override // X.C06LK
    public final boolean loadAsync() {
        return true;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
    public final LayerType LJIJJLI() {
        return C15821061g.LJ;
    }

    @Override // X.C067E, X.C06LK
    public final InterfaceC15965066u<? extends LayerContext> widgetFactory() {
        return new InterfaceC15965066u<LayerContext>() { // from class: com.bytedance.android.live.componentsmarket.impl.components.toparea.LiveMediaTopAreaDescriptor.widgetFactory.1
            @Override // X.InterfaceC15965066u
            public final Widget LIZ(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return new KmpElementWrapper(AFLambdaS416S0000000_3.get$arr$(0), new MediaTopAreaElement());
            }
        };
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final LayerIndex LJIIZILJ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return LayerIndex.INDEX_12;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
    public final double audiencePortraitPriority(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return 0.1d;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final boolean LJIILL(LayerContext layerContext) {
        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        if (C1619206Fn.LIZIZ(layerContext2) && C06EH.LIZ.getValue().booleanValue()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final ElementType LJIILLIIL(LayerContext layerContext) {
        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        layerContext2.getElementList().getClass();
        return MiddlewareBaseLayerContext.MiddlewareElements.n;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
    public final ElementConstraint LJIJI(LayerContext layerContext) {
        Long lValueOf;
        InterfaceC969610bEK<Integer> interfaceC969610bEKAl1;
        C1567205y7 layerContext2 = (C1567205y7) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        if (C1618306Fe.LJIIJ(layerContext2) && C1503405np.LIZIZ && C1503405np.LIZJ && C1503405np.LIZJ()) {
            C970950bGU c970950bGU = RoomBaseContext.g;
            Room roomLJIJ = C1618306Fe.LJIJ(layerContext2);
            if (roomLJIJ != null) {
                lValueOf = Long.valueOf(roomLJIJ.getId());
            } else {
                lValueOf = null;
            }
            String strValueOf = String.valueOf(lValueOf);
            c970950bGU.getClass();
            RoomBaseContext roomBaseContextLIZ = C970950bGU.LIZ(strValueOf);
            if (roomBaseContextLIZ != null && (interfaceC969610bEKAl1 = roomBaseContextLIZ.al1()) != null) {
                interfaceC969610bEKAl1.setValue(Integer.valueOf((int) UtilityKotlinExtentionsKt.LJIIJJI(C1503405np.LIZ(layerContext2.LIZ))));
            }
        }
        return LJIJ(AFLambdaS355S0000000_3.get$arr$(34));
    }
}
