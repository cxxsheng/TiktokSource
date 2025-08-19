package com.bytedance.android.ec.core.report;

import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;

/* loaded from: classes51.dex */
public interface EventUploadApi {
    @FormUrlEncoded
    @POST("/aweme/v2/baselink/event_upload")
    Observable<Object> post(@Field(Scene.SCENE_SERVICE) String str, @Field("event_type") String str2, @Field("action") String str3, @Field("event_time") long j);
}
