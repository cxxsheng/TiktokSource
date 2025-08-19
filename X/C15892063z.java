package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.core.performance.fwatchdog.WidgetFrameworkOptHelper;
import com.bytedance.android.live.core.tetris.componentx.layout.LayerType;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceGuestWidget;
import com.bytedance.android.live.ui.BaseLiveBackground;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.widget.GestureDetectLayout;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomSpecificSceneTypeInfo;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.063z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C15892063z extends AbstractC1621106Gg<C1567305y8> implements InterfaceC1621406Gj<C1567305y8>, C06A3<C1567305y8>, AnonymousClass0670<C1567305y8> {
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
        return C15909064q.LJJIZ;
    }

    @Override // X.AnonymousClass0670
    public final Integer LJIIIZ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return Integer.valueOf(R.id.l29);
    }

    @Override // X.C06A3
    public final boolean LIZJ(LayerContext layerContext) {
        IRoomSpecificSceneTypeInfo sceneTypeInfo;
        C1567305y8 layerContext2 = (C1567305y8) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        InterfaceC1540405tn interfaceC1540405tn = (InterfaceC1540405tn) layerContext2.LJIIJ.getAbility(InterfaceC1540405tn.class);
        if (interfaceC1540405tn == null) {
            return false;
        }
        Room roomLJIJ = C1618306Fe.LJIJ(layerContext2);
        LiveMode liveMode = interfaceC1540405tn.getLiveMode();
        if (liveMode == LiveMode.MEDIA) {
            return false;
        }
        if (liveMode != LiveMode.THIRD_PARTY && liveMode != LiveMode.SCREEN_RECORD && (roomLJIJ == null || (sceneTypeInfo = roomLJIJ.getSceneTypeInfo()) == null || sceneTypeInfo.isLandscapeVerticalRoom() != 1)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1621406Gj
    public final Widget LJIIL(LayerContext layerContext) {
        final InterfaceC1554905w8 interfaceC1554905w8LIZ;
        InterfaceC1558805wl interfaceC1558805wl;
        final C1567305y8 layerContext2 = (C1567305y8) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        InterfaceC1540405tn interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(layerContext2);
        GestureDetectLayout gestureDetectLayout = null;
        if (interfaceC1540405tnLIZIZ == null || (interfaceC1554905w8LIZ = C1572805z1.LIZ(layerContext2)) == null || (interfaceC1558805wl = (InterfaceC1558805wl) layerContext2.LJIIJ.getAbility(InterfaceC1558805wl.class)) == null) {
            return null;
        }
        final InterfaceC316240CLb liveVideoClientFactory = interfaceC1540405tnLIZIZ.getLiveVideoClientFactory();
        C0C5X c0c5x = new C0C5X() { // from class: X.066A
            @Override // X.C0C5X
            public final View LJJIJIIJIL() {
                InterfaceC1573705zA interfaceC1573705zALJIIJ = C1572805z1.LJIIJ(layerContext2);
                if (interfaceC1573705zALJIIJ != null) {
                    return interfaceC1573705zALJIIJ.LJJIJIIJIL();
                }
                return null;
            }

            @Override // X.C0C5X
            public final View LLILL() {
                InterfaceC1573705zA interfaceC1573705zALJIIJ = C1572805z1.LJIIJ(layerContext2);
                if (interfaceC1573705zALJIIJ != null) {
                    return interfaceC1573705zALJIIJ.LLILL();
                }
                return null;
            }

            @Override // X.C0C5X
            public final BaseLiveBackground m() {
                InterfaceC1573705zA interfaceC1573705zALJIIJ = C1572805z1.LJIIJ(layerContext2);
                if (interfaceC1573705zALJIIJ != null) {
                    return interfaceC1573705zALJIIJ.fi();
                }
                return null;
            }

            @Override // X.C0C5X
            public final void LLILLIZIL(Widget widget) {
                interfaceC1554905w8LIZ.k10(widget);
            }

            @Override // X.C0C5X
            public final Widget n(int i, String str) {
                C0C3F videoTalkService;
                boolean zLIZ = WidgetFrameworkOptHelper.LIZ();
                Widget interactAudienceGuestWidget = null;
                if (i != 1) {
                    if (i != 5) {
                        if (i == 9) {
                            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                            if (iInteractService != null && iInteractService.getProfileCardOutService() != null) {
                                interactAudienceGuestWidget = new C293010BTs();
                            }
                            interfaceC1554905w8LIZ.Uf0(R.id.s0e, interactAudienceGuestWidget, false, false);
                        }
                        return interactAudienceGuestWidget;
                    }
                    IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
                    if (iInteractService2 != null && (videoTalkService = iInteractService2.getVideoTalkService()) != null) {
                        interactAudienceGuestWidget = videoTalkService.LJI(new C066E());
                    }
                    interfaceC1554905w8LIZ.Uf0(R.id._4j1_res_0x7f0ac63c, interactAudienceGuestWidget, zLIZ, zLIZ);
                    return interactAudienceGuestWidget;
                }
                IInteractService iInteractService3 = (IInteractService) ServiceManager.getService(IInteractService.class);
                if (iInteractService3 != null && iInteractService3.getInteractAudienceService() != null) {
                    interactAudienceGuestWidget = new InteractAudienceGuestWidget();
                }
                interfaceC1554905w8LIZ.Uf0(R.id.r_w_res_0x7f0a78ea, interactAudienceGuestWidget, zLIZ, zLIZ);
                return interactAudienceGuestWidget;
            }
        };
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService == null) {
            return null;
        }
        GestureDetectLayout gestureDetectLayoutXS = interfaceC1558805wl.XS();
        if (gestureDetectLayoutXS instanceof ViewGroup) {
            gestureDetectLayout = gestureDetectLayoutXS;
        }
        return iInteractService.createLinkMultiControlWidget(c0c5x, gestureDetectLayout, Boolean.FALSE);
    }
}
