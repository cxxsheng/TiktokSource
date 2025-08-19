package com.bytedance.android.live.broadcast.api;

import X.C941030aUE;
import com.bytedance.android.livesdkapi.depend.model.live.security.TextCorrection;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes25.dex */
public interface BroadcastSecurityApi {
    @POST("/webcast/security/ignorecorrection/")
    Observable<C941030aUE<Object>> ignoreCorrection(@Query("ignored_text") String str);

    @POST("/webcast/security/textcorrection/")
    Observable<C941030aUE<TextCorrection>> textCorrection(@Query("text") String str);
}
