package com.bytedance.android.btm.api.claymore;

/* loaded from: classes37.dex */
public final class ClaymoreServiceLoaderKt {
    public static final <T> T load(Class<T> cls) {
        T t2 = (T) ClaymoreServiceLoader.INSTANCE.load(cls);
        if (!(t2 instanceof Object)) {
            return null;
        }
        return t2;
    }
}
