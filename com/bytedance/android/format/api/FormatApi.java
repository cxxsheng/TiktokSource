package com.bytedance.android.format.api;

import X.AbstractC19783912Ly;
import X.C0MAO;
import X.C12M5;
import X.C1918550zus;
import X.C1919110zvm;
import X.C2271241DoN;
import X.C2271251DoO;
import X.C2271261DoP;
import X.C2278181DzZ;
import X.C928530aA4;
import com.bytedance.android.format.model.AiPlayGenerateRequest;
import com.bytedance.android.format.model.CommodityData;
import com.bytedance.android.format.model.FormatLivePlayInfo;
import com.bytedance.android.format.model.FormatLiveRoom;
import com.bytedance.android.format.model.GetAiPlayImageGenerateResultResponse;
import com.bytedance.android.format.model.GetFormatProfileDataResponse;
import com.bytedance.android.format.model.GetLiveRoomDataResponse;
import com.bytedance.android.format.model.GetSongListResultResponse;
import com.bytedance.android.format.model.PublishInteractPlayResponse;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Observable;

/* loaded from: classes46.dex */
public interface FormatApi {
    @FormUrlEncoded
    @POST("/webcast/format/avatar_live/clear_chat_history")
    Observable<AbstractC19783912Ly> clearFormatLiveChatHistory(@Field("play_id") String str);

    @FormUrlEncoded
    @POST("/webcast/format/avatar_live/click_red_dot")
    Observable<C12M5<AbstractC19783912Ly>> clickRedDot(@Field("red_dot_type") String str);

    @FormUrlEncoded
    @POST("/webcast/format/avatar_live/delete_card")
    Observable<C12M5<AbstractC19783912Ly>> deleteFeedCard(@Field("room_id") String str, @Field("interactive_room_mode") int i, @Field("play_id") String str2, @Field(MiPushCommandMessage.KEY_REASON) String str3);

    @FormUrlEncoded
    @POST("/api/avatar/interactive/delete_interact_play")
    Observable<AbstractC19783912Ly> deleteInteractProduct(@Field("avatar_uid") long j, @Field("avatar_cid") long j2, @Field("play_id") String str);

    @POST("/webcast/format/avatar_live/enter")
    Observable<C12M5<FormatLiveRoom>> enterLiveFormat(@Body C2271241DoN c2271241DoN);

    @FormUrlEncoded
    @POST("/api/avatar/interactive/ai_play_image_generate")
    Observable<C12M5<Object>> generateAIPlayImage(@Field("avatar_uid") String str, @Field("avatar_cid") String str2, @Field("play_id") String str3, @Field("task_type") int i);

    @GET("/api/avatar/interactive/get_ai_play_image_generate_result")
    Observable<C12M5<GetAiPlayImageGenerateResultResponse>> getAiPlayImageGenerateResult(@Query("avatar_uid") String str, @Query("avatar_cid") String str2, @Query("play_id") String str3, @Query("task_type") int i);

    @GET("/api/avatar/interactive/get_ai_play_generate_result")
    Observable<C12M5<C0MAO>> getAiProductGenerationResult(@Query("task_type") int i, @Query("play_id") String str);

    @FormUrlEncoded
    @POST("/webcast/format/get_im_bot_id_by_format_id")
    Observable<C12M5<C1918550zus>> getBotId(@Field("format_id") long j);

    @FormUrlEncoded
    @POST("/webcast/format/window/product")
    Observable<C12M5<CommodityData>> getCommodity(@Field("author_id") long j, @Field("product_id") long j2, @Field("is_avatar_live") int i, @Field("task_type") int i2);

    @FormUrlEncoded
    @POST("/webcast/format/get_format_id_by_im_bot_id")
    Observable<C12M5<C1919110zvm>> getFormatId(@Field("im_bot_id") long j);

    @POST("/webcast/format/avatar_live/get_play_detail")
    Observable<C12M5<FormatLivePlayInfo>> getFormatLiveDetailInfo(@Body C2271251DoO c2271251DoO);

    @POST("/webcast/format/avatar_live/get_live_room_data")
    Observable<C12M5<GetLiveRoomDataResponse>> getFormatLiveRoomData(@Body C928530aA4 c928530aA4);

    @FormUrlEncoded
    @POST("/webcast/format/profile")
    Observable<C12M5<GetFormatProfileDataResponse>> getProfileData(@Field("avatar_uid") long j, @Field("avatar_cid") long j2);

    @GET("/api/avatar/interactive/get_play_candidate_songs")
    Observable<C12M5<GetSongListResultResponse>> getSongListResult(@Query("avatar_uid") String str, @Query("avatar_cid") String str2, @Query("play_id") String str3, @Query("task_type") int i);

    @FormUrlEncoded
    @POST("/webcast/format/avatar_live/leave")
    Observable<C12M5<AbstractC19783912Ly>> leaveLiveFormat(@Field("room_id") String str, @Field("interactive_room_mode") int i);

    @POST("/api/avatar/interactive/publish_interact_play")
    Observable<C12M5<PublishInteractPlayResponse>> publishInteractPlay(@Body C2271261DoP c2271261DoP);

    @POST("/webcast/format/avatar_live/resume")
    Observable<C12M5<FormatLiveRoom>> resumeLiveFormat(@Body C2271241DoN c2271241DoN);

    @POST("/api/avatar/interactive/ai_play_generate")
    Observable<C12M5<C2278181DzZ>> startAiProductGeneration(@Body AiPlayGenerateRequest aiPlayGenerateRequest);
}
