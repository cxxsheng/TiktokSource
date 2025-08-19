package com.bytedance.android.livesdk.chatroom.vs_base.base.api;

import X.C941030aUE;
import com.bytedance.android.livesdkapi.roomplayer.PaidLivePingV2Response;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;
import kotlin.Deprecated;

/* loaded from: classes34.dex */
public interface ReplayPaidApi {
    @GET
    Observable<C941030aUE<PaidLivePingV2Response>> paidLivePing(@Url String str, @Query("id") String str2, @Query("id_type") String str3, @Query("ping_type") int i, @Query("timestamp") long j, @Query("paid_live_type") int i2, @Query("entity_id") long j2);

    @Deprecated(message = "path迁移至/webcast/paid_live/ping/")
    @GET
    Observable<C941030aUE<Object>> reportWatchTimestamp(@Url String str, @Query("id") String str2, @Query("id_type") String str3, @Query("ping_type") int i, @Query("timestamp") long j);
}
