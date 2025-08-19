package com.bytedance.android.ec.hybrid.data.entity;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECHybridNetworkDTO implements Serializable {

    @SerializedName("ai_preload_url")
    public String aiPreloadUrl;

    @SerializedName("api_type")
    public int apiType = 1;

    @SerializedName("client_header_keys")
    public List<String> clientHeaderKeys;

    @SerializedName("client_param_keys")
    public List<String> clientParamKeys;

    @SerializedName("headers")
    public Map<String, String> headers;

    @SerializedName("is_main")
    public int isMain;

    @SerializedName("method")
    public String method;

    @SerializedName("params")
    public Map<String, ? extends Object> params;

    @SerializedName("storage_key_list")
    public List<String> storageKeys;

    @SerializedName("url")
    public String url;

    public static /* synthetic */ void getApiType$annotations() {
    }

    public final String getAiPreloadUrl() {
        return this.aiPreloadUrl;
    }

    public final int getApiType() {
        return this.apiType;
    }

    public final List<String> getClientHeaderKeys() {
        return this.clientHeaderKeys;
    }

    public final List<String> getClientParamKeys() {
        return this.clientParamKeys;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final String getMethod() {
        return this.method;
    }

    public final Map<String, Object> getParams() {
        return this.params;
    }

    public final List<String> getStorageKeys() {
        return this.storageKeys;
    }

    public final String getUrl() {
        return this.url;
    }

    public final int isMain() {
        return this.isMain;
    }

    public final void setAiPreloadUrl(String str) {
        this.aiPreloadUrl = str;
    }

    public final void setApiType(int i) {
        this.apiType = i;
    }

    public final void setClientHeaderKeys(List<String> list) {
        this.clientHeaderKeys = list;
    }

    public final void setClientParamKeys(List<String> list) {
        this.clientParamKeys = list;
    }

    public final void setHeaders(Map<String, String> map) {
        this.headers = map;
    }

    public final void setMain(int i) {
        this.isMain = i;
    }

    public final void setMethod(String str) {
        this.method = str;
    }

    public final void setParams(Map<String, ? extends Object> map) {
        this.params = map;
    }

    public final void setStorageKeys(List<String> list) {
        this.storageKeys = list;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final ECHybridNetworkVO transformToVO(String apiKey, boolean z) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        if (this.url != null && this.method != null) {
            boolean z2 = true;
            if (z && this.isMain == 1 && !TextUtils.isEmpty(this.aiPreloadUrl)) {
                this.url = this.aiPreloadUrl;
            }
            String str = this.url;
            Intrinsics.checkNotNull(str);
            String str2 = this.method;
            Intrinsics.checkNotNull(str2);
            int i = this.apiType;
            if (this.isMain <= 0) {
                z2 = false;
            }
            ECHybridNetworkVO eCHybridNetworkVO = new ECHybridNetworkVO(i, str, str2, apiKey, z2);
            Map<String, String> map = this.headers;
            if (map != null) {
                eCHybridNetworkVO.LIZ().putAll(map);
            }
            Map<String, ? extends Object> map2 = this.params;
            if (map2 != null) {
                eCHybridNetworkVO.LIZIZ().putAll(map2);
            }
            return eCHybridNetworkVO;
        }
        return null;
    }
}
