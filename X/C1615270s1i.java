package X;

import Y.AObjectS323S0100000_32;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s1i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1615270s1i<K, V> {
    public final Function1<Map<K, ? extends V>, Unit> LIZ;
    public final Map<K, V> LIZIZ;

    public final void LIZIZ(K k) {
        this.LIZIZ.remove(k);
        this.LIZ.invoke(this.LIZIZ);
    }

    public C1615270s1i(AObjectS323S0100000_32 applyVisibility) {
        Intrinsics.checkNotNullParameter(applyVisibility, "applyVisibility");
        this.LIZ = applyVisibility;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LIZIZ = linkedHashMap;
        applyVisibility.invoke(linkedHashMap);
    }

    public final void LIZ(K k, V v) {
        this.LIZIZ.put(k, v);
        this.LIZ.invoke(this.LIZIZ);
    }
}
