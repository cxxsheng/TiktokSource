package com.bytedance.android.livesdk.interactivity.pin.business.comment.api;

import X.C1595160rVH;
import X.C941030aUE;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes27.dex */
public interface PinCommentApi {
    public static final C1595160rVH LIZ = C1595160rVH.LIZ;

    @FormUrlEncoded
    @POST("/webcast/room/highlight_chat/")
    Observable<C941030aUE<ChatHighlightResponseData>> pin(@FieldMap Map<String, String> map);
}
