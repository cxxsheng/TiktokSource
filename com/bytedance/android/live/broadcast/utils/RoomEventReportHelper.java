package com.bytedance.android.live.broadcast.utils;

import X.C0AT7;
import X.C941030aUE;
import Y.AConsumerS94S0100000_6;
import com.bytedance.android.live.broadcast.api.CoreRoomApi;
import com.bytedance.android.live.core.log.ALogger;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS35S0100100_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class RoomEventReportHelper {
    public static long LIZ;
    public static final /* synthetic */ int LIZIZ = 0;

    public static Observable LIZ(int i, long j, int i2, String extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("item_type", String.valueOf(i)), TuplesKt.to("item_id", String.valueOf(j)), TuplesKt.to("event_scene_type", String.valueOf(i2)));
        int i3 = C0AT7.LIZ;
        Observable<C941030aUE<Object>> observableDoOnComplete = ((CoreRoomApi) LiveBroadcastBaseClient.LIZ(CoreRoomApi.class)).roomEventReport(i, j, i2, LIZ, extra).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).doOnNext(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(mapMutableMapOf, (Map<String, String>) jCurrentTimeMillis, 1), 15)).doOnError(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(mapMutableMapOf, (Map<String, String>) jCurrentTimeMillis, 2), 15)).doOnComplete(new Action() { // from class: X.0BqC
            @Override // io.reactivex.functions.Action
            public final void run() {
                ALogger.d("RoomEventReportHelper", "onComplete");
            }
        });
        Intrinsics.checkNotNull(observableDoOnComplete);
        return observableDoOnComplete;
    }
}
