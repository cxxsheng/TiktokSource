package com.bytedance.android.livesdk.business.stateservice.api;

import X.C941030aUE;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes25.dex */
public interface GamePromoteServiceApi {
    @FormUrlEncoded
    @PbRequest("room")
    @POST("/webcast/gamecp/anchor/set_room_status/")
    Observable<C941030aUE<Object>> setRoomStatus(@Field("room_id") String str, @Field("set_type") String str2);
}
