package com.bytedance.android.live.broadcast.preview.api;

import X.C941030aUE;
import com.bytedance.retrofit2.http.GET;
import io.reactivex.Observable;

/* loaded from: classes.dex */
public interface TeenModelApiForSaas {
    @GET("/webcast/openapi/thirdparty/teen_mode/")
    Observable<C941030aUE<Object>> getTeenMode();
}
