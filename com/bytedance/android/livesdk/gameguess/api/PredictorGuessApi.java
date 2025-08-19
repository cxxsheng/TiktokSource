package com.bytedance.android.livesdk.gameguess.api;

import X.C12M5;
import X.C2516809mt;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes34.dex */
public interface PredictorGuessApi {
    public static final Integer LIZ = 0;
    public static final Integer LIZIZ = 1;

    @FormUrlEncoded
    @POST("/webcast/quiz/game_room/")
    Observable<C12M5<C2516809mt>> requestIsGameRoomByMergeTag(@Field("room_id") String str, @Field("is_anchor") boolean z, @Field("enter_from") Integer num);
}
