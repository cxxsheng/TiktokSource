package com.bytedance.android.ec.live.api.commerce.drawer;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class Router {
    public final String LIZ;
    public final HashMap<Class<?>, Provider<?>> LIZIZ = new HashMap<>();

    public final HashMap<Class<?>, Provider<?>> getParams() {
        return this.LIZIZ;
    }

    public final String getPath() {
        return this.LIZ;
    }

    public static final class RouterBuilder {
        public final String LIZ;
        public final HashMap<Class<?>, Provider<?>> LIZIZ;

        public final Router build() {
            Router router = new Router(this.LIZ);
            router.getParams().putAll(this.LIZIZ);
            return router;
        }

        public RouterBuilder(String path) {
            Intrinsics.checkNotNullParameter(path, "path");
            this.LIZ = path;
            this.LIZIZ = new HashMap<>();
        }

        public final <T> RouterBuilder addParam(Class<T> key, Provider<T> value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            this.LIZIZ.put(key, value);
            return this;
        }
    }

    public Router(String str) {
        this.LIZ = str;
    }
}
