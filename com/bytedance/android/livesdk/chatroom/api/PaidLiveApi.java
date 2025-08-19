package com.bytedance.android.livesdk.chatroom.api;

import X.C941030aUE;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes51.dex */
public interface PaidLiveApi {
    @GET("/webcast/paid_live/ticket_binding/")
    Observable<C941030aUE<TicketData>> bindTicket(@Query("room_id") long j, @Query("ticket_id") long j2, @Query("binding_status") int i);
}
