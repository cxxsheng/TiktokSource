package com.bytedance.android.livesdk.ktvimpl.chorus.api;

import X.C12M5;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Observable;

/* loaded from: classes51.dex */
public interface ChorusApi {
    @GET("/webcast/ktv/close_chorus/")
    Observable<C12M5<Object>> closeChorus(@Query("room_id") long j, @Query("linker_id") long j2, @Query(MiPushCommandMessage.KEY_REASON) int i);

    @GET("/webcast/ktv/close_chorus/")
    Observable<C12M5<Object>> closeChorus(@Query("room_id") long j, @Query("linker_id") long j2, @Query(MiPushCommandMessage.KEY_REASON) int i, @Query("chorus_id") long j3);

    @GET("/webcast/ktv/get_chorus_ordered_song_list/")
    Observable<C12M5<GetChorusOrderedSongListResponse>> getChorusOrderedSongList(@Query("room_id") long j);

    @GET("/webcast/ktv/open_chorus/")
    Observable<C12M5<Object>> openChorus(@Query("room_id") long j, @Query("linker_id") long j2);
}
