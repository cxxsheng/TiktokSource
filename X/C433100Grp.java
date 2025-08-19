package X;

import android.util.LongSparseArray;
import java.util.Map;

/* renamed from: X.0Grp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C433100Grp {
    public static Map<String, Boolean> LIZ;
    public static LongSparseArray<Boolean> LIZIZ;

    public static void LIZ(long j, boolean z) {
        if (LIZIZ == null) {
            LIZIZ = new LongSparseArray<>();
        }
        LongSparseArray<Boolean> longSparseArray = LIZIZ;
        if (longSparseArray != null) {
            longSparseArray.put(j, Boolean.valueOf(z));
        }
    }
}
