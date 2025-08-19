package com.bytedance.android.livesdk.ktvimpl.base.api;

import X.C12M5;
import com.bytedance.android.live.ktv.common.model.api.ChangeDressResponse;
import com.bytedance.android.live.ktv.common.model.api.GetDressPageListResponse;
import com.bytedance.android.live.ktv.common.model.api.WearMidiSkinResponse;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes51.dex */
public interface KtvProfitApi {
    @GET("/webcast/ktv_profit/change_dress/")
    Observable<C12M5<ChangeDressResponse>> changeDress(@Query("room_id") long j, @Query("dress_type") int i, @Query("from_dress_id") String str, @Query("to_dress_id") String str2, @Query("mode") int i2, @Query("is_singer") boolean z, @Query("song_id") long j2, @Query("midi_owner_degree") int i3);

    @GET("/webcast/ktv_profit/get_dress_page_list/")
    Observable<C12M5<GetDressPageListResponse>> getDressPageList(@Query("room_id") long j, @Query("dress_type") int i, @Query("mode") int i2, @Query("is_singer") boolean z);

    @GET("/webcast/ktv_profit/wear_midi_skin/")
    Observable<C12M5<WearMidiSkinResponse>> wearMidiSkin(@Query("room_id") long j, @Query("song_id") long j2);
}
