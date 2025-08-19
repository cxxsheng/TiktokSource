package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.core.tetris.componentx.layout.LayerType;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.medialink.IMediaLinkOutService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.063w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C15889063w extends AbstractC1621106Gg<C1567305y8> implements InterfaceC1621406Gj<C1567305y8>, C06A3<C1567305y8>, AnonymousClass0670<C1567305y8> {
    @Override // X.AnonymousClass0670
    public final ViewGroup LJ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return null;
    }

    @Override // X.InterfaceC1621406Gj
    public final Class<? extends Widget> LJII() {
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
        return C15821061g.LIZ;
    }

    @Override // X.InterfaceC1621406Gj
    public final boolean LJIIIIZZ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return true;
    }

    @Override // X.InterfaceC15944065z
    public final ElementType LJIIJJI(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return C15909064q.LJJIJIL;
    }

    @Override // X.AnonymousClass0670
    public final Integer LJIIIZ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return Integer.valueOf(R.id.l1t);
    }

    @Override // X.C06A3
    public final boolean LIZJ(LayerContext layerContext) {
        C1567205y7 layerContext2 = (C1567205y7) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        if (C1537505tK.LIZ.getValue().booleanValue() && !C1732906jk.LIZ(C1618306Fe.LJIJ(layerContext2), "RevMediaLinkControl")) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1621406Gj
    public final Widget LJIIL(LayerContext layerContext) {
        final InterfaceC1540405tn interfaceC1540405tnLIZIZ;
        final InterfaceC1554905w8 interfaceC1554905w8LIZ;
        View rootView;
        ViewGroup viewGroup;
        C1567205y7 layerContext2 = (C1567205y7) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        Room roomLJIJ = C1618306Fe.LJIJ(layerContext2);
        if (roomLJIJ == null || (interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(layerContext2)) == null || (interfaceC1554905w8LIZ = C1572805z1.LIZ(layerContext2)) == null) {
            return null;
        }
        InterfaceC1558805wl interfaceC1558805wlOR = interfaceC1540405tnLIZIZ.oR();
        if (interfaceC1558805wlOR != null) {
            rootView = interfaceC1558805wlOR.getRootView();
        } else {
            rootView = null;
        }
        if (rootView instanceof ViewGroup) {
            viewGroup = (ViewGroup) rootView;
        } else {
            viewGroup = null;
        }
        C06AS c06as = new C06AS() { // from class: X.060Y
            @Override // X.C06AS
            public final void LIZ(LiveWidget liveWidget) {
                interfaceC1554905w8LIZ.k10(liveWidget);
            }

            @Override // X.C06AS
            public final Widget LIZIZ(InterfaceC21054317Ko interfaceC21054317Ko) {
                Widget widgetCreateMediaMultiAudienceWidget;
                IMediaLinkOutService iMediaLinkOutService = (IMediaLinkOutService) ServiceManager.getService(IMediaLinkOutService.class);
                if (iMediaLinkOutService != null) {
                    widgetCreateMediaMultiAudienceWidget = iMediaLinkOutService.createMediaMultiAudienceWidget(interfaceC21054317Ko);
                } else {
                    widgetCreateMediaMultiAudienceWidget = null;
                }
                interfaceC1554905w8LIZ.Uf0(R.id.qof, widgetCreateMediaMultiAudienceWidget, true, false);
                return widgetCreateMediaMultiAudienceWidget;
            }
        };
        IMediaLinkOutService iMediaLinkOutService = (IMediaLinkOutService) ServiceManager.getService(IMediaLinkOutService.class);
        if (iMediaLinkOutService == null) {
            return null;
        }
        return iMediaLinkOutService.createRevMediaControlWidget(roomLJIJ, c06as, viewGroup);
    }
}
