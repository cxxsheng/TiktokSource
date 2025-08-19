package X;

import Y.AObjectS21S0000000_12;
import java.util.Random;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* renamed from: X.0KgL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C527900KgL {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new AObjectS21S0000000_12(3));

    public static int LIZ(int i, int i2) {
        if (i > i2) {
            return 0;
        }
        if (i != i2) {
            return i + ((Random) LIZ.getValue()).nextInt(i2 - i);
        }
        return i;
    }
}
