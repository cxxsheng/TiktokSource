package com.android.ttcjpaysdk.base.service;

import android.content.Context;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public interface ICJPayBasisPaymentService extends ICJPayService {

    public interface OnPayResultCallback {
        void onCancel(int i);

        void onDisplayCMBEnterToast(Context context, String str);

        void onEvent(String str, String str2);

        void onFailure(int i);

        void onPayStart();

        void onShowErrorInfo(Context context, String str);

        void onSuccess(int i);
    }

    public interface OnResultCallback {
        void onResult(JSONObject jSONObject);
    }

    void executePay(Context context, String str, JSONObject jSONObject, OnPayResultCallback onPayResultCallback, OnResultCallback onResultCallback);

    void pay(Context context, String str, String str2, OnPayResultCallback onPayResultCallback, OnResultCallback onResultCallback, JSONObject jSONObject);

    void releasePaySession();
}
