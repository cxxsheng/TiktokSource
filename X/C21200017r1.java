package X;

import Y.AObjectS39S0000000_32;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.17r1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21200017r1<K, V> {
    public final K LIZ;
    public final Function0<V> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C21200017r1(Object obj, AObjectS39S0000000_32 fallbackValue) {
        Intrinsics.checkNotNullParameter(fallbackValue, "fallbackValue");
        this.LIZ = obj;
        this.LIZIZ = fallbackValue;
    }

    public final V LIZ(Map<K, ? extends V> thisRef, KProperty<?> property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        V v = thisRef.get(this.LIZ);
        if (v == null) {
            return this.LIZIZ.invoke();
        }
        return v;
    }

    public final void LIZIZ(Map thisRef, Object obj, KProperty property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        thisRef.put(this.LIZ, obj);
    }
}
