package com.bytedance.android.livesdk.chatroom.vs.cache.historyprogress;

import X.C288400BBz;
import X.C941030aUE;
import Y.AConsumerS91S0100000_3;
import Y.AFunctionS439S0100000_3;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import io.reactivex.Observable;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;

/* loaded from: classes34.dex */
public final class VSVideoProgressUtil {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final Observable<Long> LIZ(long j) {
        Observable<C288400BBz<Episode>> observableDoOnError;
        Observable<C288400BBz<Episode>> progress = ((ProgressApi) LiveClient.get().getService(ProgressApi.class)).getProgress(Long.valueOf(j));
        if (progress != null && (observableDoOnError = progress.doOnError(new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(421), 675))) != null) {
            return observableDoOnError.map(new AFunctionS439S0100000_3((Function1) AFLambdaS358S0000000_6.get$arr$(CameraPositionSearchWaitTime.DEFAULT), 42));
        }
        return null;
    }

    public static void LIZIZ(long j, long j2) {
        Observable<C941030aUE<Object>> observableLeave = ((ProgressApi) LiveClient.get().getService(ProgressApi.class)).leave(Long.valueOf(j), Long.valueOf(j2 / 1000), new HashMap<>());
        if (observableLeave != null) {
            observableLeave.subscribe(new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(422), 675), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(423), 675));
        }
    }

    public static void LIZJ(long j, long j2) {
        Observable<C941030aUE<Object>> observablePing = ((ProgressApi) LiveClient.get().getService(ProgressApi.class)).ping(Long.valueOf(j), Long.valueOf(j2 / 1000), new HashMap<>());
        if (observablePing != null) {
            observablePing.subscribe(new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(424), 675), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(425), 675));
        }
    }
}
