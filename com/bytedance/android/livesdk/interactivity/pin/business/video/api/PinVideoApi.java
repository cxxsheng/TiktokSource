package com.bytedance.android.livesdk.interactivity.pin.business.video.api;

import X.C1595240rVP;
import X.C941030aUE;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes27.dex */
public interface PinVideoApi {
    public static final C1595240rVP LIZ = C1595240rVP.LIZ;

    @FormUrlEncoded
    @POST("/webcast/room/highlight_video/")
    Observable<C941030aUE<VideoHighlightResponseData>> pin(@FieldMap Map<String, String> map);
}
