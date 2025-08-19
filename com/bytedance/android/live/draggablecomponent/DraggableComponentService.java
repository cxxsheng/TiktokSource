package com.bytedance.android.live.draggablecomponent;

import X.C052M;
import X.C06FY;
import X.C06O3;
import X.C06O6;
import X.C1567205y7;
import X.C1623650sFE;
import X.C1627510sLS;
import X.C1641206Nz;
import X.C183Q;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.draggablecomponent.DraggableComponentServiceWidget;
import com.bytedance.android.live.room.api.draggablecomponent.IDraggableComponentService;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class DraggableComponentService implements IDraggableComponentService {
    @Override // com.bytedance.android.live.room.api.draggablecomponent.IDraggableComponentService
    public LayerDescriptor<? extends LayerContext> getDraggableComponentSvDesc() {
        return new C06FY<C1567205y7>() { // from class: X.06GK
            @Override // X.C06LK
            public final Class<? extends Widget> LIZIZ() {
                return DraggableComponentServiceWidget.class;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return layerContext2.getElementList().getDraggableServiceWidget();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return Intrinsics.areEqual(C06GL.LIZ.getValue().LIZ(), Boolean.TRUE);
            }
        };
    }

    @Override // com.bytedance.android.live.room.api.draggablecomponent.IDraggableComponentService
    public LayerDescriptor<? extends LayerContext> getDraggableComponentTetrisDesc() {
        return new TetrisDescriptor<C1567205y7>() { // from class: X.06GJ
            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisElementAttribute
            public final Tetris LIZ() {
                return new C06O2();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return LayerIndex.INDEX_12;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return layerContext2.getElementList().getDraggableComponent();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return Intrinsics.areEqual(C06GL.LIZ.getValue().LIZIZ(), Boolean.TRUE);
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                ElementConstraint elementConstraint = new ElementConstraint(-1.0f, -1.0f);
                ElementConstraint.Side side = ElementConstraint.Side.TOP;
                elementConstraint.LJ(side, side, 128.0f);
                ElementConstraint.Side side2 = ElementConstraint.Side.RIGHT;
                elementConstraint.LJ(side2, side2, 0.0f);
                ElementConstraint.Side side3 = ElementConstraint.Side.BOTTOM;
                elementConstraint.LJ(side3, side3, 52.0f);
                return elementConstraint;
            }
        };
    }

    @Override // com.bytedance.android.live.room.api.draggablecomponent.IDraggableComponentService
    public C06O3<C06O6> getWindowContainer() {
        C052M c052mLIZ = C1623650sFE.LIZ();
        if (c052mLIZ != null) {
            return c052mLIZ.nm();
        }
        return null;
    }

    @Override // com.bytedance.android.live.room.api.draggablecomponent.IDraggableComponentService
    public C1627510sLS initContext(DataCenter dataCenter, RoomContext roomContext) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        C1641206Nz c1641206Nz = new C1641206Nz(roomContext, dataCenter);
        C183Q.LIZ("DraggableWindowContext", c1641206Nz);
        c1641206Nz.c = null;
        return c1641206Nz;
    }
}
