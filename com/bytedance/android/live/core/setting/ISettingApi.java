package com.bytedance.android.live.core.setting;

import X.C941030aUE;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HeaderMap;
import com.bytedance.retrofit2.http.QueryMap;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes2.dex */
public interface ISettingApi {
    @GET("/webcast/setting/lite/")
    Observable<C941030aUE<JsonObject>> settingLite(@QueryMap Map<String, String> map, @HeaderMap Map<String, String> map2);
}
