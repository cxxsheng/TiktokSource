package com.bytedance.android.bst.api.lynx;

import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class LynxInjectData {
    public final String LIZ = "bst_data";
    public final JSONObject LIZIZ;

    public final JSONObject getData() {
        return this.LIZIZ;
    }

    public final String getKey() {
        return this.LIZ;
    }

    public LynxInjectData(JSONObject jSONObject) {
        this.LIZIZ = jSONObject;
    }
}
