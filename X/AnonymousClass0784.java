package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.interactivity.api.IRoomChannelService;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.CompositeDisposable;

/* renamed from: X.0784, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0784 {
    public RoomContext LIZ;
    public DataCenter LIZIZ;
    public InterfaceC1579000r5D LIZJ;
    public CompositeDisposable LIZLLL;

    public final void LIZIZ() {
        RoomContext roomContext;
        InterfaceC1579000r5D interfaceC1579000r5D;
        C078W c078wCreateChatChannelLandscapeToolbarBehavior;
        DataCenter dataCenter = this.LIZIZ;
        if (dataCenter == null || (roomContext = this.LIZ) == null || (interfaceC1579000r5D = this.LIZJ) == null) {
            return;
        }
        IRoomChannelService iRoomChannelService = (IRoomChannelService) ServiceManager.getService(IRoomChannelService.class);
        if (iRoomChannelService != null) {
            c078wCreateChatChannelLandscapeToolbarBehavior = iRoomChannelService.createChatChannelLandscapeToolbarBehavior(roomContext, dataCenter, interfaceC1579000r5D);
        } else {
            c078wCreateChatChannelLandscapeToolbarBehavior = null;
        }
        C1673506aA.LIZLLL().LIZIZ(ToolbarButton.CHAT_CHANNEL_LANDSCAPE.extended(), c078wCreateChatChannelLandscapeToolbarBehavior);
    }

    public final boolean LIZJ() {
        C1579190r5W config;
        C1579190r5W config2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJJJJZI;
        RoomContext roomContext = this.LIZ;
        if (roomContext != null && (interfaceC1162204ZtLJJJJZI = roomContext.LJJJJZI()) != null && interfaceC1162204ZtLJJJJZI.getValue().booleanValue()) {
            return false;
        }
        InterfaceC1579000r5D interfaceC1579000r5D = this.LIZJ;
        if (interfaceC1579000r5D != null && (config2 = interfaceC1579000r5D.getConfig()) != null && config2.LIZIZ) {
            return true;
        }
        InterfaceC1579000r5D interfaceC1579000r5D2 = this.LIZJ;
        if (interfaceC1579000r5D2 != null && (config = interfaceC1579000r5D2.getConfig()) != null && config.LIZJ) {
            return true;
        }
        return false;
    }

    public final C18570078z LIZ(boolean z) {
        InterfaceC1579000r5D interfaceC1579000r5D;
        DataCenter dataCenter;
        RoomContext roomContext = this.LIZ;
        if (roomContext == null || (interfaceC1579000r5D = this.LIZJ) == null || (dataCenter = this.LIZIZ) == null || ChatChannelUtils.LJIIJ(roomContext)) {
            return null;
        }
        return new C18570078z(dataCenter, roomContext, interfaceC1579000r5D, z);
    }
}
