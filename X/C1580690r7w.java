package X;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.fifa.core.IChannelLinkService;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.ChannelLinkStateEvent;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.ChatChannelLinkStateController;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils;
import com.bytedance.android.livesdkapi.depend.model.live.roomchannel.RoomChannelRtcExtInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r7w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1580690r7w extends ViewModel implements InterfaceC1580870r8E, InterfaceC1580770r84 {
    public final Context a;
    public final RoomContext b;
    public final PropertyOwner<AbstractC1443570nYm<Object>> c;

    @Override // X.InterfaceC1580870r8E
    public final PropertyOwner Xk() {
        PropertyOwner<AbstractC1443570nYm<Object>> propertyOwner = this.c;
        propertyOwner.getClass();
        return propertyOwner;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        InterfaceC1702406ep<ChatChannelLinkStateController> interfaceC1702406epQg0;
        ChatChannelLinkStateController value;
        InterfaceC1580710r7y interfaceC1580710r7yLIZ = C1578490r4O.LIZ(this.b);
        if (interfaceC1580710r7yLIZ != null && (interfaceC1702406epQg0 = interfaceC1580710r7yLIZ.qg0()) != null && (value = interfaceC1702406epQg0.getValue()) != null) {
            value.d.remove(this);
        }
    }

    @Override // X.InterfaceC1580870r8E
    public final Object KX0(long j) {
        IChannelLinkService iChannelLinkService;
        Object objLIZIZ = C1579790r6U.LIZIZ(this.c.c);
        if (objLIZIZ == null || !(objLIZIZ instanceof IChannelLinkService) || (iChannelLinkService = (IChannelLinkService) objLIZIZ) == null || iChannelLinkService.LJII() != j) {
            return null;
        }
        return objLIZIZ;
    }

    public C1580690r7w(RoomContext roomContext, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        this.a = context;
        this.b = roomContext;
        this.c = new PropertyOwner<>(C1443580nYn.LIZ);
        roomContext.Sl1().LIZ(new ALambdaS916S0100000_32(this, 554));
    }

    @Override // X.InterfaceC1580770r84
    public final void Kt(long j, ChannelLinkStateEvent event) {
        IChannelLinkService iChannelLinkService;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event != ChannelLinkStateEvent.SwitchToOtherTab && event != ChannelLinkStateEvent.SwitchToPublic) {
            Object objLIZIZ = C1579790r6U.LIZIZ(this.c.c);
            if ((objLIZIZ instanceof IChannelLinkService) && (iChannelLinkService = (IChannelLinkService) objLIZIZ) != null) {
                iChannelLinkService.LJJI("onPause");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LinkService[");
            sb.append(j);
            sb.append("]: enterBackground");
            C1578850r4y.LIZIZ(StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1580770r84
    public final void sW(long j, ChannelLinkStateEvent event) {
        IChannelLinkService iChannelLinkService;
        Intrinsics.checkNotNullParameter(event, "event");
        Object objLIZIZ = C1579790r6U.LIZIZ(this.c.c);
        if ((objLIZIZ instanceof IChannelLinkService) && (iChannelLinkService = (IChannelLinkService) objLIZIZ) != null) {
            iChannelLinkService.LJIJJLI("onResume");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkService[");
        sb.append(j);
        sb.append("]: enterForeground");
        C1578850r4y.LIZIZ(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1580770r84
    public final void Dd0(long j, ChannelLinkStateEvent event) {
        InterfaceC1579180r5V interfaceC1579180r5VPB;
        RoomChannelRtcExtInfo roomChannelRtcExtInfo;
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC1579000r5D interfaceC1579000r5DLIZIZ = ChatChannelUtils.LIZIZ(this.b);
        if (interfaceC1579000r5DLIZIZ == null || (interfaceC1579180r5VPB = interfaceC1579000r5DLIZIZ.PB(j)) == null || (roomChannelRtcExtInfo = (RoomChannelRtcExtInfo) C1579790r6U.LIZIZ((AbstractC1443570nYm) interfaceC1579180r5VPB.getRtcInfo().c)) == null) {
            return;
        }
        IChannelLinkService iChannelLinkServiceCreateChannelLinkService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).createChannelLinkService();
        iChannelLinkServiceCreateChannelLinkService.LJIIIIZZ(this.a, interfaceC1579000r5DLIZIZ, interfaceC1579180r5VPB, roomChannelRtcExtInfo);
        PropertyOwner<AbstractC1443570nYm<Object>> propertyOwner = this.c;
        Intrinsics.checkNotNull(iChannelLinkServiceCreateChannelLinkService);
        propertyOwner.LIZJ(new C1579780r6T(iChannelLinkServiceCreateChannelLinkService));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkService[");
        sb.append(j);
        sb.append("]: init");
        C1578850r4y.LIZIZ(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1580770r84
    public final void x31(long j, ChannelLinkStateEvent event) {
        IChannelLinkService.ReleaseReason releaseReason;
        IChannelLinkService iChannelLinkService;
        Intrinsics.checkNotNullParameter(event, "event");
        int i = C1580700r7x.LIZ[event.ordinal()];
        if (i != 1) {
            if (i != 2) {
                releaseReason = IChannelLinkService.ReleaseReason.Normal;
            } else {
                releaseReason = IChannelLinkService.ReleaseReason.RoomEnd;
            }
        } else {
            releaseReason = IChannelLinkService.ReleaseReason.AudioSwitchClose;
        }
        Object objLIZIZ = C1579790r6U.LIZIZ(this.c.c);
        if ((objLIZIZ instanceof IChannelLinkService) && (iChannelLinkService = (IChannelLinkService) objLIZIZ) != null) {
            iChannelLinkService.LJIJI(releaseReason);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkService[");
        sb.append(j);
        sb.append("]: release");
        C1578850r4y.LIZIZ(StringBuilderCache.release(sb));
        this.c.LIZJ(C1443580nYn.LIZ);
    }
}
