package com.bytedance.android.livesdk.interactivity.pin.business.common.api;

import X.C261800A7r;
import X.C941030aUE;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes51.dex */
public interface PinCommonPictureTextApi {
    public static final C261800A7r LIZ = C261800A7r.LIZ;

    @FormUrlEncoded
    @POST("/webcast/room/highlight_common_picture_text")
    Observable<C941030aUE<CommonPictureTextHighlightResponse>> request(@FieldMap Map<String, String> map);
}
