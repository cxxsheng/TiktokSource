package com.bytedance.android.livesdk.livead;

import X.C1461040o0x;
import X.C293360BVb;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;

/* loaded from: classes25.dex */
public interface ILiveAdApi {
    @GET
    Observable<C293360BVb> commitCardSwitch(@Url String str, @Query("sec_uid") String str2, @Query("room_id") String str3);

    @GET
    Observable<C1461040o0x> getCardCount(@Url String str, @Query("sec_uid") String str2, @Query("room_id") String str3);
}
