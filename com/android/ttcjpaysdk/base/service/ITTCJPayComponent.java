package com.android.ttcjpaysdk.base.service;

import android.view.View;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public interface ITTCJPayComponent {
    void confirm(JSONObject jSONObject);

    JSONObject getDynamicBizParams();

    JSONObject getPayParams();

    View getPayView(JSONObject jSONObject);

    boolean refresh(JSONObject jSONObject);

    void release();

    void setHostApi(IHostApi iHostApi);
}
