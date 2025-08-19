package com.bytedance.android.ec.common.api.abilities;

/* loaded from: classes53.dex */
public interface CollectCallback {
    void logCallBack();

    void onError(Throwable th, boolean z);

    void onSuccess(boolean z);
}
