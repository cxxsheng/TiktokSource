package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sIc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1625750sIc {
    public final Map<String, String> LIZ;
    public final Map<String, String> LIZIZ;
    public AbstractC1625410sI4 LIZJ;

    static {
        new C1625750sIc();
    }

    public C1625750sIc() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LIZ = linkedHashMap;
        this.LIZIZ = linkedHashMap;
    }

    public final void LIZ(Pair... pairs) {
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        MapsKt__MapsKt.putAll(this.LIZ, pairs);
    }
}
