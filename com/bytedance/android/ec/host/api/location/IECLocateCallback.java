package com.bytedance.android.ec.host.api.location;

/* loaded from: classes38.dex */
public interface IECLocateCallback {
    void onFailure(Throwable th);

    void onSuccess(ECLocation eCLocation);
}
