package X;

import android.util.SparseIntArray;

/* renamed from: X.0zAL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1889700zAL {
    public static final SparseIntArray LIZ = new SparseIntArray(0);

    public static C1889730zAO get() {
        int i;
        int iMin = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        if (iMin > 16777216) {
            i = (iMin / 4) * 3;
        } else {
            i = iMin / 2;
        }
        return new C1889730zAO(0, i, LIZ);
    }
}
