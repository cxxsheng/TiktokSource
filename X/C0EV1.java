package X;

import android.os.Build;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0EV1, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EV1 {
    public static final int LIZ(List<C0FBA> list) {
        if (Build.VERSION.SDK_INT >= 26) {
            return 0;
        }
        int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(list);
        int i = 0;
        for (int i2 = 1; i2 < lastIndex; i2++) {
            if (C0FBA.LIZJ(list.get(i2).LIZ) == 0.0f) {
                i++;
            }
        }
        return i;
    }

    public static final void LIZLLL(List<C0FBA> list, List<Float> list2) {
        if (list2 == null) {
            if (list.size() < 2) {
                throw new IllegalArgumentException("colors must have length of at least 2 if colorStops is omitted.");
            }
        } else if (list.size() != list2.size()) {
            throw new IllegalArgumentException("colors and colorStops arguments must have equal length.");
        }
    }

    public static final int[] LIZIZ(int i, List list) {
        int i2;
        if (Build.VERSION.SDK_INT >= 26) {
            int size = list.size();
            int[] iArr = new int[size];
            for (int i3 = 0; i3 < size; i3++) {
                iArr[i3] = C0FB9.LJII(((C0FBA) list.get(i3)).LIZ);
            }
            return iArr;
        }
        int[] iArr2 = new int[list.size() + i];
        int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(list);
        int size2 = list.size();
        int i4 = 0;
        for (int i5 = 0; i5 < size2; i5++) {
            long j = ((C0FBA) list.get(i5)).LIZ;
            if (C0FBA.LIZJ(j) == 0.0f) {
                if (i5 == 0) {
                    i2 = i4 + 1;
                    iArr2[i4] = C0FB9.LJII(C0FBA.LIZIZ(((C0FBA) list.get(1)).LIZ, 0.0f));
                } else if (i5 == lastIndex) {
                    i2 = i4 + 1;
                    iArr2[i4] = C0FB9.LJII(C0FBA.LIZIZ(((C0FBA) list.get(i5 - 1)).LIZ, 0.0f));
                } else {
                    int i6 = i4 + 1;
                    iArr2[i4] = C0FB9.LJII(C0FBA.LIZIZ(((C0FBA) list.get(i5 - 1)).LIZ, 0.0f));
                    i4 = i6 + 1;
                    iArr2[i6] = C0FB9.LJII(C0FBA.LIZIZ(((C0FBA) list.get(i5 + 1)).LIZ, 0.0f));
                }
                i4 = i2;
            } else {
                iArr2[i4] = C0FB9.LJII(j);
                i4++;
            }
        }
        return iArr2;
    }

    public static final float[] LIZJ(int i, List list, List list2) {
        float fFloatValue;
        float fFloatValue2;
        float lastIndex;
        if (i == 0) {
            if (list != null) {
                return CollectionsKt___CollectionsKt.toFloatArray(list);
            }
            return null;
        }
        float[] fArr = new float[list2.size() + i];
        if (list != null) {
            fFloatValue = ((Number) list.get(0)).floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        fArr[0] = fFloatValue;
        int lastIndex2 = CollectionsKt__CollectionsKt.getLastIndex(list2);
        int i2 = 1;
        for (int i3 = 1; i3 < lastIndex2; i3++) {
            long j = ((C0FBA) list2.get(i3)).LIZ;
            if (list != null) {
                lastIndex = ((Number) list.get(i3)).floatValue();
            } else {
                lastIndex = i3 / CollectionsKt__CollectionsKt.getLastIndex(list2);
            }
            int i4 = i2 + 1;
            fArr[i2] = lastIndex;
            if (C0FBA.LIZJ(j) == 0.0f) {
                i2 = i4 + 1;
                fArr[i4] = lastIndex;
            } else {
                i2 = i4;
            }
        }
        if (list != null) {
            fFloatValue2 = ((Number) list.get(CollectionsKt__CollectionsKt.getLastIndex(list2))).floatValue();
        } else {
            fFloatValue2 = 1.0f;
        }
        fArr[i2] = fFloatValue2;
        return fArr;
    }
}
