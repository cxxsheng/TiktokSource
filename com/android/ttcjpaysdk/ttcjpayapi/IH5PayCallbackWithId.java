package com.android.ttcjpaysdk.ttcjpayapi;

/* loaded from: classes50.dex */
public interface IH5PayCallbackWithId extends IH5PayCallback {
    @Override // com.android.ttcjpaysdk.ttcjpayapi.IH5PayCallback
    void onResult(int i, String str);

    void onResult(int i, String str, int i2);

    public static final class DefaultImpls {
        public static void onResult(IH5PayCallbackWithId iH5PayCallbackWithId, int i, String str) {
            iH5PayCallbackWithId.onResult(i, str, -1);
        }
    }
}
