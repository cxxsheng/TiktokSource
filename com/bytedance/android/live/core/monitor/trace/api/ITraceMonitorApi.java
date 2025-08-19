package com.bytedance.android.live.core.monitor.trace.api;

import com.bytedance.android.live.base.UplinkService;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.Headers;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.google.gson.internal.LinkedTreeMap;
import io.reactivex.Observable;
import okhttp3.RequestBody;

/* loaded from: classes35.dex */
public interface ITraceMonitorApi {
    @Headers({"Content-Type: application/octet-stream; charset=utf-8"})
    @POST("/webcast/trace/report/")
    Observable<LinkedTreeMap<String, String>> postTraceMonitor(@Query("compress_type") String str, @Body RequestBody requestBody);

    @UplinkService(20001)
    @Headers({"Content-Type: application/octet-stream; charset=utf-8"})
    @POST("/webcast/trace/report/")
    Observable<LinkedTreeMap<String, String>> postTraceMonitor(@Query("compress_type") String str, @Body RequestBody requestBody, @Header("x-tt-request-tag") String str2);

    @Headers({"Content-Type: application/octet-stream; charset=utf-8"})
    @POST("/webcast/trace/report/")
    Observable<LinkedTreeMap<String, String>> postTraceMonitor(@Body RequestBody requestBody);
}
