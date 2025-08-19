package com.bytedance.android.ad.sheo;

import org.json.JSONObject;

/* loaded from: classes40.dex */
public interface EventDelegate {
    boolean canHandle(String str);

    void handleEvent(String str, JSONObject jSONObject);
}
