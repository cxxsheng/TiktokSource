package com.bytedance.android.live.broadcast.com.bytedance.android.live.broadcast.api;

import X.AbstractC19783912Ly;
import X.C941030aUE;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes52.dex */
public interface CommonMultiCameraApi {
    @FormUrlEncoded
    @POST("/webcast/room/view/create/")
    Observable<C941030aUE<Object>> createView(@Field("room_id") Long l, @Field("entity_id") Long l2, @Field("view_entity_type") Integer num, @Field("biz_scene") Integer num2, @Field("stream_mode") Integer num3);

    @FormUrlEncoded
    @POST("/webcast/room/view/delete/")
    Observable<AbstractC19783912Ly> deleteView(@Field("room_id") Long l, @Field("view_id") String str, @Field("biz_scene") Integer num, @Field("target_view_id") Long l2);

    @FormUrlEncoded
    @POST("/webcast/room/view/switch/")
    Observable<AbstractC19783912Ly> switchView(@Field("room_id") Long l, @Field("origin_view_id") Long l2, @Field("target_view_id") Long l3, @Field("layout_config") String str, @Field("biz_scene") Integer num);
}
