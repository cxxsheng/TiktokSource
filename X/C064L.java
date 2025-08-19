package X;

import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.plugin_api.LivePluginSPIManager;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.064L, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C064L extends AbstractC1621006Gf<C1567305y8> implements InterfaceC1621406Gj<C1567305y8>, C06A3<C1567305y8> {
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

    @Override // X.InterfaceC1621406Gj
    public final boolean LJIIIIZZ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return true;
    }

    @Override // X.InterfaceC15944065z
    public final ElementType LJIIJJI(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return C15909064q.LJJIL;
    }

    @Override // X.InterfaceC1621406Gj
    public final Widget LJIIL(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return new C061Y();
    }

    @Override // X.C06A3
    public final boolean LIZJ(LayerContext layerContext) {
        InterfaceC1540405tn interfaceC1540405tnLIZIZ;
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        LivePluginSPIManager.LJFF.getClass();
        if (!LivePluginSPIManager.LIZIZ() || LivePluginSPIManager.LIZJ() || (interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(layerContext)) == null) {
            return false;
        }
        return C064S.LIZ(interfaceC1540405tnLIZIZ);
    }
}
