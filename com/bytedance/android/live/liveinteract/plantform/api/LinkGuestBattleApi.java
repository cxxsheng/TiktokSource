package com.bytedance.android.live.liveinteract.plantform.api;

import X.C12M5;
import com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleConfig;
import com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfoResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleUpdateSettingResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.IPlayModeInfoResponse;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Single;

/* loaded from: classes51.dex */
public interface LinkGuestBattleApi {
    @GET("/webcast/linkmic_audience/get_guest_battle_conf/")
    Single<C12M5<IGuestBattleConfig>> fetchGuestBattleConfig(@Query("room_id") long j);

    @GET("/webcast/linkmic_audience/finish_guest_battle/")
    Single<C12M5<IGuestBattleInfoResponse>> finishBattle(@Query("room_id") long j, @Query(MiPushCommandMessage.KEY_REASON) int i);

    @GET("/webcast/linkmic_audience/get_play_mode_info/")
    Single<C12M5<IPlayModeInfoResponse>> getPlayModeInfo(@Query("room_id") long j, @Query("use_play_mode_info") boolean z);

    @GET("/webcast/linkmic_audience/open_guest_battle/")
    Single<C12M5<IGuestBattleInfoResponse>> openBattle(@Query("room_id") long j, @Query("duration") int i, @Query("is_anchor_involved") boolean z, @Query("loser_num") long j2, @Query("score_type") int i2);

    @GET("/webcast/linkmic_audience/open_guest_battle/")
    Single<C12M5<IGuestBattleInfoResponse>> openBattle(@Query("room_id") long j, @Query("duration") int i, @Query("is_anchor_involved") boolean z, @Query("loser_num") long j2, @Query("score_type") int i2, @Query("ui_type") long j3);

    @GET("/webcast/linkmic_audience/pause_guest_battle/")
    Single<C12M5<IGuestBattleInfoResponse>> pauseBattle(@Query("room_id") long j);

    @GET("/webcast/linkmic_audience/resume_guest_battle/")
    Single<C12M5<IGuestBattleInfoResponse>> resumeBattle(@Query("room_id") long j, @Query("remain_duration") int i);

    @GET("/webcast/linkmic_profit/update_guest_battle_settings/")
    Single<C12M5<IGuestBattleUpdateSettingResponse>> updateGuestBattleSettings(@Query("room_id") long j, @Query("config_content") String str, @Query("update_fields") String str2);
}
