package com.bytedance.android.livesdk.interactivity.comment.share.api;

import X.C1577060r25;
import X.C2581609xL;
import X.C2582009xP;
import X.C941030aUE;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes27.dex */
public interface InteractivityShareApi {
    public static final C1577060r25 LIZ = C1577060r25.LIZ;

    @GET("/webcast/interaction/item_share/list/")
    Observable<C941030aUE<C2581609xL>> getItemShareList(@Query("room_id") long j);

    @FormUrlEncoded
    @POST("/webcast/interaction/item_share/share/")
    Observable<C941030aUE<C2582009xP>> shareItem(@FieldMap Map<String, String> map);
}
