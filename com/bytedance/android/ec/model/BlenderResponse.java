package com.bytedance.android.ec.model;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class BlenderResponse extends CommerceBaseResponse {

    @SerializedName("data")
    public final JSONObject data;

    @SerializedName("msg")
    public final String msg;
    public JSONObject rawJson;

    @SerializedName("st")
    public final Integer st;

    public final JSONObject getData() {
        return this.data;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final JSONObject getRawJson() {
        return this.rawJson;
    }

    public final Integer getSt() {
        return this.st;
    }

    public BlenderResponse() {
        this(null, null, null);
    }

    public final boolean checkResValid() {
        Integer num = this.st;
        if (num != null && num.intValue() == 0) {
            return true;
        }
        return false;
    }

    public final void setRawJson(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.rawJson = json;
    }

    public BlenderResponse(JSONObject jSONObject, Integer num, String str) {
        this.data = jSONObject;
        this.st = num;
        this.msg = str;
    }
}
