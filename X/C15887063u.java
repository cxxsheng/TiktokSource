package X;

import android.view.ViewGroup;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.bgbroadcast.game.link.widget.ScreenLiveLinkWidget;
import com.bytedance.android.live.core.tetris.componentx.layout.LayerType;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.plugin_api.LivePluginSPIManager;
import com.bytedance.android.livesdk.widget.GestureDetectLayout;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.063u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C15887063u extends AbstractC1621106Gg<C1567305y8> implements InterfaceC1621406Gj<C1567305y8>, C06A3<C1567305y8>, AnonymousClass0670<C1567305y8> {
    public static final /* synthetic */ int LIZJ = 0;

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
        return C15909064q.LJJIJLIJ;
    }

    @Override // X.AnonymousClass0670
    public final Integer LJIIIZ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return Integer.valueOf(R.id.l3i);
    }

    @Override // X.C06A3
    public final boolean LIZJ(LayerContext layerContext) {
        InterfaceC1540405tn interfaceC1540405tnLIZIZ;
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        LivePluginSPIManager.LJFF.getClass();
        if ((LivePluginSPIManager.LIZIZ() && !LivePluginSPIManager.LIZJ()) || (interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(layerContext)) == null) {
            return false;
        }
        return C064S.LIZ(interfaceC1540405tnLIZIZ);
    }

    @Override // X.InterfaceC1621406Gj
    public final Widget LJIIL(LayerContext layerContext) {
        final InterfaceC1554905w8 interfaceC1554905w8LIZ;
        InterfaceC1558805wl interfaceC1558805wl;
        IMessage iMessageHV0;
        InterfaceC15832061r interfaceC15832061r;
        C1567305y8 layerContext2 = (C1567305y8) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        final InterfaceC1540405tn interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(layerContext2);
        GestureDetectLayout gestureDetectLayout = null;
        if (interfaceC1540405tnLIZIZ == null || (interfaceC1554905w8LIZ = C1572805z1.LIZ(layerContext2)) == null || (interfaceC1558805wl = (InterfaceC1558805wl) layerContext2.LJIIJ.getAbility(InterfaceC1558805wl.class)) == null) {
            return null;
        }
        InterfaceC1448780nhB interfaceC1448780nhB = new InterfaceC1448780nhB() { // from class: X.060i
            @Override // X.InterfaceC1448780nhB
            public final InterfaceC316240CLb getLiveVideoClientFactory() {
                return interfaceC1540405tnLIZIZ.getLiveVideoClientFactory();
            }

            @Override // X.InterfaceC1448780nhB
            public final Widget LIZ() {
                Widget widgetCreateScreenLiveWidget;
                InterfaceC316240CLb liveVideoClientFactory = interfaceC1540405tnLIZIZ.getLiveVideoClientFactory();
                IBroadcastService iBroadcastService = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class);
                if (iBroadcastService != null) {
                    widgetCreateScreenLiveWidget = iBroadcastService.createScreenLiveWidget(liveVideoClientFactory);
                } else {
                    widgetCreateScreenLiveWidget = null;
                }
                interfaceC1554905w8LIZ.Uf0(R.id.wx7, widgetCreateScreenLiveWidget, true, false);
                return widgetCreateScreenLiveWidget;
            }

            @Override // X.InterfaceC1448780nhB
            public final void LIZIZ(ScreenLiveLinkWidget screenLiveLinkWidget) {
                interfaceC1554905w8LIZ.k10(screenLiveLinkWidget);
            }
        };
        InterfaceC1572905z2 interfaceC1572905z2 = layerContext2.LJIIJ;
        if (interfaceC1572905z2 != null && (interfaceC15832061r = (InterfaceC15832061r) interfaceC1572905z2.getAbility(InterfaceC15832061r.class)) != null) {
            iMessageHV0 = interfaceC15832061r.HV0();
        } else {
            iMessageHV0 = null;
        }
        IBroadcastService iBroadcastService = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class);
        if (iBroadcastService == null) {
            return null;
        }
        GestureDetectLayout gestureDetectLayoutXS = interfaceC1558805wl.XS();
        if (gestureDetectLayoutXS instanceof ViewGroup) {
            gestureDetectLayout = gestureDetectLayoutXS;
        }
        return iBroadcastService.createScreenControlWidget(interfaceC1448780nhB, gestureDetectLayout, iMessageHV0);
    }
}
