package com.bytedance.android.gamecp.business.instantplay.api;

import X.AbstractC19782212Lh;
import X.C09YC;
import com.bytedance.android.gamecp.business.api.response.TeamPlayConfigResponse;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes35.dex */
public interface InstantApi {
    @FormUrlEncoded
    @POST("/webcast/gameplay/link/interaction_play/config")
    Observable<AbstractC19782212Lh<C09YC>> getInteractionConfig(@Field("play_id") String str);

    @GET("/webcast/gameplay/link/team_play/config")
    Observable<AbstractC19782212Lh<TeamPlayConfigResponse>> getTeamPlayConfig(@Query("play_id") String str);

    @FormUrlEncoded
    @POST("/webcast/gameplay/link/interaction_play/report_enter_game")
    Observable<AbstractC19782212Lh<Object>> reportInteractionPlayEnterGame(@Field("play_id") String str, @Field("room_id") String str2, @Field("enter_type") int i, @Field("scheme") String str3, @Field("scheme_launch_status") int i2, @Field("enter_from") String str4, @Field("enter_method") String str5);

    @FormUrlEncoded
    @POST("/webcast/gameplay/link/team_play/report_enter_game")
    Observable<AbstractC19782212Lh<Object>> reportTeamPlayEnterGame(@Field("play_id") String str, @Field("room_id") String str2, @Field("enter_type") int i, @Field("scheme") String str3, @Field("scheme_launch_status") int i2, @Field("enter_from") String str4, @Field("enter_method") String str5);
}
