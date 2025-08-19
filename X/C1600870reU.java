package X;

import java.util.Iterator;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0reU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1600870reU implements InterfaceC1601970rgG<C1600910reY> {
    public C1600670reA LIZ;
    public final C1600920reZ LIZIZ;

    @Override // X.InterfaceC1601970rgG
    public final boolean LJFF() {
        return false;
    }

    public final void LIZ() {
        Iterator<AbstractC1600940reb> it = this.LIZIZ.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJFF = null;
        }
    }

    public C1600870reU(C1600670reA danmakuConfig) {
        Intrinsics.checkNotNullParameter(danmakuConfig, "danmakuConfig");
        this.LIZ = danmakuConfig;
        this.LIZIZ = new C1600920reZ(danmakuConfig);
    }

    @Override // X.InterfaceC1601970rgG
    public final void LJ(C1602240rgh runningDanmakuList, float f, Function0 nextPreparedDanmakuSupplier) {
        C1600910reY c1600910reY;
        AbstractC1600940reb abstractC1600940reb;
        Intrinsics.checkNotNullParameter(runningDanmakuList, "runningDanmakuList");
        Intrinsics.checkNotNullParameter(nextPreparedDanmakuSupplier, "nextPreparedDanmakuSupplier");
        Iterator it = runningDanmakuList.iterator();
        while (true) {
            C1602230rgg c1602230rgg = (C1602230rgg) it;
            if (!c1602230rgg.hasNext()) {
                break;
            }
            C1600910reY c1600910reY2 = (C1600910reY) c1602230rgg.next();
            if (c1600910reY2.LIZJ() < 0.0f) {
                c1602230rgg.remove();
                this.LIZIZ.getClass();
                AbstractC1600940reb abstractC1600940reb2 = c1600910reY2.LJ;
                if (abstractC1600940reb2 != null) {
                    c1600910reY = abstractC1600940reb2.LJFF;
                } else {
                    c1600910reY = null;
                }
                if (Intrinsics.areEqual(c1600910reY, c1600910reY2) && (abstractC1600940reb = c1600910reY2.LJ) != null) {
                    abstractC1600940reb.LJFF = null;
                }
            } else {
                c1600910reY2.LIZLLL((-f) * this.LIZ.LJI, 0.0f);
                this.LIZIZ.getClass();
                C1600920reZ.LIZ(c1600910reY2);
            }
        }
        C1600920reZ c1600920reZ = this.LIZIZ;
        c1600920reZ.LIZJ.clear();
        Iterator<AbstractC1600940reb> it2 = c1600920reZ.LIZIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            AbstractC1600940reb next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            AbstractC1600940reb abstractC1600940reb3 = next;
            if (abstractC1600940reb3.LIZIZ) {
                C1600910reY c1600910reY3 = abstractC1600940reb3.LJFF;
                if (c1600910reY3 == null) {
                    c1600920reZ.LIZJ.add(Integer.valueOf(abstractC1600940reb3.LIZ));
                } else {
                    float fLIZJ = c1600910reY3.LIZJ();
                    C1600670reA c1600670reA = c1600920reZ.LIZ;
                    if (fLIZJ + c1600670reA.LJFF < c1600670reA.LIZIZ) {
                        c1600920reZ.LIZJ.add(Integer.valueOf(abstractC1600940reb3.LIZ));
                    }
                }
            }
        }
        CollectionsKt__MutableCollectionsJVMKt.sortWith(c1600920reZ.LIZJ, c1600920reZ.LIZLLL);
        Iterator<Integer> it3 = c1600920reZ.LIZJ.iterator();
        Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
        while (it3.hasNext()) {
            Integer next2 = it3.next();
            Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
            int iIntValue = next2.intValue();
            C1600910reY c1600910reY4 = (C1600910reY) nextPreparedDanmakuSupplier.invoke();
            if (c1600910reY4 != null) {
                C1600920reZ c1600920reZ2 = this.LIZIZ;
                c1600920reZ2.getClass();
                AbstractC1600940reb abstractC1600940reb4 = (AbstractC1600940reb) CollectionsKt___CollectionsKt.getOrNull(c1600920reZ2.LIZIZ, iIntValue);
                if (abstractC1600940reb4 != null && abstractC1600940reb4.LIZIZ) {
                    c1600910reY4.LJ(r4.LIZIZ, iIntValue * (c1600920reZ2.LIZ.LIZLLL + r4.LJ));
                    c1600910reY4.LJFF = iIntValue;
                    c1600910reY4.LJ = abstractC1600940reb4;
                    C1600920reZ.LIZ(c1600910reY4);
                } else {
                    C637200OsF.LIZIZ("targetLine is null or !enable");
                }
                runningDanmakuList.add(c1600910reY4);
            } else {
                return;
            }
        }
    }
}
