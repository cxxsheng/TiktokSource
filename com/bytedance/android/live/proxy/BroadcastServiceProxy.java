package com.bytedance.android.live.proxy;

import X.C1449260nhx;
import X.C1566205xx;
import X.C954780aqP;
import X.InterfaceC954770aqO;
import Y.AFunctionS463S0100000_30;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.UpdateRoomInfoApi;
import com.bytedance.android.live.broadcastgame.api.InteractGameContext;
import com.bytedance.android.live.network.LiveClient;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class BroadcastServiceProxy extends C1449260nhx<IBroadcastService> implements InterfaceC954770aqO {
    public BroadcastServiceProxy() {
        super(C1566205xx.LIZ.LIZIZ(IBroadcastService.class));
    }

    @Override // X.InterfaceC954770aqO
    public final boolean isPlayingGame() {
        InteractGameContext.o.getClass();
        return InteractGameContext.Companion.LIZLLL();
    }

    @Override // X.InterfaceC954770aqO
    public final boolean isUserInAnchorLink(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        IBroadcastService iBroadcastService = (IBroadcastService) this.LIZ;
        if (iBroadcastService != null) {
            return iBroadcastService.isUserInAnchorLink(uid);
        }
        return false;
    }

    @Override // X.InterfaceC954770aqO
    public final Observable<C954780aqP> LJ(long j, long j2) {
        Observable map = ((UpdateRoomInfoApi) LiveClient.get().getService(UpdateRoomInfoApi.class)).updateRoomInfo(j, j2).map(new AFunctionS463S0100000_30((Function1) AFLambdaS380S0000000_22.get$arr$(57), 36));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }
}
