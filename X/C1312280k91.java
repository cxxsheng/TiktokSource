package X;

import java.math.BigInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k91, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1312280k91 {
    public static final BigInteger LIZ;

    static {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(1024L);
        Intrinsics.checkNotNullExpressionValue(bigIntegerValueOf, "valueOf(...)");
        BigInteger bigIntegerMultiply = bigIntegerValueOf.multiply(bigIntegerValueOf);
        LIZ = bigIntegerMultiply;
        bigIntegerValueOf.multiply(bigIntegerValueOf.multiply(bigIntegerValueOf.multiply(bigIntegerValueOf.multiply(bigIntegerMultiply))));
    }
}
