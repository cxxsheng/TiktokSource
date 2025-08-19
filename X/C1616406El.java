package X;

import com.bytedance.android.live.core.tetris.componentx.layout.LayerType;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.castscreen.views.bytecast.GameCastScreenLiveConnectWidgetForByteCast;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06El, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1616406El extends C067E<C1567305y8> {
    @Override // X.C06LK
    public final boolean loadAsync() {
        return true;
    }

    @Override // X.C06LK
    public final Class<? extends Widget> LIZIZ() {
        return GameCastScreenLiveConnectWidgetForByteCast.class;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
    public final LayerType LJIJJLI() {
        return C15821061g.LIZJ;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final LayerIndex LJIIZILJ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return LayerIndex.INDEX_0;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final ElementType LJIILLIIL(LayerContext layerContext) {
        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        return layerContext2.getElementList().getCastScreen();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
    public final C1627306Iq LJIJJ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        C1627306Iq c1627306Iq = new C1627306Iq();
        c1627306Iq.LIZLLL();
        return c1627306Iq;
    }

    public static boolean LJJ(C1567305y8 c1567305y8) {
        RoomAuthStatus roomAuthStatus;
        VSCameraInfo vSCameraInfoLJIILLIIL;
        IRoomAuthStatus iRoomAuthStatus;
        RoomAuthStatus roomAuthStatus2;
        Room roomLJIJ = C1618306Fe.LJIJ(c1567305y8);
        if (roomLJIJ != null && (roomAuthStatus2 = roomLJIJ.mRoomAuthStatus) != null && roomAuthStatus2.castScreen == 1) {
            return true;
        }
        if (C04YG.LIZLLL(RoomContext.R9, c1567305y8.getDataCenter(), 0L, 2) != null) {
            InterfaceC1876707Go interfaceC1876707GoLJIIJJI = C1756906nc.LJIIJJI();
            if (interfaceC1876707GoLJIIJJI != null && interfaceC1876707GoLJIIJJI.LIZ(c1567305y8.getDataCenter())) {
                InterfaceC1876707Go interfaceC1876707GoLJIIJJI2 = C1756906nc.LJIIJJI();
                if (interfaceC1876707GoLJIIJJI2 != null && (vSCameraInfoLJIILLIIL = interfaceC1876707GoLJIIJJI2.LJIILLIIL(c1567305y8.getDataCenter())) != null && (iRoomAuthStatus = vSCameraInfoLJIILLIIL.cameraRoomAuth) != null && iRoomAuthStatus.getCastScreenExplicit() == 1) {
                    return true;
                }
                return false;
            }
            Room roomLJIJ2 = C1618306Fe.LJIJ(c1567305y8);
            if (roomLJIJ2 != null && (roomAuthStatus = roomLJIJ2.getRoomAuthStatus()) != null && roomAuthStatus.castScreenExplicit == 1) {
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
        if (C1618306Fe.LJIIJ(layerContext2)) {
            if (!(!C1618306Fe.LJIILL(layerContext2)) && C07NN.LIZLLL(layerContext2.getDataCenter()).ch()) {
                ElementConstraint elementConstraint = new ElementConstraint(0.0f, 211.0f);
                ElementConstraint.Side side = ElementConstraint.Side.TOP;
                elementConstraint.LJ(side, side, 160.0f);
                return elementConstraint;
            }
            ElementConstraint elementConstraint2 = new ElementConstraint(0.0f, 0.0f);
            ElementConstraint.Side side2 = ElementConstraint.Side.LEFT;
            elementConstraint2.LIZJ(side2, layerContext2.getElementList().getShadowPlayer(), side2, 0.0f);
            ElementConstraint.Side side3 = ElementConstraint.Side.RIGHT;
            elementConstraint2.LIZJ(side3, layerContext2.getElementList().getShadowPlayer(), side3, 0.0f);
            ElementConstraint.Side side4 = ElementConstraint.Side.BOTTOM;
            elementConstraint2.LIZJ(side4, layerContext2.getElementList().getShadowPlayer(), side4, 0.0f);
            ElementConstraint.Side side5 = ElementConstraint.Side.TOP;
            elementConstraint2.LIZJ(side5, layerContext2.getElementList().getShadowPlayer(), side5, 0.0f);
            return elementConstraint2;
        }
        return C15961066q.LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0148  */
    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILL(com.bytedance.android.live.core.tetris.layer.LayerContext r7) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1616406El.LJIILL(com.bytedance.android.live.core.tetris.layer.LayerContext):boolean");
    }
}
