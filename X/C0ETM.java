package X;

import io.github.alexzhirkevich.compottie.internal.helpers.TrimPathType;
import io.github.alexzhirkevich.compottie.internal.shapes.TrimPathShape;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ETM, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0ETM {
    public static final boolean LIZ(C0EUG c0eug) {
        Intrinsics.checkNotNullParameter(c0eug, "<this>");
        if (!(c0eug instanceof TrimPathShape)) {
            return false;
        }
        byte b = ((TrimPathShape) c0eug).LJI;
        TrimPathType.Companion.getClass();
        if (b != TrimPathType.LIZJ) {
            return false;
        }
        return true;
    }
}
