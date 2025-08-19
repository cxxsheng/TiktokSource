package com.bytedance.android.ad.sdk.spi;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class BDASdkServiceManager {
    public static final Companion Companion = new Companion();
    public static final BaseSdkServiceManager LIZ = new BaseSdkServiceManager();

    @JvmStatic
    public static final <T> T LIZ(Class<T> cls) {
        return (T) Companion.getService(cls);
    }

    public static final class Companion {
        @JvmStatic
        public final <T> T getService(Class<T> cls) {
            Intrinsics.checkNotNullParameter(cls, "cls");
            return (T) getService(cls, null);
        }

        @JvmStatic
        public final <T> void registerService(Class<T> cls, T t2) {
            Intrinsics.checkNotNullParameter(cls, "cls");
            BDASdkServiceManager.LIZ.registerService(cls, t2);
        }

        @JvmStatic
        public final <T> T getService(Class<T> cls, Object obj) {
            Intrinsics.checkNotNullParameter(cls, "cls");
            return (T) BDASdkServiceManager.LIZ.getService(cls, obj);
        }
    }
}
