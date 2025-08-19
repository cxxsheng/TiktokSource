package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Aj1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C274760Aj1 {
    public static long LIZ;
    public static final List<Long> LIZIZ = new ArrayList();
    public static final List<Long> LIZJ = new ArrayList();

    @JvmStatic
    public static final Long LIZJ() {
        List listSorted;
        long jLongValue;
        List<Long> list = LIZIZ;
        if (!(!list.isEmpty()) || (listSorted = CollectionsKt___CollectionsKt.sorted(list)) == null) {
            return null;
        }
        if (listSorted.size() % 2 == 0) {
            jLongValue = (((Number) listSorted.get(listSorted.size() / 2)).longValue() + ((Number) listSorted.get((listSorted.size() - 1) / 2)).longValue()) / 2;
        } else {
            jLongValue = ((Number) listSorted.get(listSorted.size() / 2)).longValue();
        }
        return Long.valueOf(jLongValue);
    }

    @JvmStatic
    public static final long LIZ(int i) {
        if (i == 0) {
            return 0L;
        }
        List<Long> list = LIZJ;
        if (((ArrayList) list).isEmpty()) {
            return 0L;
        }
        List<Long> list2 = LIZIZ;
        if (((ArrayList) list2).isEmpty() || ((ArrayList) list).size() < i - 1) {
            return 0L;
        }
        int iMin = Math.min((((ArrayList) list).size() - i) + 1, ((ArrayList) list).size() - 1);
        return ((System.currentTimeMillis() - ((Number) ((ArrayList) list).get(iMin)).longValue()) + ((Number) ((ArrayList) list2).get(iMin)).longValue()) / Math.max(1, i);
    }

    @JvmStatic
    public static final float LIZIZ(int i, int i2) {
        if (i > 0 && ((ArrayList) LIZIZ).size() > i && i2 > 0) {
            int i3 = 0;
            int i4 = 0;
            long jLongValue = 0;
            int i5 = 0;
            int i6 = 0;
            while (true) {
                List<Long> list = LIZIZ;
                if (i3 < ((ArrayList) list).size()) {
                    if (i3 - i4 == i) {
                        long j = i2;
                        if (jLongValue / i <= j) {
                            if (((Number) ((ArrayList) list).get(i3)).longValue() <= j) {
                                i5++;
                            }
                            i6++;
                        }
                        jLongValue -= ((Number) ((ArrayList) list).get(i4)).longValue();
                        i4++;
                    }
                    jLongValue += ((Number) ((ArrayList) list).get(i3)).longValue();
                    i3++;
                } else {
                    return i5 / Math.max(1, i6);
                }
            }
        } else {
            return -1.0f;
        }
    }
}
