package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.performance.fwatchdog.WidgetFrameworkOptHelper;
import com.bytedance.android.live.core.tetris.componentx.layout.LayerType;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorWidget;
import com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceGuestWidget;
import com.bytedance.android.live.ui.BaseLiveBackground;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.RadioStateCallback;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.063x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C15890063x extends AbstractC1621106Gg<C1567305y8> implements InterfaceC1621406Gj<C1567305y8>, C06A3<C1567305y8>, AnonymousClass0670<C1567305y8> {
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
        return C15909064q.LJJIZ;
    }

    @Override // X.InterfaceC1621406Gj
    public final boolean LJIIIIZZ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return !C0Q4F.LIZIZ();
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
        if (interfaceC1540405tn == null) {
            return false;
        }
        Room roomLJIJ = C1618306Fe.LJIJ(layerContext2);
        LiveMode liveMode = interfaceC1540405tn.getLiveMode();
        if (liveMode == LiveMode.MEDIA) {
            return false;
        }
        if (liveMode != LiveMode.VIDEO && liveMode != LiveMode.AUDIO && ((liveMode != LiveMode.SCREEN_RECORD || C1732906jk.LIZ(roomLJIJ, "LinkMultiControl")) && liveMode != LiveMode.THIRD_PARTY)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1621406Gj
    public final Widget LJIIL(LayerContext layerContext) {
        final InterfaceC1554905w8 interfaceC1554905w8LIZ;
        View rootView;
        ViewGroup viewGroup;
        View rootView2;
        final C1567305y8 layerContext2 = (C1567305y8) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        final InterfaceC1540405tn interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(layerContext2);
        C061L c061lCreateLinkMultiControlWidget = null;
        ViewGroup viewGroup2 = null;
        c061lCreateLinkMultiControlWidget = null;
        c061lCreateLinkMultiControlWidget = null;
        c061lCreateLinkMultiControlWidget = null;
        if (interfaceC1540405tnLIZIZ != null && (interfaceC1554905w8LIZ = C1572805z1.LIZ(layerContext2)) != null) {
            Room roomLJIJ = C1618306Fe.LJIJ(layerContext2);
            LiveMode liveMode = interfaceC1540405tnLIZIZ.getLiveMode();
            if (liveMode == LiveMode.VIDEO || liveMode == LiveMode.AUDIO || (liveMode == LiveMode.SCREEN_RECORD && !C1732906jk.LIZ(roomLJIJ, "LinkMultiControl"))) {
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
                final boolean z = !C0Q4F.LIZIZ();
                C0C5X c0c5x = new C0C5X() { // from class: X.0666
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
                        C0Q4F.LJ("unloadWidget", String.valueOf(widget));
                    }

                    @Override // X.C0C5X
                    public final Widget n(int i, final String str) {
                        C0C3I audioTalkService;
                        C0C3F videoTalkService;
                        boolean zLIZ = WidgetFrameworkOptHelper.LIZ();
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
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("isAsyncLoad = ");
                                    sb.append(z);
                                    sb.append(", source = ");
                                    sb.append(str);
                                    C0Q4F.LJ("loadVideoTalkRoomGuestWidget", StringBuilderCache.release(sb));
                                    final C15890063x c15890063x = this;
                                    final C1567305y8 c1567305y8 = layerContext2;
                                    InterfaceC314220CDh interfaceC314220CDh = new InterfaceC314220CDh() { // from class: X.066N
                                        /* JADX WARN: Multi-variable type inference failed */
                                        @Override // X.InterfaceC314220CDh
                                        public final void LIZ(Widget selfWidget) {
                                            Intrinsics.checkNotNullParameter(selfWidget, "selfWidget");
                                            c15890063x.getClass();
                                            if (C0Q4F.LIZIZ() && (selfWidget instanceof C0C5K)) {
                                                if (Intrinsics.areEqual("fast_init_mode", str)) {
                                                    Room roomLJIJ2 = C1618306Fe.LJIJ(c1567305y8);
                                                    Intrinsics.checkNotNull(roomLJIJ2);
                                                    ((C0C5K) selfWidget).LJLJJI(roomLJIJ2);
                                                } else {
                                                    Room roomLJIJ3 = C1618306Fe.LJIJ(c1567305y8);
                                                    Intrinsics.checkNotNull(roomLJIJ3);
                                                    ((C0C5K) selfWidget).LJLLJ(roomLJIJ3);
                                                }
                                            }
                                        }
                                    };
                                    IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
                                    if (iInteractService2 != null && (videoTalkService = iInteractService2.getVideoTalkService()) != null) {
                                        interactAudienceAnchorWidget = videoTalkService.LJI(interfaceC314220CDh);
                                    }
                                    if (C066B.LIZ.getValue().booleanValue()) {
                                        interfaceC1554905w8LIZ.Uf0(R.id._4j1_res_0x7f0ac63c, interactAudienceAnchorWidget, false, z);
                                    } else {
                                        InterfaceC1554905w8 interfaceC1554905w8 = interfaceC1554905w8LIZ;
                                        boolean z2 = z;
                                        interfaceC1554905w8.Uf0(R.id._4j1_res_0x7f0ac63c, interactAudienceAnchorWidget, z2, z2);
                                    }
                                    C0Q4F.LJ("loadVideoTalkRoomGuestWidget", "call mWidgetManager.load finish.");
                                    return interactAudienceAnchorWidget;
                                }
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("isAsyncLoad = ");
                                sb2.append(z);
                                C0Q4F.LJ("loadVoiceChatRoomGuestContainerWidget", StringBuilderCache.release(sb2));
                                RadioStateCallback radioStateCallback = interfaceC1540405tnLIZIZ.getRadioStateCallback();
                                final C15890063x c15890063x2 = this;
                                final C1567305y8 c1567305y82 = layerContext2;
                                InterfaceC314220CDh interfaceC314220CDh2 = new InterfaceC314220CDh() { // from class: X.066M
                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // X.InterfaceC314220CDh
                                    public final void LIZ(Widget selfWidget) {
                                        Intrinsics.checkNotNullParameter(selfWidget, "selfWidget");
                                        c15890063x2.getClass();
                                        if (C0Q4F.LIZIZ() && (selfWidget instanceof C066P)) {
                                            if (Intrinsics.areEqual("fast_init_mode", str)) {
                                                Room roomLJIJ2 = C1618306Fe.LJIJ(c1567305y82);
                                                Intrinsics.checkNotNull(roomLJIJ2);
                                                ((C066P) selfWidget).LJLJJI(roomLJIJ2);
                                            } else {
                                                Room roomLJIJ3 = C1618306Fe.LJIJ(c1567305y82);
                                                Intrinsics.checkNotNull(roomLJIJ3);
                                                ((C066P) selfWidget).LJLLJ(roomLJIJ3);
                                            }
                                        }
                                    }
                                };
                                IInteractService iInteractService3 = (IInteractService) ServiceManager.getService(IInteractService.class);
                                if (iInteractService3 != null && (audioTalkService = iInteractService3.getAudioTalkService()) != null) {
                                    interactAudienceAnchorWidget = audioTalkService.createVoiceChatRoomGuestWidget(radioStateCallback, interfaceC314220CDh2);
                                }
                                InterfaceC1554905w8 interfaceC1554905w82 = interfaceC1554905w8LIZ;
                                boolean z3 = z;
                                interfaceC1554905w82.Uf0(R.id.r_w_res_0x7f0a78ea, interactAudienceAnchorWidget, z3, z3);
                                C0Q4F.LJ("loadVoiceChatRoomGuestContainerWidget", "call mWidgetManager.load finish.");
                                return interactAudienceAnchorWidget;
                            }
                            IInteractService iInteractService4 = (IInteractService) ServiceManager.getService(IInteractService.class);
                            if (iInteractService4 != null && iInteractService4.getInteractAudienceService() != null) {
                                interactAudienceAnchorWidget = new InteractAudienceGuestWidget();
                            }
                            interfaceC1554905w8LIZ.Uf0(R.id.r_w_res_0x7f0a78ea, interactAudienceAnchorWidget, zLIZ, zLIZ);
                            return interactAudienceAnchorWidget;
                        }
                        IInteractService iInteractService5 = (IInteractService) ServiceManager.getService(IInteractService.class);
                        if (iInteractService5 != null && iInteractService5.getInteractAudienceService() != null) {
                            interactAudienceAnchorWidget = new InteractAudienceAnchorWidget(liveVideoClientFactory, C0C58.LJIIL());
                        }
                        interfaceC1554905w8LIZ.Uf0(R.id.r_w_res_0x7f0a78ea, interactAudienceAnchorWidget, zLIZ, zLIZ);
                        return interactAudienceAnchorWidget;
                    }
                };
                IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                if (iInteractService != null) {
                    c061lCreateLinkMultiControlWidget = iInteractService.createLinkMultiControlWidget(c0c5x, viewGroup, Boolean.FALSE);
                    if (c061lCreateLinkMultiControlWidget != null && C0Q4F.LIZIZ()) {
                        c061lCreateLinkMultiControlWidget.Ig();
                    }
                }
            } else if (liveMode == LiveMode.THIRD_PARTY) {
                InterfaceC1558805wl interfaceC1558805wlOR2 = interfaceC1540405tnLIZIZ.oR();
                if (interfaceC1558805wlOR2 != null) {
                    rootView2 = interfaceC1558805wlOR2.getRootView();
                } else {
                    rootView2 = null;
                }
                if (rootView2 instanceof ViewGroup) {
                    viewGroup2 = (ViewGroup) rootView2;
                }
                final InterfaceC316240CLb liveVideoClientFactory2 = interfaceC1540405tnLIZIZ.getLiveVideoClientFactory();
                C0C5X c0c5x2 = new C0C5X() { // from class: X.0667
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
                        C0Q4F.LJ("unloadWidget", String.valueOf(widget));
                    }

                    @Override // X.C0C5X
                    public final Widget n(int i, String str) {
                        C0C3F videoTalkService;
                        boolean zLIZ = WidgetFrameworkOptHelper.LIZ();
                        Widget interactAudienceGuestWidget = null;
                        if (i != 1) {
                            if (i != 5) {
                                if (i == 9) {
                                    IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
                                    if (iInteractService2 != null && iInteractService2.getProfileCardOutService() != null) {
                                        interactAudienceGuestWidget = new C293010BTs();
                                    }
                                    interfaceC1554905w8LIZ.Uf0(R.id.s0e, interactAudienceGuestWidget, false, false);
                                }
                                return interactAudienceGuestWidget;
                            }
                            IInteractService iInteractService3 = (IInteractService) ServiceManager.getService(IInteractService.class);
                            if (iInteractService3 != null && (videoTalkService = iInteractService3.getVideoTalkService()) != null) {
                                interactAudienceGuestWidget = videoTalkService.LJI(new C066E());
                            }
                            if (C066B.LIZ.getValue().booleanValue()) {
                                interfaceC1554905w8LIZ.Uf0(R.id._4j1_res_0x7f0ac63c, interactAudienceGuestWidget, false, zLIZ);
                                return interactAudienceGuestWidget;
                            }
                            interfaceC1554905w8LIZ.Uf0(R.id._4j1_res_0x7f0ac63c, interactAudienceGuestWidget, zLIZ, zLIZ);
                            return interactAudienceGuestWidget;
                        }
                        IInteractService iInteractService4 = (IInteractService) ServiceManager.getService(IInteractService.class);
                        if (iInteractService4 != null && iInteractService4.getInteractAudienceService() != null) {
                            interactAudienceGuestWidget = new InteractAudienceGuestWidget();
                        }
                        interfaceC1554905w8LIZ.Uf0(R.id.r_w_res_0x7f0a78ea, interactAudienceGuestWidget, zLIZ, zLIZ);
                        return interactAudienceGuestWidget;
                    }
                };
                IService service = ServiceManager.getService(IInteractService.class);
                Intrinsics.checkNotNull(service);
                c061lCreateLinkMultiControlWidget = ((IInteractService) service).createLinkMultiControlWidget(c0c5x2, viewGroup2, Boolean.FALSE);
                if (c061lCreateLinkMultiControlWidget != null) {
                    c061lCreateLinkMultiControlWidget.Ig();
                }
            }
        }
        return c061lCreateLinkMultiControlWidget;
    }
}
