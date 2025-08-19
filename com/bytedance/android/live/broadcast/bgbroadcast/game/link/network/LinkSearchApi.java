package com.bytedance.android.live.broadcast.bgbroadcast.game.link.network;

import X.C12M5;
import com.bytedance.android.livesdk.chatroom.model.interact.ListRivalsSearchData;
import com.bytedance.android.livesdk.chatroom.model.interact.ListSearchHintData;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes51.dex */
public interface LinkSearchApi {
    @GET("/webcast/linkmic/rivals/search/")
    Observable<C12M5<ListRivalsSearchData>> searchRivals(@Query("query_word") String str, @Query("offset") int i, @Query("count") int i2, @Query("search_id") String str2, @Query("activityName") String str3, @Query("search_scene") int i3);

    @GET("https://i.snssdk.com/api/suggest_words/")
    Observable<C12M5<List<ListSearchHintData>>> searchRivalsHint(@Query("pd") String str, @Query("business_id") long j, @Query("query") String str2);
}
