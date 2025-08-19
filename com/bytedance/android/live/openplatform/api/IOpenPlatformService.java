package com.bytedance.android.live.openplatform.api;

import X.C0CHD;
import X.C1412410mkW;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdkapi.openplatform.LiveOpenApiCallback;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public interface IOpenPlatformService extends IService, IMiddlewareOpenPlatformService {
    Map<String, String> getCommonEventParams();

    @Override // com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformService
    C0CHD getMiniAppLiveCastEntranceInfo();

    void invokeLiveOpenApi(String str, JSONObject jSONObject, LiveOpenApiCallback liveOpenApiCallback);

    void openLiveMicroApp(String str, C1412410mkW c1412410mkW);
}
