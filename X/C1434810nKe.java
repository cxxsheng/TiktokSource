package X;

import Y.AComparatorS78S0000000_25;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nKe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1434810nKe {
    public static final /* synthetic */ int LIZ = 0;

    public static List LJFF(List composerNodeList) {
        Intrinsics.checkNotNullParameter(composerNodeList, "composerNodeList");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(composerNodeList);
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS78S0000000_25(8));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((C1435700nM5) next).LJIIIZ) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }

    @JvmStatic
    public static final int LIZIZ(Sticker sticker, float f) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        return LIZ(sticker.getSmallItemConfig(), f);
    }

    @JvmStatic
    public static final float LIZJ(int i, Sticker sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        return LIZLLL(sticker.getSmallItemConfig(), i);
    }

    @JvmStatic
    public static final int LIZ(C1434790nKc c1434790nKc, float f) {
        int iLIZJ;
        int iLIZLLL;
        float f2;
        float f3;
        float f4;
        if (f == 0.0f) {
            return 0;
        }
        if (c1434790nKc != null) {
            iLIZJ = c1434790nKc.LIZJ();
            iLIZLLL = c1434790nKc.LIZLLL();
            if (iLIZLLL < 0) {
                if (f > 0.0f) {
                    f4 = 5000 / iLIZJ;
                } else {
                    f4 = (-5000) / iLIZLLL;
                }
                f2 = f * f4;
                f3 = 2;
            }
            return (int) (f2 / f3);
        }
        iLIZJ = 100;
        iLIZLLL = 0;
        f2 = f * 10000;
        f3 = iLIZJ - iLIZLLL;
        return (int) (f2 / f3);
    }

    @JvmStatic
    public static final float LIZLLL(C1434790nKc c1434790nKc, int i) {
        int iLIZJ;
        int iLIZLLL;
        double d;
        double d2;
        if (i == 0) {
            return 0.0f;
        }
        boolean z = false;
        if (c1434790nKc != null) {
            iLIZJ = c1434790nKc.LIZJ();
            iLIZLLL = c1434790nKc.LIZLLL();
            if (iLIZLLL < 0) {
                z = true;
            }
        } else {
            iLIZJ = 100;
            iLIZLLL = 0;
        }
        if (z) {
            if (i > 0) {
                d = iLIZJ * 1.0d;
                d2 = 5000.0d;
            } else {
                d = iLIZLLL * 1.0d;
                d2 = -5000.0d;
            }
            return (float) ((d / d2) * i * 2);
        }
        return (float) ((((iLIZJ - iLIZLLL) * 1.0d) / 10000.0d) * i);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x010b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0061 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C959620ayD LJ(java.util.List r9, boolean r10) {
        /*
            Method dump skipped, instructions count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1434810nKe.LJ(java.util.List, boolean):X.0ayD");
    }
}
