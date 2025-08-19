package com.android.ttcjpaysdk.ttcjpayapi;

/* loaded from: classes35.dex */
public interface TTCJPayRealNamePasswordCallback {

    public enum PasswordResult {
        SET_PASSWORD_SUCCESS,
        SET_PASSWORD_CANCEL
    }

    void onSetPasswordResult(PasswordResult passwordResult);
}
