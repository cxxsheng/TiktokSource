package com.bytedance.android.live.api;

import X.C941030aUE;
import com.bytedance.android.livesdkapi.depend.model.match.CollectionResponseData;
import com.bytedance.android.livesdkapi.depend.model.match.CollectionResponseDataSingle;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes27.dex */
public interface MatchShareApi {
    @FormUrlEncoded
    @POST("/webcast/show/episode/match/collection/get/")
    Observable<C941030aUE<CollectionResponseDataSingle>> getCollectionDataByCollectionId(@Field("collection_id") String str, @Field("episode_id") String str2);

    @FormUrlEncoded
    @POST("/webcast/show/episode/match/collection/list/")
    Observable<C941030aUE<CollectionResponseData>> getCollectionList(@Field("room_id") String str, @Field("episode_id") String str2);
}
