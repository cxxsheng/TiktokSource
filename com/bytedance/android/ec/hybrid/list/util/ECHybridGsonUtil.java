package com.bytedance.android.ec.hybrid.list.util;

import com.google.gson.Gson;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes7.dex */
public final class ECHybridGsonUtil {
    public static final ECHybridGsonUtil INSTANCE = new ECHybridGsonUtil();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ECHybridGsonUtil$gson$2) new Function0<Gson>() { // from class: com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtil$gson$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Gson invoke() {
            return new Gson();
        }
    });

    public final Gson getGson() {
        return (Gson) LIZ.getValue();
    }
}
