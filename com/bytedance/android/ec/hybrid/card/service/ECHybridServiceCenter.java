package com.bytedance.android.ec.hybrid.card.service;

import java.lang.ref.SoftReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECHybridServiceCenter {
    public static final ECHybridServiceCenter INSTANCE = new ECHybridServiceCenter();
    public static final ConcurrentHashMap<Class<? extends IECHybridService>, SoftReference<? extends IECHybridService>> LIZ = new ConcurrentHashMap<>();

    public final <T extends IECHybridService> T getService(Class<? extends T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        SoftReference<? extends IECHybridService> softReference = LIZ.get(clazz);
        if (softReference != null) {
            return (T) softReference.get();
        }
        return null;
    }

    public final <T extends IECHybridService> void registerService(Class<? extends IECHybridService> clazz, T obj) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(obj, "obj");
        LIZ.put(clazz, new SoftReference<>(obj));
    }
}
