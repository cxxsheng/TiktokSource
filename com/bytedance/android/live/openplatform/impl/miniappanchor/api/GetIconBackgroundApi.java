package com.bytedance.android.live.openplatform.impl.miniappanchor.api;

import X.C12M5;
import X.C2555409t7;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;

/* loaded from: classes51.dex */
public interface GetIconBackgroundApi {
    @POST("/webcast/microapp/icon/background")
    Observable<C12M5<C2555409t7>> getIconBackground(@Query(Constants.APP_ID) String str);
}
