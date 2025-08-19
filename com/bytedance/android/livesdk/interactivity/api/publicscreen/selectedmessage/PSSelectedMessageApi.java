package com.bytedance.android.livesdk.interactivity.api.publicscreen.selectedmessage;

import X.C1743306lQ;
import X.C941030aUE;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;

/* loaded from: classes34.dex */
public interface PSSelectedMessageApi {
    public static final C1743306lQ LIZ = C1743306lQ.LIZ;

    @FormUrlEncoded
    @POST("/webcast/interaction/set_featured_public_screen_setting/")
    Observable<C941030aUE<Object>> sendShowStatusChange(@Field("room_id") long j, @Field(Scene.SCENE_SERVICE) String str, @Field("featured_public_screen_status") long j2);
}
