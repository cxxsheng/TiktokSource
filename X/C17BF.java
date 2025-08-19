package X;

import com.bytedance.android.livesdk.model.RevSeiRegion;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* renamed from: X.17BF, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17BF {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:18:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static double LIZ(java.util.List r8) {
        /*
            java.lang.String r0 = "grids"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            boolean r0 = r8.isEmpty()
            if (r0 != 0) goto L57
            r0 = 0
            java.lang.Object r0 = r8.get(r0)
            if (r0 == 0) goto L57
            kotlin.ranges.IntRange r0 = kotlin.collections.CollectionsKt.getIndices(r8)
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r7 = r0.iterator()
        L1f:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L5a
            r0 = r7
            kotlin.collections.IntIterator r0 = (kotlin.collections.IntIterator) r0
            int r0 = r0.nextInt()
            java.lang.Object r2 = r8.get(r0)
            com.bytedance.android.livesdk.model.RevSeiRegion r2 = (com.bytedance.android.livesdk.model.RevSeiRegion) r2
            if (r2 == 0) goto L1f
            double r0 = r2.getWidth()
            float r5 = (float) r0
            double r0 = r2.getHeight()
            float r4 = (float) r0
            double r2 = r2.getY()
            r1 = 0
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 <= 0) goto L1f
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 <= 0) goto L1f
            double r0 = (double) r4
            double r2 = r2 + r0
            java.lang.Double r0 = java.lang.Double.valueOf(r2)
            if (r0 == 0) goto L1f
            r6.add(r0)
            goto L1f
        L57:
            r2 = 0
            goto L70
        L5a:
            java.util.List r1 = kotlin.collections.CollectionsKt.sorted(r6)
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L57
            java.lang.Object r0 = kotlin.collections.CollectionsKt.lastOrNull(r1)
            java.lang.Double r0 = (java.lang.Double) r0
            if (r0 == 0) goto L57
            double r2 = r0.doubleValue()
        L70:
            double r0 = LIZJ(r8)
            double r2 = r2 - r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C17BF.LIZ(java.util.List):double");
    }

    public static double LIZIZ(List grids) {
        Double d;
        Double dValueOf;
        Intrinsics.checkNotNullParameter(grids, "grids");
        if (grids.isEmpty() || grids.get(0) == null) {
            return 0.0d;
        }
        IntRange indices = CollectionsKt__CollectionsKt.getIndices(grids);
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = indices.iterator();
        while (it.hasNext()) {
            RevSeiRegion revSeiRegion = (RevSeiRegion) grids.get(((IntIterator) it).nextInt());
            if (revSeiRegion != null) {
                float width = (float) revSeiRegion.getWidth();
                float height = (float) revSeiRegion.getHeight();
                double x = revSeiRegion.getX();
                if (width > 0.0f && height > 0.0f && (dValueOf = Double.valueOf(x)) != null) {
                    arrayList.add(dValueOf);
                }
            }
        }
        List listSorted = CollectionsKt___CollectionsKt.sorted(arrayList);
        if (listSorted.isEmpty() || (d = (Double) CollectionsKt___CollectionsKt.firstOrNull(listSorted)) == null) {
            return 0.0d;
        }
        return d.doubleValue();
    }

    public static double LIZJ(List grids) {
        Double d;
        Double dValueOf;
        Intrinsics.checkNotNullParameter(grids, "grids");
        if (grids.isEmpty() || grids.get(0) == null) {
            return 0.0d;
        }
        IntRange indices = CollectionsKt__CollectionsKt.getIndices(grids);
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = indices.iterator();
        while (it.hasNext()) {
            RevSeiRegion revSeiRegion = (RevSeiRegion) grids.get(((IntIterator) it).nextInt());
            if (revSeiRegion != null) {
                float width = (float) revSeiRegion.getWidth();
                float height = (float) revSeiRegion.getHeight();
                double y = revSeiRegion.getY();
                if (width > 0.0f && height > 0.0f && (dValueOf = Double.valueOf(y)) != null) {
                    arrayList.add(dValueOf);
                }
            }
        }
        List listSorted = CollectionsKt___CollectionsKt.sorted(arrayList);
        if (listSorted.isEmpty() || (d = (Double) CollectionsKt___CollectionsKt.firstOrNull(listSorted)) == null) {
            return 0.0d;
        }
        return d.doubleValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static double LIZLLL(java.util.List r8) {
        /*
            java.lang.String r0 = "grids"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            boolean r0 = r8.isEmpty()
            if (r0 != 0) goto L57
            r0 = 0
            java.lang.Object r0 = r8.get(r0)
            if (r0 == 0) goto L57
            kotlin.ranges.IntRange r0 = kotlin.collections.CollectionsKt.getIndices(r8)
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r7 = r0.iterator()
        L1f:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L5a
            r0 = r7
            kotlin.collections.IntIterator r0 = (kotlin.collections.IntIterator) r0
            int r0 = r0.nextInt()
            java.lang.Object r2 = r8.get(r0)
            com.bytedance.android.livesdk.model.RevSeiRegion r2 = (com.bytedance.android.livesdk.model.RevSeiRegion) r2
            if (r2 == 0) goto L1f
            double r0 = r2.getWidth()
            float r5 = (float) r0
            double r0 = r2.getHeight()
            float r4 = (float) r0
            double r2 = r2.getX()
            r1 = 0
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 <= 0) goto L1f
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 <= 0) goto L1f
            double r0 = (double) r5
            double r2 = r2 + r0
            java.lang.Double r0 = java.lang.Double.valueOf(r2)
            if (r0 == 0) goto L1f
            r6.add(r0)
            goto L1f
        L57:
            r2 = 0
            goto L70
        L5a:
            java.util.List r1 = kotlin.collections.CollectionsKt.sorted(r6)
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L57
            java.lang.Object r0 = kotlin.collections.CollectionsKt.lastOrNull(r1)
            java.lang.Double r0 = (java.lang.Double) r0
            if (r0 == 0) goto L57
            double r2 = r0.doubleValue()
        L70:
            double r0 = LIZIZ(r8)
            double r2 = r2 - r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C17BF.LIZLLL(java.util.List):double");
    }
}
