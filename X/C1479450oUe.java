package X;

import android.graphics.Rect;
import com.bytedance.android.live.componentsmarket.impl.components.draggablecomponent.dragger.DraggableContainerView;
import com.bytedance.android.live.componentsmarket.impl.components.draggablecomponent.dragger.RegionId;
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

/* renamed from: X.0oUe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1479450oUe implements InterfaceC1479600oUt {
    public final DraggableContainerView LIZ;
    public final C1479520oUl<C1479460oUf> LIZIZ;
    public final InterfaceC1479490oUi LIZJ;
    public C1479400oUZ LIZLLL;
    public final Rect LJ;
    public Pair<? extends RegionId, C1479400oUZ> LJFF;
    public Pair<? extends RegionId, C1479400oUZ> LJI;
    public final PropertyOwner LJII;

    @Override // X.InterfaceC1479600oUt
    public final void LIZ() {
        Pair<? extends RegionId, C1479400oUZ> pair;
        DraggableContainerView draggableContainerView = this.LIZ;
        Intrinsics.checkNotNullParameter(draggableContainerView, "<this>");
        this.LIZLLL = new C1479400oUZ(draggableContainerView.getX(), draggableContainerView.getY());
        Iterator it = this.LIZIZ.LIZ.iterator();
        while (it.hasNext()) {
            C1479460oUf c1479460oUf = (C1479460oUf) it.next();
            C1479380oUX.LIZLLL(c1479460oUf.LIZJ, c1479460oUf.LIZIZ);
        }
        C1479380oUX.LIZLLL(this.LJ, this.LIZ);
        Rect rect = this.LJ;
        Pair<C1479460oUf, Rect> pairLIZLLL = LIZLLL(rect, rect);
        if (pairLIZLLL != null) {
            pair = TuplesKt.to(pairLIZLLL.getFirst().LIZ, pairLIZLLL.getFirst().LIZJ(pairLIZLLL.getSecond()));
        } else {
            pair = null;
        }
        this.LJFF = pair;
        ALogger.d("DraggableComponentCallback", new InterfaceC212618182j() { // from class: X.0oUj
            @Override // X.InterfaceC212618182j
            public final String generate() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onDragStart, startPosition=");
                sb.append(this.LIZ.LJFF);
                return StringBuilderCache.release(sb);
            }
        });
        this.LJII.LIZJ(Boolean.TRUE);
        InterfaceC1479490oUi interfaceC1479490oUi = this.LIZJ;
        if (interfaceC1479490oUi != null) {
            interfaceC1479490oUi.LIZIZ(this.LJFF);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0057  */
    @Override // X.InterfaceC1479600oUt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            r4 = this;
            com.bytedance.android.live.core.arch.mvvm.PropertyOwner r1 = r4.LJII
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.LIZJ(r0)
            X.0oUk r0 = new X.0oUk
            r0.<init>()
            java.lang.String r3 = "DraggableComponentCallback"
            com.bytedance.android.live.core.log.ALogger.d(r3, r0)
            X.0oUh r0 = new X.0oUh
            r0.<init>()
            com.bytedance.android.live.core.log.ALogger.d(r3, r0)
            kotlin.Pair<? extends com.bytedance.android.live.componentsmarket.impl.components.draggablecomponent.dragger.RegionId, X.0oUZ> r0 = r4.LJFF
            r2 = 0
            if (r0 == 0) goto L5b
            java.lang.Object r1 = r0.getFirst()
        L22:
            kotlin.Pair<? extends com.bytedance.android.live.componentsmarket.impl.components.draggablecomponent.dragger.RegionId, X.0oUZ> r0 = r4.LJI
            if (r0 == 0) goto L59
            java.lang.Object r0 = r0.getFirst()
        L2a:
            if (r1 != r0) goto L57
            kotlin.Pair<? extends com.bytedance.android.live.componentsmarket.impl.components.draggablecomponent.dragger.RegionId, X.0oUZ> r0 = r4.LJFF
            if (r0 == 0) goto L55
            java.lang.Object r1 = r0.getSecond()
        L34:
            kotlin.Pair<? extends com.bytedance.android.live.componentsmarket.impl.components.draggablecomponent.dragger.RegionId, X.0oUZ> r0 = r4.LJI
            if (r0 == 0) goto L3c
            java.lang.Object r2 = r0.getSecond()
        L3c:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r0 == 0) goto L57
            r1 = 0
        L43:
            X.0Fr3 r0 = new X.0Fr3
            r0.<init>()
            com.bytedance.android.live.core.log.ALogger.d(r3, r0)
            X.0oUi r1 = r4.LIZJ
            if (r1 == 0) goto L54
            kotlin.Pair<? extends com.bytedance.android.live.componentsmarket.impl.components.draggablecomponent.dragger.RegionId, X.0oUZ> r0 = r4.LJI
            r1.LIZ(r0)
        L54:
            return
        L55:
            r1 = r2
            goto L34
        L57:
            r1 = 1
            goto L43
        L59:
            r0 = r2
            goto L2a
        L5b:
            r1 = r2
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1479450oUe.LIZIZ():void");
    }

    @Override // X.InterfaceC1479600oUt
    public final void LIZJ(C1479400oUZ offset) {
        RegionId first;
        Intrinsics.checkNotNullParameter(offset, "offset");
        this.LIZLLL = C1479380oUX.LJII(this.LIZLLL, offset);
        C1479380oUX.LIZLLL(this.LJ, this.LIZ);
        Rect rect = new Rect(this.LJ);
        C1479380oUX.LJIIIZ(rect, C1479380oUX.LJIIIIZZ(this.LIZLLL));
        final Pair<C1479460oUf, Rect> pairLIZLLL = LIZLLL(this.LJ, rect);
        if (pairLIZLLL != null) {
            C1479460oUf first2 = pairLIZLLL.getFirst();
            Rect second = pairLIZLLL.getSecond();
            C1479400oUZ c1479400oUZLJIIL = C1479380oUX.LJIIL(C1479380oUX.LIZIZ(second));
            C1479400oUZ c1479400oUZLIZJ = first2.LIZJ(second);
            C1479380oUX.LJIIJ(this.LIZ, c1479400oUZLJIIL);
            final Pair<? extends RegionId, C1479400oUZ> pair = TuplesKt.to(first2.LIZ, c1479400oUZLIZJ);
            final Pair<? extends RegionId, C1479400oUZ> pair2 = this.LJI;
            if (pair2 == null && (pair2 = this.LJFF) == null) {
                first = null;
            } else {
                first = pair2.getFirst();
            }
            if (first != pair.getFirst()) {
                ALogger.d("DraggableComponentCallback", new InterfaceC212618182j() { // from class: X.0oUd
                    @Override // X.InterfaceC212618182j
                    public final String generate() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onDragMove, region Change, last:");
                        sb.append(pair2);
                        sb.append(", current:");
                        sb.append(pair);
                        return StringBuilderCache.release(sb);
                    }
                });
                InterfaceC1479490oUi interfaceC1479490oUi = this.LIZJ;
                if (interfaceC1479490oUi != null) {
                    if (pair2 != null) {
                        pair2.getFirst();
                    }
                    interfaceC1479490oUi.LIZJ(pair.getFirst());
                }
            }
            this.LJI = pair;
        }
        ALogger.d("DraggableComponentCallback", new InterfaceC212618182j() { // from class: X.0oUg
            @Override // X.InterfaceC212618182j
            public final String generate() {
                boolean z;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onDragMove, real move = ");
                if (pairLIZLLL != null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                sb.append(", lastPosition = ");
                sb.append(this.LJI);
                return StringBuilderCache.release(sb);
            }
        });
    }

    public final Pair<C1479460oUf, Rect> LIZLLL(Rect rect, Rect rect2) {
        float fLJI = C1479380oUX.LJI(C1479380oUX.LJIIL(C1479380oUX.LJFF(C1479380oUX.LIZIZ(rect2), C1479380oUX.LIZIZ(rect))));
        C1479520oUl<C1479460oUf> c1479520oUl = this.LIZIZ;
        c1479520oUl.getClass();
        Intrinsics.checkNotNullParameter(rect, "rect");
        HashSet hashSet = c1479520oUl.LIZ;
        ArrayList arrayList = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((InterfaceC1479530oUm) next).LIZ().contains(rect)) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        Object next2 = null;
        float f = Float.MIN_VALUE;
        Pair<C1479460oUf, Rect> pair = null;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            C1479460oUf c1479460oUf = (C1479460oUf) it2.next();
            if (c1479460oUf.LIZJ.contains(rect2)) {
                pair = TuplesKt.to(c1479460oUf, new Rect(rect2));
                break;
            }
            Rect rectLIZIZ = c1479460oUf.LIZIZ(rect2);
            float fLJIIJJI = C1479380oUX.LJIIJJI(C1479380oUX.LJFF(C1479380oUX.LIZIZ(rectLIZIZ), C1479380oUX.LIZIZ(rect)), r5) / fLJI;
            if (fLJIIJJI > f) {
                pair = TuplesKt.to(c1479460oUf, rectLIZIZ);
                f = fLJIIJJI;
            }
        }
        if (pair == null) {
            C1479400oUZ c1479400oUZLJIIL = C1479380oUX.LJIIL(C1479380oUX.LIZIZ(rect));
            HashSet hashSet2 = this.LIZIZ.LIZ;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(hashSet2, 10));
            Iterator it3 = hashSet2.iterator();
            while (it3.hasNext()) {
                C1479460oUf c1479460oUf2 = (C1479460oUf) it3.next();
                arrayList2.add(TuplesKt.to(c1479460oUf2, c1479460oUf2.LIZIZ(rect)));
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

    public C1479450oUe(DraggableContainerView draggableView, C1479520oUl regionManager, C1479570oUq c1479570oUq) {
        Intrinsics.checkNotNullParameter(draggableView, "draggableView");
        Intrinsics.checkNotNullParameter(regionManager, "regionManager");
        this.LIZ = draggableView;
        this.LIZIZ = regionManager;
        this.LIZJ = c1479570oUq;
        this.LIZLLL = new C1479400oUZ(0.0f, 0.0f);
        this.LJ = new Rect();
        this.LJII = new PropertyOwner(Boolean.FALSE);
    }
}
