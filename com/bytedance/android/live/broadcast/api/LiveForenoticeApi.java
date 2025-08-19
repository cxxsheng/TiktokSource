package com.bytedance.android.live.broadcast.api;

import X.C1445440nbn;
import X.C941030aUE;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes25.dex */
public interface LiveForenoticeApi {
    @POST("/webcast/anchor/scheduled_time/renewal/")
    Observable<C941030aUE<C1445440nbn>> updateSchedule(@Query("master_switch") boolean z, @Query("profile_switch") boolean z2, @Query("anchor_scheduled_time") String str, @Query("anchor_scheduled_days") int i, @Query("notice_switch") boolean z3);
}
