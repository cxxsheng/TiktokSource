package com.bytedance.android.gamecp.base.core.service.depend;

import org.json.JSONObject;

/* loaded from: classes35.dex */
public interface IGameOrderResultCallback {
    void onFail(String str);

    void onSuccess(JSONObject jSONObject);
}
