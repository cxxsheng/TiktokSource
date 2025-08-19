package com.bytedance.android.livesdk.interactivity.like;

import X.C261730A7k;
import X.C261750A7m;
import X.C941030aUE;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import io.reactivex.Observable;

/* loaded from: classes34.dex */
public interface DiggApi {
    @FormUrlEncoded
    @POST("/webcast/room/like/")
    Observable<C941030aUE<C261750A7m>> digg(@Field("room_id") long j, @Field("count") int i, @Field("camera_group_id") long j2, @Field(Scene.SCENE_SERVICE) String str, @Field("linkmic_guest_like_user_id") String str2, @Field("like_to_item_id") String str3);

    @PbRequest(UGCMonitor.EVENT_COMMENT)
    @GET("/webcast/room/like/icon/")
    Observable<C941030aUE<C261730A7k>> getIcons(@Query("room_id") long j);
}
