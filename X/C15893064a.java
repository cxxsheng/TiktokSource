package X;

import android.view.ViewGroup;
import com.bytedance.android.live.core.tetris.componentx.layout.LayerType;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.livesdk.mockvideo.MockVideoControlWidget;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.064a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C15893064a extends AbstractC1621106Gg<C1567305y8> implements InterfaceC1621406Gj<C1567305y8>, C06A3<C1567305y8>, AnonymousClass0670<C1567305y8> {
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

    @Override // X.InterfaceC1621406Gj
    public final Class<? extends Widget> LJII() {
        return MockVideoControlWidget.class;
    }

    @Override // X.AnonymousClass0670
    public final LayerType getLayerType() {
        return C15821061g.LJFF;
    }

    @Override // X.InterfaceC1621406Gj
    public final boolean LJIIIIZZ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return true;
    }

    @Override // X.InterfaceC15944065z
    public final ElementType LJIIJJI(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return C15909064q.LJLLLLLL;
    }

    @Override // X.AnonymousClass0670
    public final Integer LJIIIZ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return Integer.valueOf(R.id.rg__res_0x7f0a73c0);
    }

    @Override // X.C06A3
    public final boolean LIZJ(LayerContext layerContext) {
        InterfaceC1540405tn interfaceC1540405tn;
        C1567305y8 layerContext2 = (C1567305y8) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        if (C1618306Fe.LIZJ(layerContext2) && (interfaceC1540405tn = (InterfaceC1540405tn) layerContext2.LJIIJ.getAbility(InterfaceC1540405tn.class)) != null) {
            interfaceC1540405tn.getLiveMode();
            return false;
        }
        return false;
    }
}
