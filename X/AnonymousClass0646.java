package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.core.tetris.componentx.layout.LayerType;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0646, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0646 extends AbstractC1621106Gg<C1567305y8> implements InterfaceC1621406Gj<C1567305y8>, C06A3<C1567305y8>, AnonymousClass0670<C1567305y8> {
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
        return false;
    }

    @Override // X.InterfaceC15944065z
    public final ElementType LJIIJJI(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return C15909064q.LJLJJLL;
    }

    @Override // X.AnonymousClass0670
    public final Integer LJIIIZ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return Integer.valueOf(R.id.vce);
    }

    @Override // X.C06A3
    public final boolean LIZJ(LayerContext layerContext) {
        InterfaceC1540405tn interfaceC1540405tnLIZIZ;
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        if (C0C6S.LIZJ() && ServiceManager.getService(IInteractService.class) != null && (interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(layerContext)) != null) {
            if (!interfaceC1540405tnLIZIZ.LP0()) {
                if (C0C6S.LIZJ() && interfaceC1540405tnLIZIZ.getLiveMode() != LiveMode.MEDIA) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1621406Gj
    public final Widget LJIIL(LayerContext layerContext) {
        View rootView;
        ViewGroup viewGroup;
        InterfaceC314510CEk interfaceC314510CEkCreateDynamicWidget;
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        InterfaceC1558805wl interfaceC1558805wlLJI = C1572805z1.LJI(layerContext);
        if (interfaceC1558805wlLJI != null) {
            rootView = interfaceC1558805wlLJI.getRootView();
        } else {
            rootView = null;
        }
        if (!(rootView instanceof ViewGroup) || (viewGroup = (ViewGroup) rootView) == null) {
            return null;
        }
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            interfaceC314510CEkCreateDynamicWidget = iInteractService.createDynamicWidget(viewGroup);
        } else {
            interfaceC314510CEkCreateDynamicWidget = null;
        }
        if (!(interfaceC314510CEkCreateDynamicWidget instanceof Widget)) {
            return null;
        }
        return (Widget) interfaceC314510CEkCreateDynamicWidget;
    }
}
