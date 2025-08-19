package com.bytedance.android.livesdk.chatroom.replay.paid.api;

import X.C12M5;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes51.dex */
public interface ReplayPaidTicketApi {
    @GET("/webcast/paid_live/ticket/public/")
    Observable<C12M5<PublicPaidLiveTicketResponseData>> paidLiveTicketPublic(@Query("ticket_id") String str);
}
