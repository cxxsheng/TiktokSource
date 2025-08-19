package X;

import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.interact_tools.IInteractToolsRetrofitApi;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n3W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1424190n3W {
    public static void LIZ(String pluginId) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        Intrinsics.checkNotNullParameter(pluginId, "pluginId");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            ((IInteractToolsRetrofitApi) LiveClient.get().getService(IInteractToolsRetrofitApi.class)).reportHistory(pluginId, value.getRoomId(), 2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(285), 481), new AConsumerS117S0100000_30((Function1) AFLambdaS356S0000000_4.get$arr$(82), 481));
        }
    }

    public static void LIZIZ(String pluginId) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        Intrinsics.checkNotNullParameter(pluginId, "pluginId");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            ((IInteractToolsRetrofitApi) LiveClient.get().getService(IInteractToolsRetrofitApi.class)).stopTask(pluginId, value.getRoomId(), "", 2, Boolean.FALSE).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(286), 481), new AConsumerS117S0100000_30((Function1) AFLambdaS356S0000000_4.get$arr$(83), 481));
        }
    }
}
