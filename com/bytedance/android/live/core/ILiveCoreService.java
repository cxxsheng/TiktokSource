package com.bytedance.android.live.core;

import X.C1430760nE7;
import X.InterfaceC1415590mpe;
import android.app.Activity;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.network.response.RequestError;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public interface ILiveCoreService extends IService {
    boolean liveRechargeIntercept(String str, int i, C1430760nE7<?, ?> c1430760nE7, String str2, RequestError requestError);

    void minorIntercept(Activity activity, int i, String str, RequestError requestError, InterfaceC1415590mpe interfaceC1415590mpe, JSONObject jSONObject);

    void minorInterceptOld(Activity activity, int i, String str, RequestError requestError, InterfaceC1415590mpe interfaceC1415590mpe);

    boolean realNameUseTracePlatform();

    void reportUseTrace(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3);

    void sendLog(String str, Map<String, String> map, Object... objArr);
}
