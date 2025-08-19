package com.bytedance.android.live.liveinteract.plantform.api;

import X.C12M5;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.model.PlayModeAnnounceResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.IFinishTeamFightInfoResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.IPlayModeInfoResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.IStartTeamFightInfoResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.ITeamFightInfoResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.IUpdateTeamfightTeamResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.ReadPlayModeAnnounceResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.TeamFightConfig;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Single;

/* loaded from: classes51.dex */
public interface LinkProfitApi {
    @GET("/webcast/linkmic_profit/create_teamfight/")
    Single<C12M5<ITeamFightInfoResponse>> createTeamFight(@Query("room_id") long j, @Query("duration") long j2, @Query("option") int i, @Query("need_switch_scene") boolean z, @Query("select_user_ids") String str);

    @GET("/webcast/linkmic_profit/get_teamfight_conf/")
    Single<C12M5<TeamFightConfig>> fetchTeamFightConfig();

    @GET("/webcast/linkmic_profit/get_teamfight_conf/")
    Single<C12M5<TeamFightConfig>> fetchTeamFightConfig(@Query("type") int i);

    @GET("/webcast/linkmic_profit/finish_teamfight/")
    Single<C12M5<IFinishTeamFightInfoResponse>> finishTeamFight(@Query("room_id") long j, @Query(MiPushCommandMessage.KEY_REASON) int i, @Query("teamfight_id") long j2, @Query("need_switch_scene") boolean z);

    @GET("/webcast/linkmic_profit/get_play_mode_announce/")
    Single<C12M5<PlayModeAnnounceResponse>> getPlayModeAnnounce(@Query("play_mode") long j, @Query("room_id") long j2);

    @GET("/webcast/linkmic_audience/get_play_mode_info/")
    Single<C12M5<IPlayModeInfoResponse>> getPlayModeInfo(@Query("room_id") long j, @Query("use_play_mode_info") boolean z);

    @GET("/webcast/linkmic_profit/read_play_mode_announce/")
    Single<C12M5<ReadPlayModeAnnounceResponse>> readPlayModeAnnounce(@Query("room_id") long j, @Query("announce_ids") String str);

    @GET("/webcast/linkmic_profit/start_teamfight/")
    Single<C12M5<IStartTeamFightInfoResponse>> startTeamFight(@Query("room_id") long j, @Query("duration") int i);

    @GET("/webcast/linkmic_profit/update_team_battle_team/")
    Single<C12M5<IUpdateTeamfightTeamResponse>> updateTeamFightPlayerTeam(@Query("room_id") long j, @Query("teamfight_id") long j2, @Query("update_type") int i, @Query("guest_id") long j3, @Query("guest_open_id") String str, @Query("position") long j4, @Query("target_team") int i2);
}
