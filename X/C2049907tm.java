package X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.07tm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2049907tm {
    public final int[] LIZ;
    public final float[] LIZIZ;

    public C2049907tm(int i, int i2) {
        this.LIZ = new int[]{i, i2};
        this.LIZIZ = new float[]{0.0f, 1.0f};
    }

    public C2049907tm(List<Integer> list, List<Float> list2) {
        ArrayList arrayList = (ArrayList) list;
        int size = arrayList.size();
        this.LIZ = new int[size];
        this.LIZIZ = new float[size];
        for (int i = 0; i < size; i++) {
            this.LIZ[i] = ((Integer) arrayList.get(i)).intValue();
            this.LIZIZ[i] = ((Float) ((ArrayList) list2).get(i)).floatValue();
        }
    }

    public C2049907tm(int i, int i2, int i3) {
        this.LIZ = new int[]{i, i2, i3};
        this.LIZIZ = new float[]{0.0f, 0.5f, 1.0f};
    }
}
