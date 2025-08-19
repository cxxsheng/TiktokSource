package X;

import android.util.SparseArray;

/* renamed from: X.0NKU, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NKU {
    public static Long LIZ;
    public static final SparseArray<Long> LIZIZ = new SparseArray<>();

    public static Long LIZ(Integer num) {
        if (num != null) {
            return LIZIZ.get(num.intValue());
        }
        return null;
    }
}
