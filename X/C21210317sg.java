package X;

import android.graphics.Rect;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.livesdk.gift.grouplive.component.dragger.DraggableContainerView;
import com.bytedance.android.livesdk.gift.grouplive.component.dragger.RegionId;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17sg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21210317sg implements InterfaceC21211917sw {
    public final DraggableContainerView LIZ;
    public final C21209317sW<C21210617sj> LIZIZ;
    public final InterfaceC21209517sY LIZJ;
    public C1478970oTs LIZLLL;
    public final Rect LJ;
    public Pair<? extends RegionId, C1478970oTs> LJFF;
    public Pair<? extends RegionId, C1478970oTs> LJI;
    public final PropertyOwner LJII;

    @Override // X.InterfaceC21211917sw
    public final void LIZ() {
        Pair<? extends RegionId, C1478970oTs> pair;
        this.LIZLLL = C21210517si.LIZ(this.LIZ);
        Iterator it = this.LIZIZ.LIZ.iterator();
        while (it.hasNext()) {
            C21210617sj c21210617sj = (C21210617sj) it.next();
            AnonymousClass0495.LIZ(c21210617sj.LIZJ, c21210617sj.LIZIZ);
        }
        AnonymousClass0495.LIZ(this.LJ, this.LIZ);
        Rect rect = this.LJ;
        Pair<C21210617sj, Rect> pairLIZLLL = LIZLLL(rect, rect);
        if (pairLIZLLL != null) {
            pair = TuplesKt.to(pairLIZLLL.getFirst().LIZ, pairLIZLLL.getFirst().LIZJ(pairLIZLLL.getSecond()));
        } else {
            pair = null;
        }
        this.LJFF = pair;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDragStart, startPosition=");
        sb.append(this.LJFF);
        C21223317um.LIZ("DragCallback", StringBuilderCache.release(sb));
        this.LJII.LIZJ(Boolean.TRUE);
        InterfaceC21209517sY interfaceC21209517sY = this.LIZJ;
        if (interfaceC21209517sY != null) {
            interfaceC21209517sY.LIZIZ(this.LJFF);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x008e  */
    @Override // X.InterfaceC21211917sw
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
            kotlin.Pair<? extends com.bytedance.android.livesdk.gift.grouplive.component.dragger.RegionId, X.0oTs> r0 = r5.LJI
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r3 = "DragCallback"
            X.C21223317um.LIZ(r3, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onDragStop, distance=("
            r1.append(r0)
            kotlin.Pair<? extends com.bytedance.android.livesdk.gift.grouplive.component.dragger.RegionId, X.0oTs> r0 = r5.LJFF
            r1.append(r0)
            java.lang.String r0 = ", "
            r1.append(r0)
            kotlin.Pair<? extends com.bytedance.android.livesdk.gift.grouplive.component.dragger.RegionId, X.0oTs> r0 = r5.LJI
            r1.append(r0)
            r4 = 41
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C21223317um.LIZ(r3, r0)
            kotlin.Pair<? extends com.bytedance.android.livesdk.gift.grouplive.component.dragger.RegionId, X.0oTs> r0 = r5.LJFF
            r2 = 0
            if (r0 == 0) goto L92
            java.lang.Object r1 = r0.getFirst()
        L4b:
            kotlin.Pair<? extends com.bytedance.android.livesdk.gift.grouplive.component.dragger.RegionId, X.0oTs> r0 = r5.LJI
            if (r0 == 0) goto L90
            java.lang.Object r0 = r0.getFirst()
        L53:
            if (r1 != r0) goto L8e
            kotlin.Pair<? extends com.bytedance.android.livesdk.gift.grouplive.component.dragger.RegionId, X.0oTs> r0 = r5.LJFF
            if (r0 == 0) goto L8c
            java.lang.Object r1 = r0.getSecond()
        L5d:
            kotlin.Pair<? extends com.bytedance.android.livesdk.gift.grouplive.component.dragger.RegionId, X.0oTs> r0 = r5.LJI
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
            X.C21223317um.LIZ(r3, r0)
            X.17sY r1 = r5.LIZJ
            if (r1 == 0) goto L8b
            kotlin.Pair<? extends com.bytedance.android.livesdk.gift.grouplive.component.dragger.RegionId, X.0oTs> r0 = r5.LJI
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
        throw new UnsupportedOperationException("Method not decompiled: X.C21210317sg.LIZIZ():void");
    }

    @Override // X.InterfaceC21211917sw
    public final void LIZJ(C1478970oTs offset) {
        boolean z;
        RegionId first;
        Intrinsics.checkNotNullParameter(offset, "offset");
        this.LIZLLL = C21210417sh.LJ(this.LIZLLL, offset);
        AnonymousClass0495.LIZ(this.LJ, this.LIZ);
        Rect rect = new Rect(this.LJ);
        C21210517si.LIZLLL(rect, C21210417sh.LJFF(this.LIZLLL));
        Pair<C21210617sj, Rect> pairLIZLLL = LIZLLL(this.LJ, rect);
        if (pairLIZLLL != null) {
            C21210617sj first2 = pairLIZLLL.getFirst();
            Rect second = pairLIZLLL.getSecond();
            C1478970oTs c1478970oTsLJII = C21210417sh.LJII(C21210517si.LIZIZ(second));
            C1478970oTs c1478970oTsLIZJ = first2.LIZJ(second);
            C21210517si.LJ(this.LIZ, c1478970oTsLJII);
            Pair<? extends RegionId, C1478970oTs> pair = TuplesKt.to(first2.LIZ, c1478970oTsLIZJ);
            Pair<? extends RegionId, C1478970oTs> pair2 = this.LJI;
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
                C21223317um.LIZ("DragCallback", StringBuilderCache.release(sb));
                InterfaceC21209517sY interfaceC21209517sY = this.LIZJ;
                if (interfaceC21209517sY != null) {
                    if (pair2 != null) {
                        pair2.getFirst();
                    }
                    interfaceC21209517sY.LIZJ(pair.getFirst());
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
        C21223317um.LIZ("DragCallback", sb2.toString());
    }

    public final Pair<C21210617sj, Rect> LIZLLL(Rect rect, Rect rect2) {
        float fLIZLLL = C21210417sh.LIZLLL(C21210417sh.LJII(C21210417sh.LIZJ(C21210517si.LIZIZ(rect2), C21210517si.LIZIZ(rect))));
        C21209317sW<C21210617sj> c21209317sW = this.LIZIZ;
        c21209317sW.getClass();
        Intrinsics.checkNotNullParameter(rect, "rect");
        HashSet hashSet = c21209317sW.LIZ;
        ArrayList arrayList = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((InterfaceC21209917sc) next).LIZ().contains(rect)) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        Object next2 = null;
        float f = Float.MIN_VALUE;
        Pair<C21210617sj, Rect> pair = null;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            C21210617sj c21210617sj = (C21210617sj) it2.next();
            if (c21210617sj.LIZJ.contains(rect2)) {
                pair = TuplesKt.to(c21210617sj, new Rect(rect2));
                break;
            }
            Rect rectLIZIZ = c21210617sj.LIZIZ(rect2);
            float fLJI = C21210417sh.LJI(C21210417sh.LIZJ(C21210517si.LIZIZ(rectLIZIZ), C21210517si.LIZIZ(rect)), r5) / fLIZLLL;
            if (fLJI > f) {
                pair = TuplesKt.to(c21210617sj, rectLIZIZ);
                f = fLJI;
            }
        }
        if (pair == null) {
            C1478970oTs c1478970oTsLJII = C21210417sh.LJII(C21210517si.LIZIZ(rect));
            HashSet hashSet2 = this.LIZIZ.LIZ;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(hashSet2, 10));
            Iterator it3 = hashSet2.iterator();
            while (it3.hasNext()) {
                C21210617sj c21210617sj2 = (C21210617sj) it3.next();
                arrayList2.add(TuplesKt.to(c21210617sj2, c21210617sj2.LIZIZ(rect)));
            }
            Iterator it4 = arrayList2.iterator();
            if (it4.hasNext()) {
                next2 = it4.next();
                if (it4.hasNext()) {
                    float fLIZ = C21210417sh.LIZ(c1478970oTsLJII, C21210417sh.LJII(C21210517si.LIZIZ((Rect) ((Pair) next2).getSecond())));
                    do {
                        Object next3 = it4.next();
                        float fLIZ2 = C21210417sh.LIZ(c1478970oTsLJII, C21210417sh.LJII(C21210517si.LIZIZ((Rect) ((Pair) next3).getSecond())));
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

    public C21210317sg(DraggableContainerView draggableView, C21209317sW regionManager, C21209217sV c21209217sV) {
        Intrinsics.checkNotNullParameter(draggableView, "draggableView");
        Intrinsics.checkNotNullParameter(regionManager, "regionManager");
        this.LIZ = draggableView;
        this.LIZIZ = regionManager;
        this.LIZJ = c21209217sV;
        this.LIZLLL = new C1478970oTs(0.0f, 0.0f);
        this.LJ = new Rect();
        this.LJII = new PropertyOwner(Boolean.FALSE);
    }
}
