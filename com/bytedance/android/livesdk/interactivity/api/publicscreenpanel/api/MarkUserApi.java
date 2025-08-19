package com.bytedance.android.livesdk.interactivity.api.publicscreenpanel.api;

import X.C0BVU;
import X.C0BVV;
import X.C1430760nE7;
import X.C2443509b4;
import X.C2503909ko;
import X.C941030aUE;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;

/* loaded from: classes52.dex */
public interface MarkUserApi {
    public static final C0BVV LIZ = C0BVV.LIZ;

    @FormUrlEncoded
    @POST("/webcast/interaction/relation/")
    Observable<C941030aUE<C2443509b4>> getUserMarked(@Field("to_user_id") long j, @Field("to_user_open_id") String str, @Field(Scene.SCENE_SERVICE) String str2);

    @FormUrlEncoded
    @POST("/webcast/interaction/mark_user/")
    Observable<C1430760nE7<C2503909ko, C0BVU>> markUser(@Field("to_user_id") long j, @Field("to_user_open_id") String str, @Field("action_type") long j2);
}
