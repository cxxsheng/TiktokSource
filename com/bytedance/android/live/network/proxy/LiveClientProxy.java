package com.bytedance.android.live.network.proxy;

import com.bytedance.android.live.network.LiveClient;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveClientProxy {
    public static final LiveClientProxy INSTANCE = new LiveClientProxy();

    public <T> T getService(Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "cls");
        return (T) LiveClient.get().getService(cls);
    }
}
