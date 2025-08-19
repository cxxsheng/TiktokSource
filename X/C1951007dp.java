package X;

import android.os.Bundle;
import com.bytedance.android.live.room.IExternalFunctionInjector;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.live.room.IMiddlewareMicRoomService;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.chatroom.room.LiveRoomCacheManager;
import com.bytedance.android.livesdk.live.provider.EntryInfoContainer;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomController;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07dp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1951007dp implements InterfaceC18422073h, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC18422073h
    public final void LIZJ() {
        InterfaceC1154804Wx interfaceC1154804WxRoomCacheManager;
        IMiddlewareRoomService iMiddlewareRoomService = (IMiddlewareRoomService) ServiceManager.getService(IRoomService.class);
        if (iMiddlewareRoomService != null && (interfaceC1154804WxRoomCacheManager = iMiddlewareRoomService.roomCacheManager()) != null) {
            ((LiveRoomCacheManager) interfaceC1154804WxRoomCacheManager).LIZ();
        }
    }

    @Override // X.InterfaceC18422073h
    public final IRoom LJII() {
        ILiveRoomService iLiveRoomService = (ILiveRoomService) ServiceManager.getService(IRoomService.class);
        if (iLiveRoomService != null) {
            return iLiveRoomService.getCurrentRoom();
        }
        return null;
    }

    @Override // X.InterfaceC18422073h
    public final Bundle LIZ(Bundle bundle) {
        if (bundle != null) {
            return RoomBundleUtilsKt.getEnterLiveExtra(bundle);
        }
        return null;
    }

    @Override // X.InterfaceC18422073h
    public final void LJFF(String str) {
        C273120AgN c273120AgN;
        if (str != null) {
            c273120AgN = new C273120AgN(str);
        } else {
            c273120AgN = null;
        }
        EntryInfoContainer.setEntryInfo(c273120AgN);
    }

    @Override // X.InterfaceC18422073h
    public final boolean isMicRoom(IRoom room) {
        Intrinsics.checkNotNullParameter(room, "room");
        IMiddlewareMicRoomService iMiddlewareMicRoomService = (IMiddlewareMicRoomService) ServiceManager.getService(IMicRoomService.class);
        if (iMiddlewareMicRoomService != null && iMiddlewareMicRoomService.isMicRoom(room)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC18422073h
    public final boolean LIZLLL(Bundle bundle, DataCenter dataCenter) {
        return C278480Ap1.LIZIZ(bundle);
    }

    @Override // X.InterfaceC18422073h
    public final ILiveRoomController LIZIZ(int i, long j) {
        IExternalFunctionInjector iExternalFunctionInjector = (IExternalFunctionInjector) ServiceManager.getService(IExternalFunctionInjector.class);
        if (iExternalFunctionInjector != null) {
            return iExternalFunctionInjector.getLiveRoomController(j, i);
        }
        return null;
    }
}
