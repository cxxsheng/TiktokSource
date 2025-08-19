package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* renamed from: X.03B5, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03B5 {
    public static final boolean LIZIZ(C8175031e c8175031e) {
        if (c8175031e == null || c8175031e.LIZIZ() >= 1.0f || Random.Default.nextFloat() <= c8175031e.LIZIZ()) {
            return true;
        }
        return false;
    }

    public static final boolean LIZ(C8175031e c8175031e, String eventName) {
        Float f;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (c8175031e == null || (f = c8175031e.LIZ().get(eventName)) == null) {
            return true;
        }
        float fFloatValue = f.floatValue();
        if (fFloatValue >= 1.0f || Random.Default.nextFloat() <= fFloatValue) {
            return true;
        }
        return false;
    }
}
