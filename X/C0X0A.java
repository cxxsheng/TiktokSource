package X;

import android.view.WindowManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;

/* renamed from: X.0X0A, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X0A {
    public static final Set<Integer> LIZ = new LinkedHashSet();
    public static WindowManager LIZIZ;

    public static boolean LIZ(Set set, int i, Pair pair) {
        Integer num = (Integer) pair.getFirst();
        if (num != null) {
            int iIntValue = num.intValue();
            Integer num2 = (Integer) pair.getSecond();
            if (num2 != null) {
                int iIntValue2 = num2.intValue();
                if (!set.contains(Integer.valueOf(i))) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Integer.valueOf((((Number) it.next()).intValue() - iIntValue2) - iIntValue));
                    }
                    if (!arrayList.contains(Integer.valueOf(i))) {
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
                        Iterator it2 = set.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(Integer.valueOf(((Number) it2.next()).intValue() - iIntValue2));
                        }
                        if (!arrayList2.contains(Integer.valueOf(i))) {
                            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
                            Iterator it3 = set.iterator();
                            while (it3.hasNext()) {
                                arrayList3.add(Integer.valueOf(((Number) it3.next()).intValue() - iIntValue));
                            }
                            if (arrayList3.contains(Integer.valueOf(i))) {
                                return true;
                            }
                            return false;
                        }
                        return true;
                    }
                    return true;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0051 A[Catch: all -> 0x00cc, PHI: r1
      0x0051: PHI (r1v3 android.view.WindowManager) = (r1v2 android.view.WindowManager), (r1v10 android.view.WindowManager) binds: [B:5:0x001d, B:11:0x002e] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #2 {all -> 0x00cc, blocks: (B:4:0x001b, B:6:0x001f, B:8:0x0027, B:9:0x0029, B:22:0x0051, B:24:0x0057, B:26:0x005d, B:29:0x00aa, B:31:0x00b7, B:35:0x00c5), top: B:75:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x017b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C0X0B LIZIZ(android.app.Activity r16, int r17, int r18) {
        /*
            Method dump skipped, instructions count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0X0A.LIZIZ(android.app.Activity, int, int):X.0X0B");
    }
}
