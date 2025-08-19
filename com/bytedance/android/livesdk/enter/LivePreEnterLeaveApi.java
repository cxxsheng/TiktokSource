package com.bytedance.android.livesdk.enter;

import X.C941030aUE;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;
import java.util.HashMap;

/* loaded from: classes51.dex */
public interface LivePreEnterLeaveApi {
    @FormUrlEncoded
    @PbRequest("room")
    @POST("/webcast/room/pre_enter/")
    Observable<C941030aUE<Object>> preEnterRoom(@Field("room_id") long j, @Field("hold_living_room") long j2, @Field("is_login") long j3, @Field("enter_from_uid_by_shared") long j4, @FieldMap HashMap<String, String> map);
}
