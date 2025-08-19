package com.bytedance.android.live.broadcast.api;

import X.C0QAI;
import X.C0QAO;
import X.C941030aUE;
import com.bytedance.android.livesdkapi.depend.model.live.audio.GetLatestBGResponse;
import com.bytedance.android.livesdkapi.depend.model.live.audio.UploadBackgroundResponse;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;

/* loaded from: classes8.dex */
public interface VoiceLiveThemeApi {
    @POST("/webcast/room/bg_add/")
    Observable<C941030aUE<UploadBackgroundResponse>> addUgcBgTheme(@Query("room_id") long j, @Query("img_uri") String str, @Query("file_format") String str2, @Query("show_area") String str3, @Query("bg_type") int i);

    @GET("/webcast/room/audio/bg_delete/")
    Observable<C941030aUE<Object>> deleteTheme(@Query("room_id") long j, @Query("image_uri") String str, @Query("bg_type") int i);

    @GET("/webcast/room/audio/bg/")
    Observable<C941030aUE<C0QAO>> fetchOneKeyVoiceLiveThemeList(@Query("bg_type") int i, @Query("room_id") long j, @Query("image_type") int i2);

    @GET("/webcast/room/audio/bg/")
    Observable<C941030aUE<C0QAO>> fetchVoiceLiveThemeList(@Query("bg_type") int i);

    @GET("/webcast/room/audio/bg/")
    Observable<C941030aUE<C0QAO>> fetchVoiceLiveThemeList(@Query("bg_type") int i, @Query("room_id") long j);

    @GET("/webcast/room/audio/bg/")
    Observable<C941030aUE<C0QAO>> fetchVoiceLiveThemeList(@Query("bg_type") int i, @Query("room_id") long j, @Query("image_type") String str, @Query("play_mode") long j2);

    @GET("/webcast/room/latest_bg/")
    Observable<C941030aUE<GetLatestBGResponse>> getLatestOfficeBg(@Query("bg_type") int i);

    @GET("/webcast/room/audio/bg_set/")
    Observable<C941030aUE<Object>> selectTheme(@Query("room_id") long j, @Query("image_uri") String str, @Query("image_type") int i, @Query("bg_type") int i2);

    @POST("/webcast/room/audio/bg_upload/")
    Observable<C941030aUE<UploadBackgroundResponse>> uploadBackgroundImg(@Query("room_id") long j, @Body TypedOutput typedOutput);

    @POST("/webcast/image/upload/")
    Observable<C941030aUE<C0QAI>> uploadFile(@Query(Scene.SCENE_SERVICE) String str, @Body TypedOutput typedOutput);
}
