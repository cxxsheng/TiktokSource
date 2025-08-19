package X;

import android.view.View;
import com.bytedance.android.live.core.performance.layer.LayerFrameworkOptHelper;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeVisibilityControllerWidget;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.064D, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C064D extends AbstractC1621006Gf<C1567305y8> implements InterfaceC1621406Gj<C1567305y8>, C06A3<C1567305y8> {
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

    @Override // X.AbstractC1621006Gf
    public final C06A3 LJJ() {
        return this;
    }

    @Override // X.AbstractC1621006Gf
    public final InterfaceC15944065z LJJI() {
        return this;
    }

    @Override // X.InterfaceC15944065z
    public final ElementType LJIIJJI(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return C15909064q.LJ;
    }

    @Override // X.InterfaceC1621406Gj
    public final boolean LJIIIIZZ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        LayerFrameworkOptHelper.LIZ.getClass();
        return LayerFrameworkOptHelper.LIZIZ();
    }

    @Override // X.C06A3
    public final boolean LIZJ(LayerContext layerContext) {
        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        return !C064U.LIZ(layerContext2.getDataCenter());
    }

    @Override // X.InterfaceC1621406Gj
    public final Widget LJIIL(LayerContext layerContext) {
        final C1567305y8 layerContext2 = (C1567305y8) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        InterfaceC1558805wl interfaceC1558805wlLJI = C1572805z1.LJI(layerContext2);
        if (interfaceC1558805wlLJI == null) {
            return null;
        }
        C06OO c06ooLIZ = C1558905wm.LIZ(interfaceC1558805wlLJI);
        View rootView = interfaceC1558805wlLJI.getRootView();
        if (rootView == null) {
            return null;
        }
        return new LandscapeVisibilityControllerWidget(rootView, c06ooLIZ, new InterfaceC1144304Sw() { // from class: X.05zS
            @Override // X.InterfaceC1144304Sw
            public final Object get() {
                InterfaceC1575305zQ interfaceC1575305zQLJ = C1572805z1.LJ(layerContext2);
                if (interfaceC1575305zQLJ != null) {
                    return interfaceC1575305zQLJ.f31();
                }
                return null;
            }
        });
    }
}
