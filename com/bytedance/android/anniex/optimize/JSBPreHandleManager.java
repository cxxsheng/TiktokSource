package com.bytedance.android.anniex.optimize;

import X.C417201d1;
import X.C963390b4I;
import android.util.LruCache;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes17.dex */
public final class JSBPreHandleManager {
    public static boolean LIZIZ;
    public static List<C963390b4I> LIZJ;
    public static final JSBPreHandleManager LIZ = new JSBPreHandleManager();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(2));

    public static List LIZIZ(String str) {
        List<C963390b4I> list = LIZJ;
        if (list != null) {
            for (C963390b4I c963390b4I : list) {
                if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) c963390b4I.LIZ, false, 2, (Object) null)) {
                    return CollectionsKt___CollectionsKt.toList(c963390b4I.LIZIZ);
                }
            }
        }
        return null;
    }

    public final synchronized void LIZ(String str, Map<String, ? extends Object> map) {
        ((LruCache) LIZLLL.getValue()).put(str, new C417201d1(System.currentTimeMillis(), map));
    }
}
