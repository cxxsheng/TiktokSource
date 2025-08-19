package X;

import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt__RangesKt;

/* renamed from: X.0ETW, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0ETW {
    public static final ClosedFloatingPointRange<Float> LIZ = RangesKt__RangesKt.rangeTo(0.0f, 1.0f);
    public static final ClosedFloatingPointRange<Float> LIZIZ = RangesKt__RangesKt.rangeTo(0.0f, 255.0f);

    public static final float LIZIZ(float f) {
        if (!LIZ.contains(Float.valueOf(f)) && LIZIZ.contains(Float.valueOf(f))) {
            return f / 255.0f;
        }
        return f;
    }

    public static final long LIZ(List<Float> list) {
        float fLIZIZ;
        Intrinsics.checkNotNullParameter(list, "<this>");
        float fLIZIZ2 = LIZIZ(list.get(0).floatValue());
        float fLIZIZ3 = LIZIZ(list.get(1).floatValue());
        float fLIZIZ4 = LIZIZ(list.get(2).floatValue());
        Float f = (Float) CollectionsKt___CollectionsKt.getOrNull(list, 3);
        if (f != null) {
            fLIZIZ = LIZIZ(f.floatValue());
        } else {
            fLIZIZ = 1.0f;
        }
        return C0FB9.LJ(fLIZIZ2, fLIZIZ3, fLIZIZ4, fLIZIZ, 16);
    }
}
