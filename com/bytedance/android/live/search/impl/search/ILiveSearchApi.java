package com.bytedance.android.live.search.impl.search;

import X.C0BB2;
import X.C0BBN;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;

/* loaded from: classes52.dex */
public interface ILiveSearchApi {
    @GET
    Observable<C0BB2> getSugList(@Url String str, @Query("keyword") String str2, @Query("source") String str3);

    @GET
    Observable<C0BBN> searchLiveList(@Url String str, @Query("offset") long j, @Query("keyword") String str2, @Query("count") int i, @Query("search_source") String str3, @Query("search_channel") String str4, @Query("search_id") String str5, @Query("need_personal_recommend") String str6, @Query("bcm_chain") String str7);
}
