package com.bytedance.android.live.liveinteract.linkpanel.api;

import X.AbstractC19783912Ly;
import X.C0A92;
import X.C0AIM;
import X.C12M5;
import X.C941030aUE;
import com.bytedance.android.live.liveinteract.linkpanel.model.InteractiveScreenCastCloseResponse;
import com.bytedance.android.live.liveinteract.linkpanel.model.InteractiveScreenCastOpenResponse;
import com.bytedance.android.live.liveinteract.linkpanel.model.InviteFriendsBody;
import com.bytedance.android.live.liveinteract.plantform.model.IInviteSearchData;
import com.bytedance.android.live.liveinteract.plantform.model.IListPairUsersData;
import com.bytedance.android.live.liveinteract.plantform.model.IListSearchData;
import com.bytedance.android.live.liveinteract.plantform.model.IUpdatePairUserData;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListResponse;
import com.bytedance.android.live.liveinteract.plantform.model.NewPlayerInfoListData;
import com.bytedance.android.live.liveinteract.plantform.model.PlayerInfoListData;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.android.livesdk.chatroom.model.PrepareInviteResponse;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.Single;

/* loaded from: classes52.dex */
public interface LinkAnchorApi {
    @GET("/webcast/linkmic_profit/close_paid_linkmic_guide/")
    Single<AbstractC19783912Ly> closePaidLinkGuide(@Query("room_id") long j);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/list/")
    Single<C12M5<PlayerInfoListData>> getAllList(@Query("room_id") long j, @Query("anchor_open_id") String str, @Query("anchor_id") long j2, @Query("link_status") int i, @Query("link_type") int i2, @Query("enable_pagination") boolean z);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/list/")
    Single<C12M5<PlayerInfoListData>> getAllList(@Query("room_id") long j, @Query("anchor_open_id") String str, @Query("anchor_id") long j2, @Query("link_status") int i, @Query("link_type") int i2, @Query("enable_pagination") boolean z, @Query("request_source") String str2);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/list_friends/")
    Observable<C12M5<C0A92>> getAnchorFriends(@Query("count") long j);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/invite_list/")
    Single<C12M5<PlayerInfoListData>> getInviteList(@Query("room_id") long j, @Query("type") int i);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/invite_list/")
    Single<C12M5<PlayerInfoListData>> getInviteList(@Query("room_id") long j, @Query("type") int i, @Query("count") long j2);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/list/v2/")
    Single<C12M5<NewPlayerInfoListData>> getLinkListV2(@Query("room_id") long j, @Query("anchor_id") long j2, @Query("anchor_open_id") String str);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/list/v2/")
    Single<C12M5<NewPlayerInfoListData>> getLinkListV2(@Query("room_id") long j, @Query("anchor_id") long j2, @Query("anchor_open_id") String str, @Query("need_follow_info") boolean z, @Query("is_ochannel_room") boolean z2);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/list/v2/")
    Single<C12M5<NewPlayerInfoListData>> getLinkListV2(@Query("room_id") long j, @Query("anchor_id") long j2, @Query("need_follow_info") boolean z);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/waiting_list/")
    Single<C12M5<IWaitingListResponse>> getLinkWaitingList(@Query("room_id") long j, @Query("count") long j2, @Query("cursor") String str);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/waiting_list/")
    Single<C12M5<IWaitingListResponse>> getLinkWaitingList(@Query("room_id") long j, @Query("count") long j2, @Query("cursor") String str, @Query("type") int i, @Query("source") int i2);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/list/")
    Single<C12M5<PlayerInfoListData>> getPageList(@Query("room_id") long j, @Query("anchor_id") long j2, @Query("anchor_open_id") String str, @Query("link_status") int i, @Query("link_type") int i2, @Query("count") long j3, @Query("enable_pagination") boolean z, @Query(MiPushMessage.KEY_EXTRA) String str2, @Query("modify_time_after_in_nano") long j4, @Query("cursor") String str3, @Query("request_source") String str4);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/list_pair_users/")
    Single<C12M5<IListPairUsersData>> getPairUserList(@Query("room_id") long j);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/invite_friend/")
    Single<C12M5<InviteFriendsBody>> inviteFriends(@Query("room_id") long j, @Query("to_user_id_list") String str, @Query("is_quick_invite") int i, @Query("msg_board_item_id") long j2);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/open_pair/")
    Single<AbstractC19783912Ly> openPair(@Query("room_id") long j, @Query("guest_id") long j2, @Query("guest_open_id") String str, @Query("investor_id") long j3, @Query("investor_open_id") String str2);

    @GET("/webcast/linkmic_audience/prepare_apply_permit/")
    Observable<AbstractC19783912Ly> permitPreApply(@Query("room_id") long j, @Query("to_user_id") long j2, @Query("to_open_id") String str);

    @GET("/webcast/linkmic_audience/prepare_invite")
    Observable<C12M5<PrepareInviteResponse>> prepareInvite(@Query("room_id") long j, @Query("to_user_id") long j2, @Query("to_open_id") String str, @Query("source") String str2);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/invite_search/")
    Single<C12M5<IInviteSearchData>> searchInvite(@Query("room_id") long j, @Query("query_word") String str);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/call_to_linkmic/")
    Single<C12M5<C0AIM>> sendLinkCall(@Query("room_id") long j);

    @GET("/webcast/linkmic_profit/interactive_screen_cast_open/")
    Single<C941030aUE<InteractiveScreenCastOpenResponse>> startLinkCast(@Query("room_id") long j, @Query("item_app_id") String str, @Query("item_type") int i, @Query("anchor_push_profile") int i2);

    @GET("/webcast/linkmic_profit/interactive_screen_cast_close/")
    Single<C941030aUE<InteractiveScreenCastCloseResponse>> stopLinkCast(@Query("room_id") long j, @Query("item_app_id") String str, @Query("item_type") int i);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/update_pair_user/")
    Single<C12M5<IUpdatePairUserData>> updatePairUser(@Query("room_id") long j, @Query("guest_id") long j2, @Query("guest_open_id") String str, @Query("investor_id") long j3, @Query("investor_open_id") String str2);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/user_search/")
    Single<C12M5<IListSearchData>> userSearch(@Query("room_id") long j, @Query("query_word") String str, @Query("page") int i);
}
