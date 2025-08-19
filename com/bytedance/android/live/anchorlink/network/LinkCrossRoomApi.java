package com.bytedance.android.live.anchorlink.network;

import X.AbstractC19783912Ly;
import X.C0AMM;
import X.C0ARH;
import X.C0ARV;
import X.C1430760nE7;
import X.C2572309vq;
import X.C941030aUE;
import com.bytedance.android.live.anchorlink.network.model.MultiChannelData;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.Map;

/* loaded from: classes39.dex */
public interface LinkCrossRoomApi {
    @PbRequest("multi_link")
    @GET("/webcast/linkmic/get_settings/")
    Single<C941030aUE<C0ARH>> getAnchorLinkSetting(@Query("room_id") long j, @Query("sec_user_id") String str);

    @PbRequest("multi_link")
    @GET("/webcast/linkmic/get_cross_room_rtc_info/")
    Observable<C941030aUE<MultiChannelData>> getCrossRoomRtcInfo(@Query("channel_id") long j, @Query("room_id") long j2, @Query("request_source") int i);

    @PbRequest("pk_or_multi")
    @GET("/webcast/linkmic/list/")
    Single<C941030aUE<C2572309vq>> getLinkAnchorList(@Query("channel_id") long j, @Query("link_status") long j2, @Query("offset") long j3, @Query("count") long j4, @Query(Scene.SCENE_SERVICE) int i, @Query("use_local_cache") boolean z, @Query("request_source") String str, @Query("room_id") long j5);

    @GET("/webcast/linkmic/silence/")
    Single<AbstractC19783912Ly> mute(@Query("room_id") long j, @Query(Scene.SCENE_SERVICE) int i, @Query("to_user_id") long j2, @Query("channel_id") long j3);

    @GET("/webcast/linkmic/silence/")
    Single<AbstractC19783912Ly> mute(@Query("room_id") long j, @Query(Scene.SCENE_SERVICE) int i, @Query("to_user_id") long j2, @Query("channel_id") long j3, @Query("to_room_id") long j4, @Query("silence_action") int i2);

    @PbRequest("multi_link")
    @GET("/webcast/linkmic/rivals/")
    Observable<C1430760nE7<C0ARV, C0AMM>> rivalsList(@Query("rivals_type") int i, @Query("use_last_recommend_result") boolean z);

    @GET("/webcast/linkmic/send_signal/")
    Observable<AbstractC19783912Ly> sendSignalV3(@Query("channel_id") long j, @Query(MiPushMessage.KEY_CONTENT) String str, @Query("to_user_ids") long[] jArr, @Query(Scene.SCENE_SERVICE) int i);

    @PbRequest("multi_link")
    @GET("/webcast/linkmic/update_anchor_layout/")
    Single<AbstractC19783912Ly> updateAnchorLayout(@Query("update_anchor_layout_type") int i, @Query("room_id") long j, @Query("channel_id") long j2, @Query("to_user_id") long j3);

    @GET("/webcast/linkmic/update_settings/")
    Single<C941030aUE<Void>> updateAnchorLinkSetting(@Query("room_id") long j, @Query("sec_user_id") String str, @Query("effective_field") int i, @QueryMap Map<String, Object> map);

    @GET("/webcast/linkmic/update_cross_room_info/")
    Single<AbstractC19783912Ly> updateCrossRoomInfo(@Query("channel_id") long j, @Query("room_id") long j2, @Query("to_room_id") long j3, @Query(Scene.SCENE_SERVICE) int i, @Query("effective_fields") String str, @Query("room_linker_silence_status") int i2, @Query("room_linker_is_background") int i3);

    @PbRequest("multi_link")
    @GET("/webcast/linkmic/update_linkmic_config/")
    Single<AbstractC19783912Ly> updateLinkMicConfig(@Query("channel_id") long j, @Query("room_id") long j2, @Query("effective_fields") String str, @Query("forbid_invite_by_general") boolean z, @Query("forbid_apply_from_other") boolean z2);
}
