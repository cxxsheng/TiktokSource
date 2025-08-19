package com.bytedance.android.live.broadcast.stream;

import X.C04YG;
import X.InterfaceC1162204Zt;
import X.InterfaceC1439670nSU;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.broadcast.api.InteractToolsRetrofitApi;
import com.bytedance.android.live.broadcast.utils.LiveBroadcastBaseClient;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class InteractiveToolsController {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(170));

    public final void LIZ(String effectID, InterfaceC1439670nSU calllBack) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        Intrinsics.checkNotNullParameter(effectID, "effectID");
        Intrinsics.checkNotNullParameter(calllBack, "calllBack");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            ((CompositeDisposable) this.LIZ.getValue()).add(((InteractToolsRetrofitApi) LiveBroadcastBaseClient.LIZ(InteractToolsRetrofitApi.class)).checkPluginPermission(effectID, value.getRoomId(), 2, false, true).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(calllBack, 254), 152), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(calllBack, 255), 152)));
        }
    }
}
