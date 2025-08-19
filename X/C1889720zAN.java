package X;

import android.util.SparseIntArray;

/* renamed from: X.0zAN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1889720zAN {
    public static final int DEFAULT_MAX_NUM_THREADS = Runtime.getRuntime().availableProcessors();

    public static C1889730zAO get() {
        int i = DEFAULT_MAX_NUM_THREADS;
        return new C1889730zAO(4194304, i * 4194304, generateBuckets(131072, 4194304, i), 131072, 4194304, i);
    }

    public static SparseIntArray generateBuckets(int i, int i2, int i3) {
        SparseIntArray sparseIntArray = new SparseIntArray();
        while (i <= i2) {
            sparseIntArray.put(i, i3);
            i *= 2;
        }
        return sparseIntArray;
    }
}
