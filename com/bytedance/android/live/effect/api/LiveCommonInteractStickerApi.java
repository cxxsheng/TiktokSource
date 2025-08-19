package com.bytedance.android.live.effect.api;

import X.C1430760nE7;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes13.dex */
public interface LiveCommonInteractStickerApi {
    @POST("/webcast/room/interact_effect/query/")
    Observable<C1430760nE7<GetInteractStickerInfoResponse, Extra>> getInteractStickerInfo(@Query("room_id") long j, @Query("anchor_id") String str, @Query("rules") String str2, @Query("effect_id") long j2);

    @POST("/webcast/room/interact_effect/init/")
    Observable<C1430760nE7<NotifyInteractStickerInUseResponse, Extra>> notifyInteractStickerInUse(@Query("room_id") long j, @Query("anchor_id") String str, @Query("rules") String str2, @Query("effect_id") long j2);
}
