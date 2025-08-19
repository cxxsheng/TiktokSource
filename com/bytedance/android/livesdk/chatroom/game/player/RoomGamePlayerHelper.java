package com.bytedance.android.livesdk.chatroom.game.player;

import X.C1634230sWI;
import X.C1637570sbg;
import X.C1713006gX;
import X.C1786406sN;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1419010mvA;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.message.model.PullStreamChangeMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS6S0300100_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* loaded from: classes34.dex */
public final class RoomGamePlayerHelper {
    public static final void LIZIZ(long j, PullStreamChangeMessage pullStreamChangeMessage, LifecycleOwner lifecycleOwner, DataCenter dataCenter) {
        C1713006gX.LIZLLL().getClass();
        Observable<C941030aUE<Room>> roomInfoByScene = ((RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class)).getRoomInfoByScene(j, pullStreamChangeMessage.getScene());
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        ((InterfaceC918970Zue) roomInfoByScene.compose(new C945080aal()).as(C1634230sWI.LJFF(lifecycleOwner))).LIZJ(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(dataCenter, pullStreamChangeMessage, 29), 111), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(157), 111));
    }

    @JvmStatic
    public static final void LIZ(long j, PullStreamChangeMessage message, LifecycleOwner lifecycle, DataCenter dataCenter) {
        long jNextLong;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handlePullStreamChangeMessage: ");
        sb.append(message);
        ALogger.i("RoomGamePlayerHelper", StringBuilderCache.release(sb));
        String scene = message.getScene();
        if (scene != null && scene.length() != 0 && dataCenter != null) {
            C1786406sN c1786406sN = C1786406sN.LIZ;
            if (c1786406sN.getValue().LIZIZ()) {
                Long lValueOf = Long.valueOf(message.LJIILJJIL());
                if (lValueOf.longValue() > 0) {
                    jNextLong = Random.Default.nextLong(lValueOf.longValue());
                } else {
                    jNextLong = 0;
                }
                long jLIZ = jNextLong + c1786406sN.getValue().LIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("requestStreamChange final delayTime: ");
                sb2.append(jLIZ);
                ALogger.i("RoomGamePlayerHelper", StringBuilderCache.release(sb2));
                if (jLIZ > 0) {
                    ((InterfaceC1419010mvA) Single.timer(jLIZ, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(lifecycle))).LIZJ(new AConsumerS91S0100000_3((Function1) new ALambdaS6S0300100_3(j, message, lifecycle, dataCenter, 1), 111), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(156), 111));
                } else {
                    LIZIZ(j, message, lifecycle, dataCenter);
                }
            }
        }
    }
}
