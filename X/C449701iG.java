package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01iG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C449701iG implements InterfaceC449801iH {
    public final Map<String, Function1<String, Object>> LIZ = new LinkedHashMap();

    @Override // X.InterfaceC449801iH
    public final Object LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Function1 function1 = (Function1) ((LinkedHashMap) this.LIZ).get(key);
        if (function1 != null) {
            return function1.invoke(key);
        }
        return null;
    }

    public final void LIZIZ(String key, Function1<? super String, ? extends Object> value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ.put(key, value);
    }
}
