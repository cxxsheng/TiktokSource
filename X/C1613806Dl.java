package X;

import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_impl.paidlive.widget.PaidPlayerTipServiceWidget;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Dl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1613806Dl {
    public final LayerDescriptor<? extends LayerContext> LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        switch (key.hashCode()) {
            case -1399378345:
                if (!key.equals("PaidTetrisGestureWidgetDescriptor")) {
                    return null;
                }
                return new C067E<C1567205y7>() { // from class: X.06BL
                    @Override // X.C06LK
                    public final boolean loadAsync() {
                        return true;
                    }

                    @Override // X.C06LK
                    public final Class<? extends Widget> LIZIZ() {
                        return C16033069k.class;
                    }

                    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
                    public final ElementType LJIILLIIL(LayerContext layerContext) {
                        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                        return layerContext2.getElementList().getPaidLiveGesture();
                    }

                    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
                    public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                        C1567205y7 layerContext2 = (C1567205y7) layerContext;
                        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                        if (C1618306Fe.LJIIJ(layerContext2)) {
                            return LayerIndex.INDEX_11;
                        }
                        return LayerIndex.INDEX_4;
                    }

                    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
                    public final ElementConstraint LJIJI(LayerContext layerContext) {
                        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                        ElementConstraint elementConstraint = new ElementConstraint(-2.0f, -2.0f);
                        ElementConstraint.Side side = ElementConstraint.Side.BOTTOM;
                        elementConstraint.LJ(side, side, 0.0f);
                        ElementConstraint.Side side2 = ElementConstraint.Side.RIGHT;
                        elementConstraint.LJ(side2, side2, 0.0f);
                        return elementConstraint;
                    }

                    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
                    public final boolean LJIILL(LayerContext layerContext) {
                        Room value;
                        InterfaceC1162204Zt<Room> room;
                        C1567205y7 layerContext2 = (C1567205y7) layerContext;
                        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                        RoomContext roomContextLIZIZ = layerContext2.LIZIZ();
                        if (roomContextLIZIZ != null && (room = roomContextLIZIZ.getRoom()) != null) {
                            value = room.getValue();
                        } else {
                            value = null;
                        }
                        return !C1732906jk.LIZ(value, "PaidTetrisGesture");
                    }
                };
            case -562225349:
                if (!key.equals("PaidLiveShareTicketTetrisDescriptor")) {
                    return null;
                }
                return new TetrisDescriptor<C1567205y7>() { // from class: X.06DI
                    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisElementAttribute
                    public final Tetris LIZ() {
                        return new C1877407Gv();
                    }

                    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
                    public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                        return LayerIndex.INDEX_2;
                    }

                    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
                    public final ElementType LJIILLIIL(LayerContext layerContext) {
                        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                        return layerContext2.getElementList().getPaidLiveShareTicket();
                    }

                    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
                    public final ElementConstraint LJIJI(LayerContext layerContext) {
                        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                        ElementConstraint elementConstraint = new ElementConstraint(-2.0f, -2.0f);
                        ElementConstraint.Side side = ElementConstraint.Side.BOTTOM;
                        elementConstraint.LJ(side, side, 0.0f);
                        ElementConstraint.Side side2 = ElementConstraint.Side.RIGHT;
                        elementConstraint.LJ(side2, side2, 0.0f);
                        return elementConstraint;
                    }

                    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
                    public final boolean LJIILL(LayerContext layerContext) {
                        C1567205y7 layerContext2 = (C1567205y7) layerContext;
                        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                        if (C1618306Fe.LJIIJ(layerContext2) && C07NN.LIZLLL(layerContext2.getDataCenter()).ch() && C07NN.LIZLLL(layerContext2.getDataCenter()).Hg(PaidSceneEnum.PAID_ROOM)) {
                            return true;
                        }
                        return false;
                    }
                };
            case 48908846:
                if (!key.equals("PaidLiveTicketSaleCardWidgetDescriptor")) {
                    return null;
                }
                return new C1614206Dp();
            case 297620072:
                if (!key.equals("PaidScopeCheckServiceWidgetDescriptor")) {
                    return null;
                }
                return new C06FY<C1567205y7>() { // from class: X.06Az
                    @Override // X.C06LK
                    public final Class<? extends Widget> LIZIZ() {
                        return C1876607Gn.class;
                    }

                    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
                    public final ElementType LJIILLIIL(LayerContext layerContext) {
                        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                        return layerContext2.getElementList().getPaidScopeCheckServices();
                    }

                    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
                    public final boolean LJIILL(LayerContext layerContext) {
                        Room value;
                        InterfaceC1162204Zt<Room> room;
                        C1567205y7 layerContext2 = (C1567205y7) layerContext;
                        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                        RoomContext roomContextLIZIZ = layerContext2.LIZIZ();
                        if (roomContextLIZIZ != null && (room = roomContextLIZIZ.getRoom()) != null) {
                            value = room.getValue();
                        } else {
                            value = null;
                        }
                        if (C1732906jk.LIZ(value, "PaidScopeCheckService") || !Intrinsics.areEqual(C04M9.LIZ.getValue().LIZ(), Boolean.TRUE) || C06AF.LIZ(layerContext2)) {
                            return false;
                        }
                        return true;
                    }
                };
            case 1035599969:
                if (!key.equals("PaidConversionCardDescriptor")) {
                    return null;
                }
                return new C1614106Do();
            case 2143172954:
                if (!key.equals("PaidPlayerTipServiceWidgetDescriptor")) {
                    return null;
                }
                return new C06FY<C1567205y7>() { // from class: X.06Dk
                    @Override // X.C06LK
                    public final Class<? extends Widget> LIZIZ() {
                        return PaidPlayerTipServiceWidget.class;
                    }

                    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
                    public final boolean LJIILL(LayerContext layerContext) {
                        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                        return true;
                    }

                    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
                    public final ElementType LJIILLIIL(LayerContext layerContext) {
                        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                        return layerContext2.getElementList().getPaidPlayerTipServices();
                    }
                };
            default:
                return null;
        }
    }
}
