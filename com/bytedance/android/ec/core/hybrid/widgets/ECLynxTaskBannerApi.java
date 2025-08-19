package com.bytedance.android.ec.core.hybrid.widgets;

import X.C337660D5l;
import com.bytedance.android.ec.core.hybrid.model.ECFloatWindowDetailResponse;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes53.dex */
public interface ECLynxTaskBannerApi {
    public static final C337660D5l LIZ = C337660D5l.LIZ;

    @GET
    Observable<ECFloatWindowDetailResponse> getFloatWindowDetail(@Url String str, @QueryMap Map<String, String> map);
}
