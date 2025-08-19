package com.bytedance.android.livesdk.ktvimpl.base.api;

import X.C12M5;
import com.bytedance.android.live.ktv.common.model.api.GetSungSongListResponse;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes51.dex */
public interface KSongAnchorApi {
    @GET("/webcast/ktv/get_sung_song_list/")
    Observable<C12M5<GetSungSongListResponse>> getSungSongList(@Query("room_id") long j, @Query("last_item_id") String str);
}
