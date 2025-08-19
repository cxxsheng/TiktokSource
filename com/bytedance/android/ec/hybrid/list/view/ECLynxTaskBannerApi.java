package com.bytedance.android.ec.hybrid.list.view;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes.dex */
public interface ECLynxTaskBannerApi {
    @GET
    Observable<ECFloatWindowDetailResponse> getFloatWindowDetail(@Url String str, @QueryMap Map<String, String> map);
}
