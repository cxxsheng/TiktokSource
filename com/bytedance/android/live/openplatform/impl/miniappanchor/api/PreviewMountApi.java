package com.bytedance.android.live.openplatform.impl.miniappanchor.api;

import X.C12M5;
import X.C2503309ki;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;

/* loaded from: classes52.dex */
public interface PreviewMountApi {
    @POST("/webcast/stamp/pre/app/start/")
    Observable<C12M5<C2503309ki>> preAppStart(@Query(Constants.APP_ID) String str);
}
