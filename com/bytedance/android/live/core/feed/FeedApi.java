package com.bytedance.android.live.core.feed;

import X.C0AN5;
import X.C1430760nE7;
import X.C288390BBy;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes52.dex */
public interface FeedApi {
    @PbRequest("feed")
    @GET
    Observable<C288390BBy<FeedItem, FeedExtra>> drawerFeed(@Url String str, @Query("max_time") long j, @Query("enter_source") String str2, @QueryMap Map<String, Object> map);

    @PbRequest("feed")
    @GET("/webcast/feed/")
    Observable<C288390BBy<FeedItem, FeedExtra>> feed(@Query("is_draw") int i, @Query("need_map") long j, @Query("source_key") String str, @Query("user_id") String str2, @Query("toplist_impr_gids") String str3, @Query("enter_source") String str4, @Query("enter_from_merge") String str5, @Query("enter_method") String str6);

    @PbRequest("feed")
    @GET("/webcast/feed/")
    Observable<C288390BBy<FeedItem, FeedExtra>> feed(@Query("is_draw") long j, @Query("draw_room_id") long j2, @Query("max_time") long j3, @Query("need_map") long j4, @Query("source_key") String str, @Query("action_type") String str2, @Query("enter_source") String str3, @Query("aggregate_banner_id") long j5, @Query("inner_from_drawer") long j6, @Query("similar_room_id") long j7, @Query("with_aggregate_column") boolean z);

    @PbRequest("feed")
    @GET("/webcast/feed/")
    Observable<C288390BBy<FeedItem, FeedExtra>> feed(@Query("custom_count") long j, @Query("max_time") long j2, @Query("need_map") long j3, @Query("source_key") String str, @Query("enter_source") String str2);

    @PbRequest("feed")
    @GET("/webcast/feed/")
    Observable<C288390BBy<FeedItem, FeedExtra>> feed(@Query("max_time") long j, @Query("need_map") long j2, @Query("source_key") String str, @Query("enter_source") String str2);

    @PbRequest("feed")
    @GET
    Observable<C288390BBy<FeedItem, FeedExtra>> feed(@Url String str, @Query("max_time") long j, @Query("req_from") String str2, @Query("is_draw") long j2, @Query("draw_room_id") long j3, @Query("draw_room_owner_id") String str3, @Query("episode_id") long j4, @Query("enter_source") String str4, @Query("offset") long j5, @Query("offset_type") int i, @Query("episode_id_list") String str5, @Query("inner_outer_same") boolean z);

    @PbRequest("feed")
    @GET
    Observable<C288390BBy<FeedItem, FeedExtra>> feed(@Url String str, @Query("max_time") long j, @Query("req_from") String str2, @Query("is_draw") long j2, @Query("draw_room_id") long j3, @Query("draw_room_owner_id") String str3, @Query("enter_source") String str4);

    @PbRequest("feed")
    @GET
    Observable<C288390BBy<FeedItem, FeedExtra>> feed(@Url String str, @Query("max_time") long j, @Query("req_from") String str2, @Query("is_draw") long j2, @Query("draw_room_id") long j3, @Query("draw_room_owner_id") String str3, @Query("enter_source") String str4, @Query("exempt_impression_gid_list") String str5, @QueryMap Map<String, Object> map);

    @PbRequest("feed")
    @GET
    Observable<C288390BBy<FeedItem, FeedExtra>> feed(@Url String str, @Query("max_time") long j, @Query("req_from") String str2, @Query("is_draw") long j2, @Query("draw_room_id") long j3, @Query("draw_room_owner_id") String str3, @Query("enter_source") String str4, @Query("exempt_impression_gid_list") String str5, @QueryMap Map<String, Object> map, @Query("follow_group_id") long j4, @Query("follow_group_type") long j5, @Query("real_time_feature_sequence") String str6, @Query("recent_skip_live_info_sequence") String str7, @Query("toplist_impr_gids") String str8, @Header("x-retry-type") String str9, @Header("W-Ab-Cut-key") String str10);

    @PbRequest("feed")
    @GET
    Observable<C288390BBy<FeedItem, FeedExtra>> feed(@Url String str, @Query("max_time") long j, @Query("req_from") String str2, @Query("enter_source") String str3, @QueryMap Map<String, Object> map);

    @PbRequest("feed")
    @GET
    Observable<C288390BBy<FeedItem, FeedExtra>> feed(@Url String str, @Query("max_time") long j, @Query("enter_source") String str2, @QueryMap Map<String, Object> map);

    @PbRequest("feed")
    @GET("/webcast/feed/cache/")
    Observable<C288390BBy<FeedItem, FeedExtra>> feed(@Query("source_key") String str, @Query("enter_source") String str2, @Query("need_map") long j, @Query("is_draw") int i, @Query("draw_room_id") long j2, @Query("req_type") long j3, @Query("action_type") String str3);

    @FormUrlEncoded
    @PbRequest("feed")
    @POST
    Observable<C288390BBy<FeedItem, FeedExtra>> feedPost(@Url String str, @Query("max_time") long j, @Query("req_from") String str2, @Query("is_draw") long j2, @Query("draw_room_id") long j3, @Query("draw_room_owner_id") String str3, @Query("enter_source") String str4, @Query("exempt_impression_gid_list") String str5, @QueryMap Map<String, Object> map, @Query("follow_group_id") long j4, @Query("follow_group_type") long j5, @Field("real_time_feature_sequence") String str6, @Field("recent_skip_live_info_sequence") String str7, @Header("x-retry-type") String str8, @Header("live-multi-path") String str9, @Header("live-api-priority") String str10, @Header("W-Ab-Cut-key") String str11);

    @GET("/webcast/openapi/ranklist/hot/")
    Observable<C1430760nE7<C0AN5, FeedExtra>> hotRank();
}
