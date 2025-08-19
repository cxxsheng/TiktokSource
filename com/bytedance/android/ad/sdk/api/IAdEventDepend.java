package com.bytedance.android.ad.sdk.api;

import org.json.JSONObject;

/* loaded from: classes35.dex */
public interface IAdEventDepend {
    void onAdEvent(String str, String str2, long j, long j2, JSONObject jSONObject, String str3);

    void onEventV3(String str, JSONObject jSONObject);
}
