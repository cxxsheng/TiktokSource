package com.bytedance.android.live.room.api.draggablecomponent;

import X.C941030aUE;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes.dex */
public interface DraggableComponentApi {
    @POST("https://lianmengapi.snssdk.com/live/seller/prompt/switch/")
    Observable<C941030aUE<Object>> closeEcomAnchorTeleprompter(@Query("operate") int i);
}
