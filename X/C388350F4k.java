package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F4k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C388350F4k<T> {
    public static final <V> void LIZ(C0F5S c0f5s, V v, Function2<? super T, ? super V, Unit> function2) {
        if (c0f5s.LJIIL() || !Intrinsics.areEqual(c0f5s.LJII(), v)) {
            c0f5s.LJIILIIL(v);
            c0f5s.LJJI(v, function2);
        }
    }
}
