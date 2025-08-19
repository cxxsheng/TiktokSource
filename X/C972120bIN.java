package X;

import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bIN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C972120bIN {
    public static final <A, B, C> Triple<A, B, C> LIZ(Pair<? extends A, ? extends B> pair, C c) {
        Intrinsics.checkNotNullParameter(pair, "<this>");
        return new Triple<>(pair.getFirst(), pair.getSecond(), c);
    }
}
