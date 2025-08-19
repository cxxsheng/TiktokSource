package com.bytedance.android.live.broadcast.api;

import X.C1GNN;
import X.C941030aUE;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes.dex */
public interface StickerGiftApi {
    @GET("/webcast/gift/user_name/check/")
    Observable<C941030aUE<C1GNN>> checkUserNameLegality(@Query("name") String str);
}
