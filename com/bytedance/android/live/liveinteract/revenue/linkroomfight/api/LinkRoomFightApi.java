package com.bytedance.android.live.liveinteract.revenue.linkroomfight.api;

import X.AbstractC19783912Ly;
import X.C12M5;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.IListRivalsSearchData;
import com.bytedance.android.livesdk.chatroom.model.interact.ListSearchHintData;
import com.bytedance.android.livesdk.chatroom.model.interact.SearchHintResponse;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.List;

/* loaded from: classes51.dex */
public interface LinkRoomFightApi {
    @GET("/webcast/linkmic_audience/cancel_invite_cross_room_link/")
    Single<AbstractC19783912Ly> cancelInvite(@Query("cross_type") int i, @Query("canceller_room_id") long j, @Query("cancellee_room_id") long j2);

    @GET("/webcast/linkmic_profit/room_battle_match_cancel_reserve/")
    Observable<C12M5<RoomBattleMatchCancelReserveResponse>> cancelRandomReserve(@Query("room_id") long j, @Query("match_type") int i);

    @GET("/webcast/linkmic_profit/create_room_battle/")
    Single<C12M5<LinkRoomFightCreateRoomBattleResult>> createRoomBattle(@Query("room_id") long j, @Query("start_type") int i);

    @GET("/webcast/linkmic_audience/invite_cross_room_link_list/")
    Single<C12M5<LinkRoomFightFetchListResult>> fetchList(@Query("invite_type") int i, @Query("room_id") long j);

    @GET("/webcast/linkmic_profit/finish_room_battle/")
    Single<C12M5<LinkRoomFightFinishRoomBattleResult>> finishRoomBattle(@Query("room_id") long j, @Query("finish_type") int i, @Query("finish_teamfight_reason") int i2);

    @GET("/webcast/linkmic_profit/list_room_battle_record/")
    Single<C12M5<LinkRoomFightRecordResult>> getLinkRoomFightRecord(@Query("offset") long j, @Query("count") long j2, @Query("room_id") long j3);

    @GET("/webcast/linkmic_profit/get_room_battle_match_info/")
    Observable<C12M5<GetRoomBattleMatchInfoResponse>> getRandomMatchInfo(@Query("room_id") long j, @Query("match_type") int i);

    @GET("/webcast/linkmic_audience/invite_cross_room_link/")
    Single<ExtraResponse<LinkRoomFightInviteResult, LinkRoomFightInviteResultExtra>> invite(@Query("inviter_room_id") long j, @Query("invitee_room_id") long j2, @Query("cross_type") int i, @Query("invite_source") int i2, @Query("invitee_status") int i3);

    @GET("/webcast/linkmic_profit/invite_room_battle/")
    Single<AbstractC19783912Ly> inviteRoomBattle(@Query("start_type") int i, @Query("inviter_room_id") long j, @Query("invitee_room_id") long j2);

    @GET("/webcast/linkmic_profit/room_battle_match/")
    Observable<C12M5<RoomBattleMatchResponse>> randomMatch(@Query("room_id") long j, @Query("status") int i, @Query("match_type") int i2);

    @GET("/webcast/linkmic_profit/room_battle_cancel_match/")
    Observable<C12M5<RoomBattleCancelMatchResponse>> randomMatchCancel(@Query("room_id") long j, @Query("match_type") int i);

    @GET("/webcast/linkmic_profit/room_battle_match_reserve/")
    Observable<C12M5<RoomBattleMatchReserveResponse>> randomReserve(@Query("room_id") long j, @Query("match_type") int i);

    @GET("/webcast/linkmic_audience/reply_cross_room_link/")
    Single<C12M5<LinkRoomFightReplyResult>> reply(@Query("reply_type") int i, @Query("cross_type") int i2, @Query("invitee_room_id") long j, @Query("inviter_room_id") long j2, @Query("auto_refuse_this_inviter") boolean z);

    @GET("/webcast/linkmic_profit/reply_room_battle/")
    Single<AbstractC19783912Ly> replyRoomBattle(@Query("reply_type") int i, @Query("start_type") int i2, @Query("invitee_room_id") long j, @Query("inviter_room_id") long j2, @Query("auto_refuse_this_inviter") boolean z);

    @GET("/webcast/linkmic/rivals/search/")
    Observable<C12M5<IListRivalsSearchData>> searchRivals(@Query("query_word") String str, @Query("offset") int i, @Query("count") int i2, @Query("search_id") String str2, @Query("activity_name") String str3, @Query("search_scene") int i3, @Query("anchor_id") long j, @Query("anchor_openid") String str4);

    @GET("https://i.snssdk.com/api/suggest_words/")
    Observable<SearchHintResponse<List<ListSearchHintData>, Extra>> searchRivalsHint(@Query("pd") String str, @Query("business_id") long j, @Query("query") String str2);

    @GET("/webcast/linkmic_audience/select_guests/")
    Single<C12M5<LinkRoomFightSelectGuestsResult>> selectGuests(@Query("cross_type") int i, @Query("select_type") int i2, @Query("user_ids") String str, @Query("open_ids") String str2, @Query("to_scene") int i3, @Query("to_ui_layout") int i4, @Query("room_id") long j);

    @GET("/webcast/linkmic_profit/update_room_battle_settings/")
    Observable<AbstractC19783912Ly> updateRoomBattleSettings(@Query("room_id") long j, @Query(MiPushMessage.KEY_CONTENT) String str);
}
