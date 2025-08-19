package X;

import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.vscore_api.tab.MultiTabType;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.MultiTabManagerImpl;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.saleticket.PaidLiveTicketSaleCardWidget;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Dp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1614206Dp extends C067E<C1567205y7> implements InterfaceC16047069y<C1567205y7> {
    @Override // X.C06LK
    public final boolean loadAsync() {
        return false;
    }

    @Override // X.C06LK
    public final Class<? extends Widget> LIZIZ() {
        return PaidLiveTicketSaleCardWidget.class;
    }

    @Override // X.C067E, X.C06LK
    public final InterfaceC15965066u<C1567205y7> widgetFactory() {
        return new InterfaceC15965066u<C1567205y7>() { // from class: X.06Dq
            @Override // X.InterfaceC15965066u
            public final Widget LIZ(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return new PaidLiveTicketSaleCardWidget();
            }
        };
    }

    @Override // X.InterfaceC16047069y
    public final MultiTabType LJFF(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return MultiTabType.PUBLIC_INTERACT_TAB;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final LayerIndex LJIIZILJ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return LayerIndex.INDEX_6;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final ElementType LJIILLIIL(LayerContext layerContext) {
        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        return layerContext2.getElementList().getPaidLiveTicketCardPlaceHolder();
    }

    @Override // X.InterfaceC16039069q
    public final boolean LJI(LayerContext layerContext) {
        C1567205y7 layerContext2 = (C1567205y7) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        C1704906fE.LJIIIIZZ().LIZ();
        if (MultiTabManagerImpl.LIZ.LJI(layerContext2.getDataCenter()) && C1618306Fe.LJIIJ(layerContext2)) {
            return true;
        }
        return false;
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
        if (C1732906jk.LIZ(value, "PaidLiveTicketSaleCard") || !C1618306Fe.LJIIJ(layerContext2) || C06AF.LIZ(layerContext2)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
    public final ElementConstraint LJIJI(LayerContext layerContext) {
        int i;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtJm1;
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        int iLJIIIIZZ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070dbe);
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162204ZtJm1 = roomContextLIZLLL.jm1()) != null && interfaceC1162204ZtJm1.getValue().booleanValue() && C668970Q5s.LJJIZ()) {
            i = R.dimen.__res_0x7f070b58;
        } else {
            i = R.dimen.__res_0x7f070dbb;
        }
        int iLJIIIIZZ2 = C1621630sBy.LJIIIIZZ(i);
        ElementConstraint elementConstraint = new ElementConstraint(-2.0f, -2.0f);
        ElementConstraint.Side side = ElementConstraint.Side.RIGHT;
        elementConstraint.LJ(side, side, UtilityKotlinExtentionsKt.LJIIJJI(iLJIIIIZZ));
        ElementConstraint.Side side2 = ElementConstraint.Side.BOTTOM;
        elementConstraint.LJ(side2, side2, UtilityKotlinExtentionsKt.LJIIJJI(iLJIIIIZZ2));
        return elementConstraint;
    }
}
