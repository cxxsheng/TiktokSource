package X;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.broadcast.api.AnchorInteractionData;
import com.bytedance.android.live.core.tetris.componentx.layout.LayerType;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorWidget;
import com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceGuestWidget;
import com.bytedance.android.live.ui.BaseLiveBackground;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.interact.RadioStateCallback;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.063y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C15891063y extends AbstractC1621106Gg<C1567305y8> implements InterfaceC1621406Gj<C1567305y8>, C06A3<C1567305y8>, AnonymousClass0670<C1567305y8> {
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
        C1567305y8 layerContext2 = (C1567305y8) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        InterfaceC1540405tn interfaceC1540405tn = (InterfaceC1540405tn) layerContext2.LJIIJ.getAbility(InterfaceC1540405tn.class);
        if (interfaceC1540405tn != null) {
            C1618306Fe.LJIJ(layerContext2);
            LiveMode liveMode = interfaceC1540405tn.getLiveMode();
            if (liveMode == LiveMode.VIDEO || liveMode == LiveMode.AUDIO) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC1621406Gj
    public final Widget LJIIL(LayerContext layerContext) {
        final InterfaceC1554905w8 interfaceC1554905w8LIZ;
        View rootView;
        ViewGroup viewGroup;
        final C1567305y8 layerContext2 = (C1567305y8) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        final InterfaceC1540405tn interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(layerContext2);
        if (interfaceC1540405tnLIZIZ == null || (interfaceC1554905w8LIZ = C1572805z1.LIZ(layerContext2)) == null) {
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
        final InterfaceC316240CLb liveVideoClientFactory = interfaceC1540405tnLIZIZ.getLiveVideoClientFactory();
        Bundle bundleD70 = interfaceC1540405tnLIZIZ.D70();
        boolean z = false;
        if (bundleD70 != null) {
            z = bundleD70.getBoolean("data_live_has_continue_room_data", false);
        }
        C0C5X c0c5x = new C0C5X() { // from class: X.0660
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
                Intrinsics.checkNotNullParameter(widget, "widget");
                interfaceC1554905w8LIZ.k10(widget);
            }

            @Override // X.C0C5X
            public final Widget n(int i, String source) {
                C0C3I audioTalkService;
                InterfaceC15853062m interfaceC15853062m;
                C0C3F videoTalkService;
                InterfaceC1702406ep<C063G> interfaceC1702406epCl1;
                C063G value;
                Intrinsics.checkNotNullParameter(source, "source");
                Widget interactAudienceAnchorWidget = null;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 5) {
                                if (i == 9) {
                                    IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                                    if (iInteractService != null && iInteractService.getProfileCardOutService() != null) {
                                        interactAudienceAnchorWidget = new C293010BTs();
                                    }
                                    interfaceC1554905w8LIZ.Uf0(R.id.s0e, interactAudienceAnchorWidget, false, false);
                                }
                                return interactAudienceAnchorWidget;
                            }
                            InterfaceC639450Ovs liveStream = interfaceC1540405tnLIZIZ.getLiveStream();
                            C15891063y c15891063y = this;
                            RoomContext roomContextLIZIZ = layerContext2.LIZIZ();
                            c15891063y.getClass();
                            if (roomContextLIZIZ != null && (interfaceC1702406epCl1 = roomContextLIZIZ.cl1()) != null && (value = interfaceC1702406epCl1.getValue()) != null) {
                                interfaceC15853062m = (InterfaceC15853062m) value.L41(InterfaceC15853062m.class);
                            } else {
                                interfaceC15853062m = null;
                            }
                            AnchorInteractionData anchorInteractionData = new AnchorInteractionData("", 5L, 20L, "");
                            if (interfaceC15853062m != null) {
                                interfaceC15853062m.LIZ(anchorInteractionData, C066Q.LIZ);
                            }
                            IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
                            if (iInteractService2 != null && (videoTalkService = iInteractService2.getVideoTalkService()) != null) {
                                interactAudienceAnchorWidget = videoTalkService.LJJ(liveVideoClientFactory, liveStream);
                            }
                            interfaceC1554905w8LIZ.Uf0(R.id._4j1_res_0x7f0ac63c, interactAudienceAnchorWidget, false, false);
                            return interactAudienceAnchorWidget;
                        }
                        FragmentManager childFragmentManager = interfaceC1540405tnLIZIZ.getChildFragmentManager();
                        InterfaceC639450Ovs liveStream2 = interfaceC1540405tnLIZIZ.getLiveStream();
                        RadioStateCallback radioStateCallback = interfaceC1540405tnLIZIZ.getRadioStateCallback();
                        IInteractService iInteractService3 = (IInteractService) ServiceManager.getService(IInteractService.class);
                        if (iInteractService3 != null && (audioTalkService = iInteractService3.getAudioTalkService()) != null) {
                            interactAudienceAnchorWidget = audioTalkService.a0(childFragmentManager, liveStream2, radioStateCallback);
                        }
                        interfaceC1554905w8LIZ.Uf0(R.id.r_w_res_0x7f0a78ea, interactAudienceAnchorWidget, false, false);
                        return interactAudienceAnchorWidget;
                    }
                    IInteractService iInteractService4 = (IInteractService) ServiceManager.getService(IInteractService.class);
                    if (iInteractService4 != null && iInteractService4.getInteractAudienceService() != null) {
                        interactAudienceAnchorWidget = new InteractAudienceGuestWidget();
                    }
                    interfaceC1554905w8LIZ.Uf0(R.id.r_w_res_0x7f0a78ea, interactAudienceAnchorWidget, false, false);
                    return interactAudienceAnchorWidget;
                }
                IInteractService iInteractService5 = (IInteractService) ServiceManager.getService(IInteractService.class);
                if (iInteractService5 != null && iInteractService5.getInteractAudienceService() != null) {
                    interactAudienceAnchorWidget = new InteractAudienceAnchorWidget(liveVideoClientFactory, C0C58.LJIIL());
                }
                interfaceC1554905w8LIZ.Uf0(R.id.r_w_res_0x7f0a78ea, interactAudienceAnchorWidget, false, false);
                return interactAudienceAnchorWidget;
            }
        };
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService == null) {
            return null;
        }
        return iInteractService.createLinkMultiControlWidget(c0c5x, viewGroup, Boolean.valueOf(z));
    }
}
