package com.bytedance.android.live.broadcast.api;

import X.C12M5;
import X.C1463560o51;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes25.dex */
public interface PushBetterCdnApi {
    @FormUrlEncoded
    @POST("/webcast/room/push_stream/speed_test/")
    Observable<C12M5<C1463560o51>> getPushStreamSpeedTestResult(@Field("preview_resolutionkey") String str, @Field("speed_test_info") String str2, @Field("live_room_mode") long j, @Field("speed_test_scene") String str3);
}
