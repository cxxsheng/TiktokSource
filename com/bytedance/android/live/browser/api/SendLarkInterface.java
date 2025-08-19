package com.bytedance.android.live.browser.api;

import X.C941030aUE;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Headers;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;
import okhttp3.RequestBody;

/* loaded from: classes21.dex */
public interface SendLarkInterface {
    @Headers({"Content-Type: application/json", "Accept: application/json"})
    @POST
    Observable<C941030aUE<Object>> postLarkMessage(@Url String str, @Body RequestBody requestBody);
}
