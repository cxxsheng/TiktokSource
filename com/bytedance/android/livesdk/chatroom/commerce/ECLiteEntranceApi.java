package com.bytedance.android.livesdk.chatroom.commerce;

import X.C1775406qb;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.QueryMap;
import io.reactivex.Observable;
import java.util.HashMap;

/* loaded from: classes34.dex */
public interface ECLiteEntranceApi {
    @GET("https://lianmengapi.snssdk.com/live/promotions/")
    Observable<C1775406qb> fetchPromotions(@QueryMap HashMap<String, String> map);
}
