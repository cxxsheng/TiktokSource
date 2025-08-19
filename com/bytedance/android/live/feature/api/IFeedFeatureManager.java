package com.bytedance.android.live.feature.api;

import org.json.JSONObject;

/* loaded from: classes16.dex */
public interface IFeedFeatureManager {
    JSONObject LIZ(String str, String str2, JSONObject jSONObject);

    <T> T getFeature(String str, T t2);

    Object getFeature(String str, String str2, JSONObject jSONObject);

    JSONObject getFeature(String str);
}
