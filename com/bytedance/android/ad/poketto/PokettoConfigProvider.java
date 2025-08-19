package com.bytedance.android.ad.poketto;

import X.C1GN3;
import X.C1GN4;
import android.content.Context;
import com.bytedance.news.common.service.manager.IService;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public interface PokettoConfigProvider extends IService {
    C1GN3 provideCommonParams();

    Context provideContext();

    C1GN4 provideSdkMonitor(String str, JSONObject jSONObject);
}
