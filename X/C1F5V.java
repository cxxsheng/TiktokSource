package X;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F5V, reason: invalid class name */
/* loaded from: classes47.dex */
public abstract class C1F5V {
    public static final Map<Integer, C1F5V> LIZ = MapsKt__MapsKt.hashMapOf(TuplesKt.to(-1, new C1F5U()), TuplesKt.to(0, new C1F5V() { // from class: X.1F5T
        @Override // X.C1F5V
        public final boolean LIZ(C1F5X redirectRule) {
            Intrinsics.checkNotNullParameter(redirectRule, "redirectRule");
            return true;
        }
    }));

    public abstract boolean LIZ(C1F5X c1f5x);

    public C1F5V(int i) {
    }
}
