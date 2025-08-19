package com.bytedance.android.live.soloktv.api;

import X.AbstractC19783912Ly;
import X.C12M5;
import com.bytedance.android.live.soloktv.model.GetPersonalKaraokeMediaInfoResponse;
import com.bytedance.android.live.soloktv.model.GetPersonalKtvResponse;
import com.bytedance.android.live.soloktv.model.StartPersonalSingResponse;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes51.dex */
public interface PracticesongApi {
    @GET("/webcast/ktv_profit/get_personal_karaoke_media_info/")
    Observable<C12M5<GetPersonalKaraokeMediaInfoResponse>> getPersonalKaraokeMediaInfo();

    @GET("/webcast/ktv_profit/get_personal_karaoke_data/")
    Observable<C12M5<GetPersonalKtvResponse>> getPersonalKtvData(@Query("source") int i);

    @GET("/webcast/ktv_profit/personal_karaoke_end/")
    Observable<AbstractC19783912Ly> personalKaraokeEnd(@Query("song_id") long j, @Query("personal_karaoke_id") long j2, @Query("midi_score") float f);

    @GET("/webcast/ktv_profit/personal_karaoke_start/")
    Observable<C12M5<StartPersonalSingResponse>> personalSongStart(@Query("song_id") long j, @Query("source") int i, @Query("start_ms") Long l, @Query("end_ms") Long l2);
}
