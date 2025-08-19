package com.bytedance.android.live.network.chunk;

/* loaded from: classes21.dex */
public interface LiveNetXChunkObserver<R> {
    void onComplete();

    void onDowngrade(R r);

    void onFailed(Throwable th);

    void onNext(R r);
}
