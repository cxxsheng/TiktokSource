package X;

import android.view.View;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.064Q, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C064Q extends AbstractC1621006Gf<C1567305y8> implements InterfaceC1621406Gj<C1567305y8>, C06A3<C1567305y8> {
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

    @Override // X.C06A3
    public final boolean LIZJ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return true;
    }

    @Override // X.InterfaceC1621406Gj
    public final boolean LJIIIIZZ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return true;
    }

    @Override // X.InterfaceC15944065z
    public final ElementType LJIIJJI(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return C15909064q.LJFF;
    }

    @Override // X.InterfaceC1621406Gj
    public final Widget LJIIL(LayerContext layerContext) {
        View rootView;
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        InterfaceC1558805wl interfaceC1558805wlLJI = C1572805z1.LJI(layerContext);
        if (interfaceC1558805wlLJI != null && (rootView = interfaceC1558805wlLJI.getRootView()) != null) {
            return new C1463105hK(rootView);
        }
        return null;
    }
}
