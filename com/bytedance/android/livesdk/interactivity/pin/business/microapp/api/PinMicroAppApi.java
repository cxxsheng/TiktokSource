package com.bytedance.android.livesdk.interactivity.pin.business.microapp.api;

import X.C1595220rVN;
import X.C941030aUE;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes27.dex */
public interface PinMicroAppApi {
    public static final C1595220rVN LIZ = C1595220rVN.LIZ;

    @FormUrlEncoded
    @POST("/webcast/room/highlight_micro_app/")
    Observable<C941030aUE<MicroAppHighlightResponseData>> pin(@FieldMap Map<String, String> map);
}
