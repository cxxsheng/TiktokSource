package com.bytedance.android.live.broadcast.api;

import X.C941030aUE;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes.dex */
public interface StickerReportApi {
    @FormUrlEncoded
    @POST("/webcast/gift/set_room_supported/")
    Observable<C941030aUE<Object>> reportFaceGift(@Field("room_id") long j, @Field("gift_ids") String str);
}
