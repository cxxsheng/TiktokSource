package X;

import android.view.ViewGroup;
import com.bytedance.android.live.core.tetris.componentx.layout.LayerType;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.template.ITemplateContext;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.live.room.IMiddlewareMicRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.064H, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C064H extends AbstractC1621106Gg<C1567305y8> implements InterfaceC1621406Gj<C1567305y8>, C06A3<C1567305y8>, AnonymousClass0670<C1567305y8> {
    @Override // X.AnonymousClass0670
    public final ViewGroup LJ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return null;
    }

    @Override // X.InterfaceC1621406Gj
    public final Widget LJIIL(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return null;
    }

    @Override // X.C06A3
    public final /* synthetic */ void LJIILIIL() {
    }

    @Override // X.InterfaceC1621406Gj
    public final void LJIILJJIL(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
    }

    @Override // X.AbstractC1621106Gg
    public final C064W LJJ() {
        return this;
    }

    @Override // X.AbstractC1621106Gg
    public final C06A3 LJJI() {
        return this;
    }

    @Override // X.AbstractC1621106Gg
    public final InterfaceC15944065z LJJIFFI() {
        return this;
    }

    @Override // X.AnonymousClass0670
    public final LayerType getLayerType() {
        return C15821061g.LJFF;
    }

    @Override // X.InterfaceC1621406Gj
    public final Class<? extends Widget> LJII() {
        IMicRoomService iMicRoomService = (IMicRoomService) ServiceManager.getService(IMicRoomService.class);
        if (iMicRoomService != null) {
            return iMicRoomService.getMicRoomAnchorWidget();
        }
        return null;
    }

    @Override // X.InterfaceC1621406Gj
    public final boolean LJIIIIZZ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return true;
    }

    @Override // X.InterfaceC15944065z
    public final ElementType LJIIJJI(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return C15909064q.LJIL;
    }

    @Override // X.AnonymousClass0670
    public final Integer LJIIIZ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return Integer.valueOf(R.id.n8r);
    }

    @Override // X.C06A3
    public final boolean LIZJ(LayerContext layerContext) {
        Room room;
        IMiddlewareMicRoomService iMiddlewareMicRoomService;
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        InterfaceC1540405tn interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(layerContext);
        if (interfaceC1540405tnLIZIZ == null || (room = interfaceC1540405tnLIZIZ.getRoom()) == null) {
            return false;
        }
        ITemplateContext templateContext = layerContext.getTemplateContext();
        if ((templateContext != null && templateContext.canUseTemplate() && templateContext.needHideOldElement(MiddlewareBaseLayerContext.MiddlewareElements.LIZ.getLandscapeDiscovery())) || !interfaceC1540405tnLIZIZ.isAudienceLandscape() || room.isMediaRoom() || (iMiddlewareMicRoomService = (IMiddlewareMicRoomService) ServiceManager.getService(IMicRoomService.class)) == null || !iMiddlewareMicRoomService.isMicRoom(room)) {
            return false;
        }
        return true;
    }
}
