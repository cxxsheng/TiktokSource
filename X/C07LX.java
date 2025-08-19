package X;

import android.util.SparseArray;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07LX, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07LX {
    public static final SparseArray<C07LY> LIZ = new SparseArray<>();

    public static boolean LIZ(C1888507Lc model) {
        Intrinsics.checkNotNullParameter(model, "model");
        C07LY c07ly = LIZ.get(model.LIZ);
        if (c07ly != null) {
            return c07ly.LIZ(model);
        }
        return false;
    }
}
