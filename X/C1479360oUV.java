package X;

import android.graphics.Rect;
import com.bytedance.android.live.broadcast.drag.RegionId;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oUV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1479360oUV implements InterfaceC1479430oUc {
    public final C1479390oUY LIZ;
    public final C1479270oUM<C1479370oUW> LIZIZ;
    public final InterfaceC1479280oUN LIZJ;
    public C1479400oUZ LIZLLL;
    public final Rect LJ;
    public Pair<? extends RegionId, C1479400oUZ> LJFF;
    public Pair<? extends RegionId, C1479400oUZ> LJI;
    public final PropertyOwner LJII;

    @Override // X.InterfaceC1479430oUc
    public final void LIZ() {
        Pair<? extends RegionId, C1479400oUZ> pair;
        C1479390oUY c1479390oUY = this.LIZ;
        Intrinsics.checkNotNullParameter(c1479390oUY, "<this>");
        this.LIZLLL = new C1479400oUZ(c1479390oUY.getX(), c1479390oUY.getY());
        Iterator it = this.LIZIZ.LIZ.iterator();
        while (it.hasNext()) {
            C1479370oUW c1479370oUW = (C1479370oUW) it.next();
            C1479380oUX.LIZLLL(c1479370oUW.LIZJ, c1479370oUW.LIZIZ);
        }
        C1479380oUX.LIZLLL(this.LJ, this.LIZ);
        Rect rect = this.LJ;
        Pair<C1479370oUW, Rect> pairLIZLLL = LIZLLL(rect, rect);
        if (pairLIZLLL != null) {
            pair = TuplesKt.to(pairLIZLLL.getFirst().LIZ, pairLIZLLL.getFirst().LIZJ(pairLIZLLL.getSecond()));
        } else {
            pair = null;
        }
        this.LJFF = pair;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDragStart, startPosition=");
        sb.append(this.LJFF);
        ALogger.d("DraggableComponentCallback", StringBuilderCache.release(sb));
        this.LJII.LIZJ(Boolean.TRUE);
        InterfaceC1479280oUN interfaceC1479280oUN = this.LIZJ;
        if (interfaceC1479280oUN != null) {
            interfaceC1479280oUN.LIZIZ(this.LJFF);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x008e  */
    @Override // X.InterfaceC1479430oUc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            r5 = this;
            com.bytedance.android.live.core.arch.mvvm.PropertyOwner r1 = r5.LJII
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.LIZJ(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onDragStop, lastPosition="
            r1.append(r0)
            kotlin.Pair<? extends com.bytedance.android.live.broadcast.drag.RegionId, X.0oUZ> r0 = r5.LJI
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r3 = "DraggableComponentCallback"
            com.bytedance.android.live.core.log.ALogger.d(r3, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onDragStop, distance=("
            r1.append(r0)
            kotlin.Pair<? extends com.bytedance.android.live.broadcast.drag.RegionId, X.0oUZ> r0 = r5.LJFF
            r1.append(r0)
            java.lang.String r0 = ", "
            r1.append(r0)
            kotlin.Pair<? extends com.bytedance.android.live.broadcast.drag.RegionId, X.0oUZ> r0 = r5.LJI
            r1.append(r0)
            r4 = 41
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.live.core.log.ALogger.d(r3, r0)
            kotlin.Pair<? extends com.bytedance.android.live.broadcast.drag.RegionId, X.0oUZ> r0 = r5.LJFF
            r2 = 0
            if (r0 == 0) goto L92
            java.lang.Object r1 = r0.getFirst()
        L4b:
            kotlin.Pair<? extends com.bytedance.android.live.broadcast.drag.RegionId, X.0oUZ> r0 = r5.LJI
            if (r0 == 0) goto L90
            java.lang.Object r0 = r0.getFirst()
        L53:
            if (r1 != r0) goto L8e
            kotlin.Pair<? extends com.bytedance.android.live.broadcast.drag.RegionId, X.0oUZ> r0 = r5.LJFF
            if (r0 == 0) goto L8c
            java.lang.Object r1 = r0.getSecond()
        L5d:
            kotlin.Pair<? extends com.bytedance.android.live.broadcast.drag.RegionId, X.0oUZ> r0 = r5.LJI
            if (r0 == 0) goto L65
            java.lang.Object r2 = r0.getSecond()
        L65:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r0 == 0) goto L8e
            r2 = 0
        L6c:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onDragStop, hasPositionChange=("
            r1.append(r0)
            r1.append(r2)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.live.core.log.ALogger.d(r3, r0)
            X.0oUN r1 = r5.LIZJ
            if (r1 == 0) goto L8b
            kotlin.Pair<? extends com.bytedance.android.live.broadcast.drag.RegionId, X.0oUZ> r0 = r5.LJI
            r1.LIZ(r0)
        L8b:
            return
        L8c:
            r1 = r2
            goto L5d
        L8e:
            r2 = 1
            goto L6c
        L90:
            r0 = r2
            goto L53
        L92:
            r1 = r2
            goto L4b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1479360oUV.LIZIZ():void");
    }

    @Override // X.InterfaceC1479430oUc
    public final void LIZJ(C1479400oUZ offset) {
        boolean z;
        RegionId first;
        Intrinsics.checkNotNullParameter(offset, "offset");
        this.LIZLLL = C1479380oUX.LJII(this.LIZLLL, offset);
        C1479380oUX.LIZLLL(this.LJ, this.LIZ);
        Rect rect = new Rect(this.LJ);
        C1479380oUX.LJIIIZ(rect, C1479380oUX.LJIIIIZZ(this.LIZLLL));
        Pair<C1479370oUW, Rect> pairLIZLLL = LIZLLL(this.LJ, rect);
        if (pairLIZLLL != null) {
            C1479370oUW first2 = pairLIZLLL.getFirst();
            Rect second = pairLIZLLL.getSecond();
            C1479400oUZ c1479400oUZLJIIL = C1479380oUX.LJIIL(C1479380oUX.LIZIZ(second));
            C1479400oUZ c1479400oUZLIZJ = first2.LIZJ(second);
            C1479380oUX.LJIIJ(this.LIZ, c1479400oUZLJIIL);
            Pair<? extends RegionId, C1479400oUZ> pair = TuplesKt.to(first2.LIZ, c1479400oUZLIZJ);
            Pair<? extends RegionId, C1479400oUZ> pair2 = this.LJI;
            if (pair2 == null && (pair2 = this.LJFF) == null) {
                first = null;
            } else {
                first = pair2.getFirst();
            }
            if (first != pair.getFirst()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onDragMove, region Change, last:");
                sb.append(pair2);
                sb.append(", current:");
                sb.append(pair);
                ALogger.d("DraggableComponentCallback", StringBuilderCache.release(sb));
                InterfaceC1479280oUN interfaceC1479280oUN = this.LIZJ;
                if (interfaceC1479280oUN != null) {
                    if (pair2 != null) {
                        pair2.getFirst();
                    }
                    interfaceC1479280oUN.LIZJ(pair.getFirst());
                }
            }
            this.LJI = pair;
        }
        StringBuilder sb2 = new StringBuilder("onDragMove, real move = ");
        if (pairLIZLLL != null) {
            z = true;
        } else {
            z = false;
        }
        sb2.append(z);
        sb2.append(", lastPosition = ");
        sb2.append(this.LJI);
        ALogger.d("DraggableComponentCallback", sb2.toString());
    }

    public final Pair<C1479370oUW, Rect> LIZLLL(Rect rect, Rect rect2) {
        float fLJI = C1479380oUX.LJI(C1479380oUX.LJIIL(C1479380oUX.LJFF(C1479380oUX.LIZIZ(rect2), C1479380oUX.LIZIZ(rect))));
        C1479270oUM<C1479370oUW> c1479270oUM = this.LIZIZ;
        c1479270oUM.getClass();
        Intrinsics.checkNotNullParameter(rect, "rect");
        HashSet hashSet = c1479270oUM.LIZ;
        ArrayList arrayList = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((InterfaceC1479310oUQ) next).LIZ().contains(rect)) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        Object next2 = null;
        float f = Float.MIN_VALUE;
        Pair<C1479370oUW, Rect> pair = null;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            C1479370oUW c1479370oUW = (C1479370oUW) it2.next();
            if (c1479370oUW.LIZJ.contains(rect2)) {
                pair = TuplesKt.to(c1479370oUW, new Rect(rect2));
                break;
            }
            Rect rectLIZIZ = c1479370oUW.LIZIZ(rect2);
            float fLJIIJJI = C1479380oUX.LJIIJJI(C1479380oUX.LJFF(C1479380oUX.LIZIZ(rectLIZIZ), C1479380oUX.LIZIZ(rect)), r5) / fLJI;
            if (fLJIIJJI > f) {
                pair = TuplesKt.to(c1479370oUW, rectLIZIZ);
                f = fLJIIJJI;
            }
        }
        if (pair == null) {
            C1479400oUZ c1479400oUZLJIIL = C1479380oUX.LJIIL(C1479380oUX.LIZIZ(rect));
            HashSet hashSet2 = this.LIZIZ.LIZ;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(hashSet2, 10));
            Iterator it3 = hashSet2.iterator();
            while (it3.hasNext()) {
                C1479370oUW c1479370oUW2 = (C1479370oUW) it3.next();
                arrayList2.add(TuplesKt.to(c1479370oUW2, c1479370oUW2.LIZIZ(rect)));
            }
            Iterator it4 = arrayList2.iterator();
            if (it4.hasNext()) {
                next2 = it4.next();
                if (it4.hasNext()) {
                    float fLIZ = C1479380oUX.LIZ(c1479400oUZLJIIL, C1479380oUX.LJIIL(C1479380oUX.LIZIZ((Rect) ((Pair) next2).getSecond())));
                    do {
                        Object next3 = it4.next();
                        float fLIZ2 = C1479380oUX.LIZ(c1479400oUZLJIIL, C1479380oUX.LJIIL(C1479380oUX.LIZIZ((Rect) ((Pair) next3).getSecond())));
                        if (Float.compare(fLIZ, fLIZ2) > 0) {
                            next2 = next3;
                            fLIZ = fLIZ2;
                        }
                    } while (it4.hasNext());
                }
            }
            Pair pair2 = (Pair) next2;
            if (pair2 != null) {
                return TuplesKt.to(pair2.getFirst(), pair2.getSecond());
            }
            return pair;
        }
        return pair;
    }

    public C1479360oUV(C1479390oUY draggableView, C1479270oUM regionManager, C1479260oUL c1479260oUL) {
        Intrinsics.checkNotNullParameter(draggableView, "draggableView");
        Intrinsics.checkNotNullParameter(regionManager, "regionManager");
        this.LIZ = draggableView;
        this.LIZIZ = regionManager;
        this.LIZJ = c1479260oUL;
        this.LIZLLL = new C1479400oUZ(0.0f, 0.0f);
        this.LJ = new Rect();
        this.LJII = new PropertyOwner(Boolean.FALSE);
    }
}
