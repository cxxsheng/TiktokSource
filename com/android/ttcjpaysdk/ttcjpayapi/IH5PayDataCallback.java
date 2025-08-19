package com.android.ttcjpaysdk.ttcjpayapi;

/* loaded from: classes50.dex */
public interface IH5PayDataCallback extends IH5PayCallback {
    @Override // com.android.ttcjpaysdk.ttcjpayapi.IH5PayCallback
    void onResult(int i, String str);

    void onResult(int i, String str, String str2);

    public static final class DefaultImpls {
        public static void onResult(IH5PayDataCallback iH5PayDataCallback, int i, String str) {
            iH5PayDataCallback.onResult(i, str, null);
        }
    }
}
