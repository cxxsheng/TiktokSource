package X;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tme, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C761130Tme {
    public static final /* synthetic */ C761130Tme LIZ = new C761130Tme();

    public static float LIZ(Pair resourceSize, Pair surfaceSize, boolean z) {
        Intrinsics.checkNotNullParameter(resourceSize, "resourceSize");
        Intrinsics.checkNotNullParameter(surfaceSize, "surfaceSize");
        float fFloatValue = ((Number) resourceSize.getSecond()).floatValue() / ((Number) resourceSize.getFirst()).intValue();
        float fFloatValue2 = ((Number) surfaceSize.getSecond()).floatValue() / ((Number) surfaceSize.getFirst()).intValue();
        if (z || fFloatValue <= fFloatValue2) {
            return 1.0f;
        }
        return fFloatValue / fFloatValue2;
    }
}
