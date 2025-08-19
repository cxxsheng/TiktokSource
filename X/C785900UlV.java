package X;

import Y.AComparatorS72S0000000_19;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UlV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C785900UlV {
    public final float LIZ;
    public final List<C785880UlT> LIZIZ;
    public float LIZJ;

    public final void LIZ() {
        List<C785880UlT> list = this.LIZIZ;
        if (list.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(list, new AComparatorS72S0000000_19(54));
        }
        ArrayList arrayList = new ArrayList();
        float f = 0.0f;
        for (C785880UlT c785880UlT : this.LIZIZ) {
            if (!arrayList.isEmpty() && c785880UlT.LIZIZ + f <= this.LIZ) {
                C785880UlT c785880UlT2 = (C785880UlT) CollectionsKt___CollectionsKt.last((List) arrayList);
                float f2 = c785880UlT2.LIZ;
                float f3 = c785880UlT2.LIZIZ;
                float f4 = c785880UlT.LIZ;
                float f5 = c785880UlT.LIZIZ;
                c785880UlT2.LIZ = ((f2 * f3) + (f4 * f5)) / (f3 + f5);
                c785880UlT2.LIZIZ = f3 + f5;
                f += c785880UlT.LIZIZ;
            } else {
                arrayList.add(c785880UlT);
                f = c785880UlT.LIZIZ;
            }
        }
        this.LIZIZ.clear();
        this.LIZIZ.addAll(arrayList);
    }

    public C785900UlV(List centroids) {
        Intrinsics.checkNotNullParameter(centroids, "centroids");
        this.LIZ = 100.0f;
        this.LIZIZ = centroids;
        Iterator it = centroids.iterator();
        float f = 0.0f;
        while (it.hasNext()) {
            f += ((C785880UlT) it.next()).LIZIZ;
        }
        this.LIZJ = f;
    }

    public final float LIZIZ(float f) {
        if (this.LIZIZ.isEmpty()) {
            return Float.NaN;
        }
        float f2 = f * this.LIZJ;
        double d = 0.0d;
        for (C785880UlT c785880UlT : this.LIZIZ) {
            d += c785880UlT.LIZIZ;
            if (d >= f2) {
                return c785880UlT.LIZ;
            }
        }
        return ((C785880UlT) CollectionsKt___CollectionsKt.last((List) this.LIZIZ)).LIZ;
    }
}
