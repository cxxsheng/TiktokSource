package X;

import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.room.api.screenrotation.entrance.checker.LandscapeEntranceChecker;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.utils.VSMediaUIConfigHelper;
import com.bytedance.android.livesdk.utils.landscape.LandscapeNewStyleUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06FS, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06FS extends C067E<C1567305y8> {
    public final float LIZJ = 14.0f;
    public LandscapeEntranceChecker LIZLLL;

    @Override // X.C06LK
    public final boolean loadAsync() {
        return false;
    }

    @Override // X.C06LK
    public final Class<? extends Widget> LIZIZ() {
        return C079L.class;
    }

    @Override // X.C067E, X.C06LK
    public final InterfaceC15965066u<? extends LayerContext> widgetFactory() {
        return new InterfaceC15965066u<LayerContext>() { // from class: X.06FU
            @Override // X.InterfaceC15965066u
            public final Widget LIZ(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                C079L c079l = new C079L();
                LandscapeEntranceChecker landscapeEntranceChecker = this.LIZ.LIZLLL;
                if (landscapeEntranceChecker != null) {
                    c079l.v = landscapeEntranceChecker;
                }
                return c079l;
            }
        };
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
        return layerContext2.getElementList().getFullVideoButton();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
    public final ElementConstraint LJIJI(LayerContext layerContext) {
        boolean z;
        ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController;
        C1567305y8 layerContext2 = (C1567305y8) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        ElementConstraint elementConstraint = new ElementConstraint(-2.0f, -2.0f);
        ElementConstraint.Side side = ElementConstraint.Side.BOTTOM;
        elementConstraint.LIZJ(side, layerContext2.getElementList().getShadowPlayer(), side, 8.0f);
        ElementConstraint.Side side2 = ElementConstraint.Side.RIGHT;
        elementConstraint.LJ(side2, side2, 12.0f);
        elementConstraint.LJIIIIZZ = true;
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient != null && (iLivePlayerExtraRenderControllerExtraRenderController = currentClient.extraRenderController()) != null && iLivePlayerExtraRenderControllerExtraRenderController.LJIJJ()) {
            z = true;
        } else {
            z = false;
        }
        if (!C06AF.LIZJ(layerContext2) && ((LandscapeNewStyleUtils.LIZ() == 2 && !z) || (LandscapeNewStyleUtils.LIZ() == 3 && !z))) {
            elementConstraint = new ElementConstraint(-2.0f, -2.0f);
            elementConstraint.LIZJ(ElementConstraint.Side.TOP, layerContext2.getElementList().getShadowPlayer(), side, this.LIZJ);
            elementConstraint.LJ(side2, side2, 12.0f);
            elementConstraint.LJIIIIZZ = true;
        }
        if (FoldScreenUtils.LJFF()) {
            return LJIJ(new ALambdaS887S0100000_3(layerContext2, 851));
        }
        return elementConstraint;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final boolean LJIILL(LayerContext layerContext) {
        boolean z;
        RoomContext roomContextLIZLLL;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtPm1;
        C1567205y7 layerContext2 = (C1567205y7) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        DataCenter dataCenter = layerContext2.getDataCenter();
        if (dataCenter != null && !DataCenterExtensionsKt.isPortrait(dataCenter, true)) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = !z;
        if (C06FR.LIZIZ()) {
            LandscapeEntranceChecker landscapeEntranceChecker = new LandscapeEntranceChecker(layerContext2.LIZIZ(), layerContext2.getDataCenter());
            this.LIZLLL = landscapeEntranceChecker;
            if (landscapeEntranceChecker.LIZIZ(C079Q.LIZ)) {
                return true;
            }
            return false;
        }
        Room roomLJIJ = C1618306Fe.LJIJ(layerContext2);
        if (z2 && roomLJIJ != null && !roomLJIJ.isStar()) {
            if ((roomLJIJ.isThirdParty || roomLJIJ.isScreenshot) && !C06AF.LIZJ(layerContext2) && !VSMediaUIConfigHelper.LIZ(layerContext2)) {
                DataCenter dataCenter2 = layerContext2.getDataCenter();
                if ((dataCenter2 == null || !Intrinsics.areEqual(dataCenter2.get("data_is_anchor", (String) Boolean.FALSE), Boolean.TRUE)) && (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, layerContext2.getDataCenter(), 0L, 2)) != null && (interfaceC1162204ZtPm1 = roomContextLIZLLL.Pm1()) != null && interfaceC1162204ZtPm1.getValue().booleanValue()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
