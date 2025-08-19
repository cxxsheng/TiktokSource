package com.bytedance.android.annie.service.network;

/* loaded from: classes25.dex */
public interface AnnieCall<T> {
    void cancel();

    T execute();
}
