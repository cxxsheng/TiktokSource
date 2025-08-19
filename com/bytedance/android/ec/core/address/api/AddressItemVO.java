package com.bytedance.android.ec.core.address.api;

import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class AddressItemVO implements Serializable {

    @SerializedName("address")
    public final JsonObject _address;
    public transient JSONObject a;

    @SerializedName("config")
    public final RecommendAddressConfig config;

    public final JSONObject getAddressVO() {
        return this.a;
    }

    public final RecommendAddressConfig getConfig() {
        return this.config;
    }

    public final JsonObject get_address() {
        return this._address;
    }

    public final void parseAddress() {
        JSONObject jSONObject;
        JsonObject jsonObject = this._address;
        if (jsonObject != null) {
            jSONObject = ECHybridGsonUtilKt.toJSONObject(jsonObject);
        } else {
            jSONObject = null;
        }
        this.a = jSONObject;
    }

    public final void setAddressVO(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    public AddressItemVO(JsonObject jsonObject, RecommendAddressConfig recommendAddressConfig) {
        this._address = jsonObject;
        this.config = recommendAddressConfig;
    }
}
