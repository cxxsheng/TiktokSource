package com.bytedance.android.ec.model;

import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class ECAdInfo implements Serializable {
    public final Long cid;
    public final String logExtra;

    public final Long getCid() {
        return this.cid;
    }

    public final String getLogExtra() {
        return this.logExtra;
    }

    public final JSONObject asJSONDescription() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cid", this.cid);
        jSONObject.put("log_extra", this.logExtra);
        return jSONObject;
    }

    public ECAdInfo(Long l, String str) {
        this.cid = l;
        this.logExtra = str;
    }
}
