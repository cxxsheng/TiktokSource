package com.bytedance.android.livesdk.interactivity.pin.business.im.api;

import X.C1595210rVM;
import X.C941030aUE;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;
import java.util.HashMap;

/* loaded from: classes27.dex */
public interface PinImApi {
    public static final C1595210rVM LIZ = C1595210rVM.LIZ;

    @FormUrlEncoded
    @POST("/webcast/room/highlight_im_common/")
    Observable<C941030aUE<ImHighlightResponseData>> pin(@FieldMap HashMap<String, String> map);
}
