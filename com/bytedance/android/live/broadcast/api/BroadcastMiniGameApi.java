package com.bytedance.android.live.broadcast.api;

import X.C12M5;
import X.C941030aUE;
import com.bytedance.android.live.broadcast.api.model.LatestBanRecord;
import com.bytedance.android.live.broadcast.api.model.RealNameVerifyStatus;
import com.bytedance.android.live.broadcast.api.model.RoomStatusResponse;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.HashMap;

/* loaded from: classes25.dex */
public interface BroadcastMiniGameApi {
    @FormUrlEncoded
    @POST("/webcast/gamelive/room/create/")
    Observable<C12M5<Room>> createMiniGameRoom(@FieldMap HashMap<String, String> map);

    @GET("/webcast/certification/get_certification_status/")
    Observable<C941030aUE<RealNameVerifyStatus>> getCertificationStatus();

    @GET("/webcast/review/get_latest_ban_record/")
    Single<C12M5<LatestBanRecord>> getLatestBanRecord(@Query("ban_type") long j);

    @GET("/webcast/gamelive/room/stats/")
    Observable<C12M5<RoomStatusResponse>> getRoomStatus(@Query("user_id") String str, @Query("room_id") long j);

    @FormUrlEncoded
    @POST("/webcast/certification/id_card_verify/")
    Observable<C941030aUE<Void>> idCardVerify(@Field("enter_from") String str);
}
