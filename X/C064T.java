package X;

import android.view.ViewGroup;
import com.bytedance.android.live.broadcast.api.AnchorInteractionData;
import com.bytedance.android.live.core.tetris.componentx.layout.LayerType;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.064T, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C064T extends AbstractC1621106Gg<C1567305y8> implements InterfaceC1621406Gj<C1567305y8>, C06A3<C1567305y8>, AnonymousClass0670<C1567305y8> {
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

    @Override // X.InterfaceC15944065z
    public final ElementType LJIIJJI(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return C15909064q.LJJJI;
    }

    @Override // X.InterfaceC1621406Gj
    public final boolean LJIIIIZZ(LayerContext layerContext) {
        C1567205y7 layerContext2 = (C1567205y7) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        return C1618306Fe.LIZJ(layerContext2);
    }

    @Override // X.AnonymousClass0670
    public final Integer LJIIIZ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return Integer.valueOf(R.id.vce);
    }

    @Override // X.C06A3
    public final boolean LIZJ(LayerContext layerContext) {
        LiveMode liveMode;
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        InterfaceC1540405tn interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(layerContext);
        if (interfaceC1540405tnLIZIZ != null) {
            liveMode = interfaceC1540405tnLIZIZ.getLiveMode();
        } else {
            liveMode = null;
        }
        if (liveMode == LiveMode.AUDIO) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1621406Gj
    public final Widget LJIIL(LayerContext layerContext) {
        InterfaceC15853062m interfaceC15853062m;
        InterfaceC1702406ep<C063G> interfaceC1702406epCl1;
        C063G value;
        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        C0Q7A c0q7a = new C0Q7A();
        InterfaceC1540405tn interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(layerContext2);
        if (interfaceC1540405tnLIZIZ != null && interfaceC1540405tnLIZIZ.isAudiencePortrait() && C0Q4F.LIZIZ()) {
            c0q7a.U = true;
            MiddlewareRoomContext middlewareRoomContext = layerContext2.LJI;
            if (middlewareRoomContext != null && (interfaceC1702406epCl1 = middlewareRoomContext.cl1()) != null && (value = interfaceC1702406epCl1.getValue()) != null) {
                interfaceC15853062m = (InterfaceC15853062m) value.L41(InterfaceC15853062m.class);
            } else {
                interfaceC15853062m = null;
            }
            AnchorInteractionData anchorInteractionData = new AnchorInteractionData("", 7L, 20L, "");
            if (interfaceC15853062m != null) {
                interfaceC15853062m.LIZ(anchorInteractionData, C066Q.LIZ);
            }
        }
        return c0q7a;
    }
}
