package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WNY, reason: invalid class name */
/* loaded from: classes14.dex */
public class C0WNY<T> {
    public final Map<String, T> LIZ = new LinkedHashMap();

    public final T LIZ(String key, Function0<? extends T> query) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(query, "query");
        if (this.LIZ.containsKey(key)) {
            return (T) ((LinkedHashMap) this.LIZ).get(key);
        }
        T tInvoke = query.invoke();
        this.LIZ.put(key, tInvoke);
        return tInvoke;
    }
}
