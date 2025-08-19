package com.bytedance.android.live.livepkaudience.base;

import X.C0A62;
import X.C0BXV;
import X.C12M5;
import X.C941030aUE;
import com.bytedance.android.live.liveinteract.plantform.model.IListSearchData;
import com.bytedance.android.live.liveinteract.plantform.model.PlayerInfoListData;
import com.bytedance.android.live.liveinteract.plantform.model.WaitingListResponse;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import io.reactivex.Single;

/* loaded from: classes52.dex */
public interface PkAudienceApi {
    @GET("/webcast/linkmic_audience/list_friends/")
    Observable<C941030aUE<C0BXV>> getAnchorFriends(@Query("count") long j);

    @GET("/webcast/linkmic_audience/invite_list/")
    Single<C941030aUE<PlayerInfoListData>> getInviteList(@Query("room_id") long j, @Query("type") int i, @Query("kicked_users_unique_id") String str);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/waiting_list/")
    Single<C12M5<WaitingListResponse>> getLinkWaitingList(@Query("room_id") long j, @Query("count") long j2, @Query("cursor") String str);

    @GET("/webcast/linkmic_audience/waiting_list/")
    Single<C941030aUE<WaitingListResponse>> getLinkWaitingList(@Query("room_id") long j, @Query("count") long j2, @Query("cursor") String str, @Query("type") int i, @Query("source") int i2);

    @GET("/webcast/linkmic_audience/invite_friend/")
    Single<C941030aUE<C0A62>> inviteFriends(@Query("room_id") long j, @Query("to_user_id_list") String str, @Query("is_quick_invite") int i, @Query("msg_board_item_id") long j2);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/user_search/")
    Single<C12M5<IListSearchData>> userSearch(@Query("room_id") long j, @Query("query_word") String str, @Query("page") int i);
}
