package com.bytedance.android.ad.sdk.api.applog;

import android.app.Activity;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public interface IAppLogDepend {
    String addNetCommonParams(String str, boolean z);

    void onEventV3(String str, JSONObject jSONObject);

    void onPause(Activity activity);

    void onResume(Activity activity);

    void putNetCommonParams(Map<String, String> map, boolean z);
}
