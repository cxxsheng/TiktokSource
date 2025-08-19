package X;

import android.view.View;
import com.bytedance.android.live.core.performance.fwatchdog.WidgetFrameworkOptHelper;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorWidget;
import com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceGuestWidget;
import com.bytedance.android.live.liveinteract.videotalk.MultiLinkVideoTalkRoomGuestWidget;
import com.bytedance.android.live.ui.BaseLiveBackground;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.AudiencePortraitInteractionFragment;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0665, reason: invalid class name */
/* loaded from: classes34.dex */
public class AnonymousClass0665 implements C0C5X {
    public final /* synthetic */ boolean LIZ;
    public final /* synthetic */ IRoom LIZIZ;
    public final /* synthetic */ AudiencePortraitInteractionFragment LIZJ;

    @Override // X.C0C5X
    public final View LJJIJIIJIL() {
        InterfaceC1574005zD interfaceC1574005zD = this.LIZJ.mRadioWidget;
        if (interfaceC1574005zD != null) {
            return interfaceC1574005zD.LJJIJIIJIL();
        }
        return null;
    }

    @Override // X.C0C5X
    public final View LLILL() {
        InterfaceC1574005zD interfaceC1574005zD = this.LIZJ.mRadioWidget;
        if (interfaceC1574005zD != null) {
            return interfaceC1574005zD.LLILL();
        }
        return null;
    }

    @Override // X.C0C5X
    public final BaseLiveBackground m() {
        InterfaceC1574005zD interfaceC1574005zD = this.LIZJ.mRadioWidget;
        if (interfaceC1574005zD != null) {
            return interfaceC1574005zD.fi();
        }
        return null;
    }

    @Override // X.C0C5X
    public final void LLILLIZIL(Widget widget) {
        this.LIZJ.mWidgetManager.unload(widget);
        C0Q4F.LJ("unloadWidget", String.valueOf(widget));
    }

    @Override // X.C0C5X
    public final Widget n(int i, final String str) {
        boolean zLIZ = WidgetFrameworkOptHelper.LIZ();
        DataCenter dataCenter = this.LIZJ.dataCenter;
        if (C0Q6W.LJIIJ() != 0 && C1157704Ya.LIZ(dataCenter)) {
            C0Q6W.LJIIJ();
        }
        DataCenter dataCenter2 = this.LIZJ.dataCenter;
        if (C0Q6W.LJIIJ() != 0 && C1157704Ya.LIZ(dataCenter2)) {
            C0Q6W.LJIIJ();
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 5) {
                        if (i != 9) {
                            return null;
                        }
                        ((IInteractService) ServiceManager.getService(IInteractService.class)).getProfileCardOutService().getClass();
                        C293010BTs c293010BTs = new C293010BTs();
                        this.LIZJ.mWidgetManager.load(R.id.s0e, (Widget) c293010BTs, false);
                        return c293010BTs;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("isAsyncLoad = ");
                    sb.append(this.LIZ);
                    sb.append(", source = ");
                    sb.append(str);
                    C0Q4F.LJ("loadVideoTalkRoomGuestWidget", StringBuilderCache.release(sb));
                    MultiLinkVideoTalkRoomGuestWidget multiLinkVideoTalkRoomGuestWidgetLJI = ((IInteractService) ServiceManager.getService(IInteractService.class)).getVideoTalkService().LJI(new InterfaceC314220CDh() { // from class: X.066O
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // X.InterfaceC314220CDh
                        public final void LIZ(Widget widget) {
                            if (C0Q4F.LIZIZ() && (widget instanceof C0C5K)) {
                                if ("fast_init_mode".equals(str)) {
                                    ((C0C5K) widget).LJLJJI(this.LIZIZ.LIZIZ);
                                } else {
                                    ((C0C5K) widget).LJLLJ(this.LIZIZ.LIZIZ);
                                }
                            }
                        }
                    });
                    if (C066B.LIZ.getValue().booleanValue()) {
                        this.LIZJ.mWidgetManager.AV(R.id._4j1_res_0x7f0ac63c, multiLinkVideoTalkRoomGuestWidgetLJI, false, this.LIZ);
                    } else {
                        RecyclableWidgetManager recyclableWidgetManager = this.LIZJ.mWidgetManager;
                        boolean z = this.LIZ;
                        recyclableWidgetManager.AV(R.id._4j1_res_0x7f0ac63c, multiLinkVideoTalkRoomGuestWidgetLJI, z, z);
                    }
                    C0Q4F.LJ("loadVideoTalkRoomGuestWidget", "call mWidgetManager.load finish.");
                    return multiLinkVideoTalkRoomGuestWidgetLJI;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("isAsyncLoad = ");
                sb2.append(this.LIZ);
                C0Q4F.LJ("loadVoiceChatRoomGuestContainerWidget", StringBuilderCache.release(sb2));
                C0C8F c0c8fCreateVoiceChatRoomGuestWidget = ((IInteractService) ServiceManager.getService(IInteractService.class)).getAudioTalkService().createVoiceChatRoomGuestWidget(this.LIZJ.getRadioStateCallback(), new InterfaceC314220CDh() { // from class: X.066L
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.InterfaceC314220CDh
                    public final void LIZ(Widget widget) {
                        if (C0Q4F.LIZIZ() && (widget instanceof C066P)) {
                            if ("fast_init_mode".equals(str)) {
                                ((C066P) widget).LJLJJI(this.LIZIZ.LIZIZ);
                            } else {
                                ((C066P) widget).LJLLJ(this.LIZIZ.LIZIZ);
                            }
                        }
                    }
                });
                RecyclableWidgetManager recyclableWidgetManager2 = this.LIZJ.mWidgetManager;
                boolean z2 = this.LIZ;
                recyclableWidgetManager2.AV(R.id.r_w_res_0x7f0a78ea, c0c8fCreateVoiceChatRoomGuestWidget, z2, z2);
                C0Q4F.LJ("loadVoiceChatRoomGuestContainerWidget", "call mWidgetManager.load finish.");
                return c0c8fCreateVoiceChatRoomGuestWidget;
            }
            ((IInteractService) ServiceManager.getService(IInteractService.class)).getInteractAudienceService().getClass();
            InteractAudienceGuestWidget interactAudienceGuestWidget = new InteractAudienceGuestWidget();
            this.LIZJ.mWidgetManager.AV(R.id.r_w_res_0x7f0a78ea, interactAudienceGuestWidget, zLIZ, zLIZ);
            return interactAudienceGuestWidget;
        }
        InterfaceC271210AdI interactAudienceService = ((IInteractService) ServiceManager.getService(IInteractService.class)).getInteractAudienceService();
        InterfaceC316240CLb interfaceC316240CLb = this.LIZJ.mVideoClientFactory;
        interactAudienceService.getClass();
        InteractAudienceAnchorWidget interactAudienceAnchorWidget = new InteractAudienceAnchorWidget(interfaceC316240CLb, C0C58.LJIIL());
        this.LIZJ.mWidgetManager.AV(R.id.r_w_res_0x7f0a78ea, interactAudienceAnchorWidget, zLIZ, zLIZ);
        return interactAudienceAnchorWidget;
    }

    public AnonymousClass0665(AudiencePortraitInteractionFragment audiencePortraitInteractionFragment, boolean z, IRoom iRoom) {
        this.LIZJ = audiencePortraitInteractionFragment;
        this.LIZ = z;
        this.LIZIZ = iRoom;
    }
}
