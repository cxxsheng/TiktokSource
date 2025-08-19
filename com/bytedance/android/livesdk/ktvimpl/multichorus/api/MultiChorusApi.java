package com.bytedance.android.livesdk.ktvimpl.multichorus.api;

import X.C12M5;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes51.dex */
public interface MultiChorusApi {
    @GET("/webcast/ktv/get_multi_chorus_waiting_list/")
    Observable<C12M5<GetMultiChorusWaitingListResponse>> getMultiChorusWaitingList(@Query("room_id") long j, @Query("count") int i, @Query("cursor") String str);

    @GET("/webcast/ktv/join_multi_chorus/")
    Observable<C12M5<JoinMultiChorusResponse>> joinMultiChorus(@Query("room_id") long j, @Query("song_id") long j2, @Query("singer_id") long j3, @Query("singer_open_id") String str, @Query("song_type") int i);

    @GET("/webcast/ktv/leave_multi_chorus/")
    Observable<C12M5<Object>> leaveMultiChorus(@Query("room_id") long j, @Query("song_id") long j2, @Query("singer_id") long j3, @Query("singer_open_id") String str, @Query("song_type") int i);

    @GET("/webcast/ktv/multi_chorus_cancel_prepare_apply/")
    Observable<C12M5<Object>> multiChorusCancelPrepareApply(@Query("room_id") long j);

    @GET("/webcast/ktv/multi_chorus_prepare_apply/")
    Observable<C12M5<Object>> multiChorusPrepareApply(@Query("room_id") long j, @Query("silence_status") int i);

    @GET("/webcast/ktv/multi_chorus_prepare_apply_permit/")
    Observable<C12M5<Object>> multiChorusPrepareApplyPermit(@Query("room_id") long j, @Query("to_user_id") long j2, @Query("to_open_id") String str);
}
