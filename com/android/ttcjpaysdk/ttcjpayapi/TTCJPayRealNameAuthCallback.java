package com.android.ttcjpaysdk.ttcjpayapi;

/* loaded from: classes35.dex */
public interface TTCJPayRealNameAuthCallback {

    public enum AuthResult {
        AUTH_SUCCESS,
        AUTH_ERROR,
        AUTH_CANCEL,
        LOGOUT_ACCOUNT,
        AUTHORIZED,
        WITHOUT_REAL_NAME,
        QUERY_AUTH_INFO_ERROR
    }

    void onAuthResult(AuthResult authResult);
}
