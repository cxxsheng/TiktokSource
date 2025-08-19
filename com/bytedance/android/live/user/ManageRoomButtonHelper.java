package com.bytedance.android.live.user;

import X.C04YF;
import X.C1635900sYz;
import X.C289910BHu;
import X.C941030aUE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1584170rDY;
import X.InterfaceC1635730sYi;
import Y.AConsumerS91S0100000_3;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.LiveRoomPermission;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS886S0100000_2;

/* loaded from: classes34.dex */
public final class ManageRoomButtonHelper {
    public static final ManageRoomButtonHelper LIZ = new ManageRoomButtonHelper();
    public static final Map<Integer, ToolbarButton> LIZIZ;

    static {
        LiveRoomPermission liveRoomPermission = LiveRoomPermission.LJII;
        LiveRoomPermission liveRoomPermission2 = LiveRoomPermission.LJII;
        LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(2, ToolbarButton.PROMPT), TuplesKt.to(Integer.valueOf(LiveRoomPermission.LJIILIIL.LIZ), ToolbarButton.WISH_LIST), TuplesKt.to(Integer.valueOf(LiveRoomPermission.LJIILJJIL.LIZ), ToolbarButton.VOTE));
    }

    public static void LIZ() {
        long id;
        InterfaceC1635730sYi interfaceC1635730sYiLJIIIIZZ;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCZ0;
        InterfaceC1162204Zt<Room> room;
        Room value;
        String idString = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUser().getIdString();
        MiddlewareRoomContext.y8.getClass();
        MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(0L, null);
        if (middlewareRoomContextLIZ != null && (room = middlewareRoomContextLIZ.getRoom()) != null && (value = room.getValue()) != null) {
            id = value.getId();
        } else {
            id = -1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(idString);
        sb.append(id);
        String strRelease = StringBuilderCache.release(sb);
        PluginProperty<Map<String, String>> pluginProperty = InterfaceC1584170rDY.LJII;
        Map<String, String> mapLIZ = pluginProperty.LIZ();
        if (mapLIZ == null) {
            mapLIZ = new HashMap<>();
        }
        mapLIZ.put(strRelease, "");
        C289910BHu.LJ(pluginProperty, mapLIZ);
        if (C1635900sYz.LJIIIIZZ() != null && (interfaceC1635730sYiLJIIIIZZ = C1635900sYz.LJIIIIZZ()) != null && (interfaceC1162204ZtCZ0 = interfaceC1635730sYiLJIIIIZZ.CZ0()) != null) {
            interfaceC1162204ZtCZ0.setValue(Boolean.FALSE);
        }
    }

    public static void LIZIZ() {
        Observable<C941030aUE<Room>> roomInfoByScene;
        MiddlewareRoomContext.y8.getClass();
        MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(0L, null);
        if (middlewareRoomContextLIZ == null) {
            return;
        }
        long id = middlewareRoomContextLIZ.getRoom().getValue().getId();
        IMiddlewareRoomService iMiddlewareRoomService = (IMiddlewareRoomService) ServiceManager.getService(IMiddlewareRoomService.class);
        if (iMiddlewareRoomService != null && (roomInfoByScene = iMiddlewareRoomService.getRoomInfoByScene(id, "admin_privilege")) != null) {
            roomInfoByScene.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS886S0100000_2(middlewareRoomContextLIZ, 58), 68), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(61), 68));
        }
    }

    public static void LIZJ(int i, List list, List list2) {
        if (i == LiveRoomPermission.LJIJJ.LIZ) {
            LiveRoomPermission liveRoomPermission = LiveRoomPermission.LJIILLIIL;
            list.remove(Integer.valueOf(liveRoomPermission.LIZ));
            list2.remove(liveRoomPermission);
            LiveRoomPermission liveRoomPermission2 = LiveRoomPermission.LJIJ;
            list.remove(Integer.valueOf(liveRoomPermission2.LIZ));
            list2.remove(liveRoomPermission2);
            LiveRoomPermission liveRoomPermission3 = LiveRoomPermission.LJIIZILJ;
            list.remove(Integer.valueOf(liveRoomPermission3.LIZ));
            list2.remove(liveRoomPermission3);
            LiveRoomPermission liveRoomPermission4 = LiveRoomPermission.LJIJI;
            list.remove(Integer.valueOf(liveRoomPermission4.LIZ));
            list2.remove(liveRoomPermission4);
        }
    }
}
