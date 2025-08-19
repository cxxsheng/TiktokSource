package X;

import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.chatroom.vs.widget.landscape.MatchRoomLandscapeGestureWidget;
import com.bytedance.android.livesdk.chatroom.vs.widget.landscape.VSRoomLandscapeResetPlayerViewWidget;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06JT, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06JT implements InterfaceC1609406Bt, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1609406Bt
    public final C067E LIZ(int i) {
        if (i != 0) {
            if (i != 1) {
                return null;
            }
            return new C067E<MiddlewareBaseLayerContext>() { // from class: X.06FO
                public static final /* synthetic */ int LIZJ = 0;

                @Override // X.C06LK
                public final boolean loadAsync() {
                    return true;
                }

                @Override // X.C06LK
                public final Class<? extends Widget> LIZIZ() {
                    return VSRoomLandscapeResetPlayerViewWidget.class;
                }

                @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
                public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                    Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                    return LayerIndex.INDEX_4;
                }

                @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
                public final boolean LJIILL(LayerContext layerContext) {
                    MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                    Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                    return C06JP.LIZ(layerContext2.getDataCenter());
                }

                @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
                public final ElementType LJIILLIIL(LayerContext layerContext) {
                    MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                    Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                    return layerContext2.getElementList().getVsLandscapeResetPlayerView();
                }

                @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
                public final ElementConstraint LJIJI(LayerContext layerContext) {
                    MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                    Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                    ElementConstraint elementConstraint = new ElementConstraint(-2.0f, -2.0f);
                    ElementConstraint.Side side = ElementConstraint.Side.LEFT;
                    ElementType comment = layerContext2.getElementList().getComment();
                    ElementConstraint.Side side2 = ElementConstraint.Side.RIGHT;
                    elementConstraint.LIZJ(side, comment, side2, 0.0f);
                    ElementConstraint.Side side3 = ElementConstraint.Side.BOTTOM;
                    elementConstraint.LIZJ(side3, layerContext2.getElementList().getShadowPlayer(), side3, 17.0f);
                    elementConstraint.LIZJ(side2, layerContext2.getElementList().getToolbar(), side, 0.0f);
                    return elementConstraint;
                }
            };
        }
        return new C067E<MiddlewareBaseLayerContext>() { // from class: X.06Da
            @Override // X.C06LK
            public final boolean loadAsync() {
                return true;
            }

            @Override // X.C06LK
            public final Class<? extends Widget> LIZIZ() {
                return MatchRoomLandscapeGestureWidget.class;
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
                return layerContext2.getElementList().getMatchLandGesture();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return C15961066q.LIZ();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                if (C06DN.LIZIZ(layerContext2)) {
                    return C1628506Jc.LJ(layerContext2);
                }
                return false;
            }
        };
    }

    @Override // X.InterfaceC1609406Bt
    public final RecyclableWidgetManager LIZIZ(DataCenter dataCenter) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        ReplayDataContext.Q.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) replayDataContextLIZIZ.P.LIZ(replayDataContextLIZIZ, ReplayDataContext.R[44])) != null) {
            return (RecyclableWidgetManager) interfaceC1162304Zu.getValue();
        }
        return null;
    }
}
