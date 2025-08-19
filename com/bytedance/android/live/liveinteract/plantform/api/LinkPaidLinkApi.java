package com.bytedance.android.live.liveinteract.plantform.api;

import X.C12M5;
import com.bytedance.android.live.liveinteract.plantform.model.PaidExplainCardInfoResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.IPaidInfoResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.IPlayModeInfoResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.UserPaidBenefitInfoResponse;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Single;

/* loaded from: classes51.dex */
public interface LinkPaidLinkApi {
    @GET("/webcast/linkmic_profit/get_paid_linkmic_explain_card_info/")
    Single<C12M5<PaidExplainCardInfoResponse>> getPaidExplainCardInfo(@Query("room_id") long j);

    @GET("/webcast/linkmic_profit/get_paid_info_before_apply/")
    Single<C12M5<IPaidInfoResponse>> getPaidInfoBeforeApply(@Query("room_id") long j);

    @GET("/webcast/linkmic_audience/get_play_mode_info/")
    Single<C12M5<IPlayModeInfoResponse>> getPlayModeInfo(@Query("room_id") long j, @Query("use_play_mode_info") boolean z);

    @GET("/webcast/linkmic_profit/get_user_paid_linkmic_benefit_info/")
    Single<C12M5<UserPaidBenefitInfoResponse>> getUserPaidBenefitInfo(@Query("room_id") long j);
}
