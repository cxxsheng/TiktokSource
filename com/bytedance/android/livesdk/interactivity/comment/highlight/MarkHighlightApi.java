package com.bytedance.android.livesdk.interactivity.comment.highlight;

import X.C1585040rEx;
import X.C941030aUE;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes27.dex */
public interface MarkHighlightApi {
    public static final C1585040rEx LIZ = C1585040rEx.LIZ;

    @FormUrlEncoded
    @POST("/webcast/replay/pin_highlight_in_room/")
    Observable<C941030aUE<GetHighlightResponse>> getHighlightData(@Field("room_id") long j, @Field("time_stamp") long j2);
}
