package com.bytedance.android.livehostapi.business.depend.gamecp;

import org.json.JSONObject;

/* loaded from: classes35.dex */
public interface IGameOrderResultCallback {
    void onFail(String str);

    void onSuccess(JSONObject jSONObject);
}
