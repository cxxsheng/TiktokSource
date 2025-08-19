package com.bytedance.android.gamecp.live_impl.toolbar.api;

import X.AbstractC19782212Lh;
import X.C2440309aY;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes25.dex */
public interface ToolbarApi {
    @FormUrlEncoded
    @POST("/webcast/gamecp/promote/transfer_page_schema/")
    Observable<AbstractC19782212Lh<C2440309aY>> getTransferPageSchema(@Field("room_id") String str);
}
