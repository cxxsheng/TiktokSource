package X;

import Y.AComparatorS812S0100000_32;
import com.bytedance.android.livesdk.interactivity.barrage.widget.CarnivalDanmakuWidget;
import com.bytedance.android.livesdk.interactivity.common.utils.LimitQueue;
import com.bytedance.android.livesdk.interactivity.utils.CarnivalStatistics;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS445S0000000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0reS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1600850reS extends AbstractC1600840reR<C1600910reY> {
    public C1600980ref LIZ;
    public final C1600900reX LIZIZ;
    public final Queue<C1600910reY> LIZJ;
    public final Queue<C1600910reY> LIZLLL;
    public final Queue<C1600910reY> LJ;
    public final Queue<C1600910reY> LJFF;
    public int LJI;
    public int LJII;
    public final AComparatorS812S0100000_32 LJIIIIZZ;

    @Override // X.InterfaceC1601970rgG
    public final boolean LJFF() {
        return false;
    }

    @Override // X.AbstractC1600840reR
    public final void LIZ() {
        this.LIZJ.clear();
        this.LIZLLL.clear();
        this.LJ.clear();
        ((PriorityQueue) this.LJFF).clear();
    }

    @Override // X.AbstractC1600840reR
    public final void LIZJ(int i) {
        this.LJI = i;
    }

    @Override // X.AbstractC1600840reR
    public final void LIZIZ(C1600980ref newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        this.LIZ = newConfig;
        this.LIZIZ.LJ(newConfig);
        this.LJII = 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1600850reS(C1600980ref initialConfig) {
        Queue<C1600910reY> linkedList;
        Queue<C1600910reY> linkedList2;
        Queue<C1600910reY> linkedList3;
        super(initialConfig);
        C1601330rfE linePriorityStrategy = C1601330rfE.LIZ;
        Intrinsics.checkNotNullParameter(initialConfig, "initialConfig");
        Intrinsics.checkNotNullParameter(linePriorityStrategy, "linePriorityStrategy");
        this.LIZ = initialConfig;
        C1599140rbh value = C1599130rbg.LIZ.getValue();
        this.LIZIZ = new C1600900reX(initialConfig);
        if (value.LIZ.booleanValue()) {
            linkedList = new LimitQueue<>(value.LJ);
        } else {
            linkedList = new LinkedList<>();
        }
        this.LIZJ = linkedList;
        if (value.LIZ.booleanValue()) {
            linkedList2 = new LimitQueue<>(value.LJ);
        } else {
            linkedList2 = new LinkedList<>();
        }
        this.LIZLLL = linkedList2;
        if (value.LIZ.booleanValue()) {
            linkedList3 = new LimitQueue<>(value.LJFF);
        } else {
            linkedList3 = new LinkedList<>();
        }
        this.LJ = linkedList3;
        this.LJFF = new PriorityQueue(16, new AComparatorS812S0100000_32((Function2) AFLambdaS445S0000000_32.get$arr$(31), 14));
        this.LJI = 5;
        this.LJIIIIZZ = new AComparatorS812S0100000_32(this, 15);
        CarnivalStatistics carnivalStatistics = CarnivalStatistics.LIZ;
        ALambdaS916S0100000_32 aLambdaS916S0100000_32 = new ALambdaS916S0100000_32(this, 910);
        carnivalStatistics.getClass();
        if (C1599310rby.LIZ.getValue().booleanValue()) {
            aLambdaS916S0100000_32.invoke(carnivalStatistics);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1601970rgG
    public final void LJ(C1602240rgh runningDanmakuList, float f, Function0 nextPreparedDanmakuSupplier) {
        C1598820rbB c1598820rbB;
        Queue<C1600910reY> queue;
        Integer num;
        C1600910reY c1600910reY;
        AbstractC1600940reb abstractC1600940reb;
        C1600910reY c1600910reY2;
        AbstractC1600940reb abstractC1600940reb2;
        Intrinsics.checkNotNullParameter(runningDanmakuList, "runningDanmakuList");
        Intrinsics.checkNotNullParameter(nextPreparedDanmakuSupplier, "nextPreparedDanmakuSupplier");
        C1600980ref c1600980ref = this.LIZ;
        int i = c1600980ref.LIZ;
        int i2 = c1600980ref.LIZIZ;
        Iterator it = runningDanmakuList.iterator();
        while (true) {
            C1602230rgg c1602230rgg = (C1602230rgg) it;
            if (!c1602230rgg.hasNext()) {
                break;
            }
            C1600910reY c1600910reY3 = (C1600910reY) c1602230rgg.next();
            if (!this.LIZ.LJFF) {
                if (c1600910reY3.LIZJ() < 0.0f) {
                    c1602230rgg.remove();
                    AbstractC1600940reb abstractC1600940reb3 = c1600910reY3.LJ;
                    if (abstractC1600940reb3 != null) {
                        c1600910reY = abstractC1600940reb3.LJFF;
                    } else {
                        c1600910reY = null;
                    }
                    if (Intrinsics.areEqual(c1600910reY, c1600910reY3) && (abstractC1600940reb = c1600910reY3.LJ) != null) {
                        abstractC1600940reb.LJFF = null;
                    }
                } else {
                    c1600910reY3.LJIILIIL(f, this.LIZ.LJFF);
                    this.LIZIZ.LJFF(c1600910reY3.LJFF, c1600910reY3);
                }
            } else if (c1600910reY3.LIZ() > i) {
                c1602230rgg.remove();
                AbstractC1600940reb abstractC1600940reb4 = c1600910reY3.LJ;
                if (abstractC1600940reb4 != null) {
                    c1600910reY2 = abstractC1600940reb4.LJFF;
                } else {
                    c1600910reY2 = null;
                }
                if (Intrinsics.areEqual(c1600910reY2, c1600910reY3) && (abstractC1600940reb2 = c1600910reY3.LJ) != null) {
                    abstractC1600940reb2.LJFF = null;
                }
            } else {
                c1600910reY3.LJIILIIL(f, this.LIZ.LJFF);
                this.LIZIZ.LJFF(c1600910reY3.LJFF, c1600910reY3);
            }
        }
        Iterator<Integer> it2 = this.LIZIZ.LIZ(this.LJIIIIZZ).iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Integer next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            int iIntValue = next.intValue();
            if (this.LIZ.LIZJ * iIntValue <= i2) {
                if (iIntValue == 0) {
                    if (!this.LJFF.isEmpty()) {
                        C1600910reY c1600910reYRemove = this.LJFF.remove();
                        CarnivalStatistics.LIZ.getClass();
                        CarnivalStatistics.LIZJ++;
                        C1600900reX c1600900reX = this.LIZIZ;
                        Intrinsics.checkNotNull(c1600910reYRemove);
                        c1600900reX.LIZLLL(iIntValue, c1600910reYRemove);
                        Intrinsics.checkNotNull(c1600910reYRemove);
                        runningDanmakuList.add(c1600910reYRemove);
                        this.LJII++;
                    } else {
                        c1598820rbB = (C1598820rbB) nextPreparedDanmakuSupplier.invoke();
                    }
                } else {
                    c1598820rbB = (C1598820rbB) nextPreparedDanmakuSupplier.invoke();
                }
                if (c1598820rbB != null) {
                    int i3 = C1598980rbR.LIZ[c1598820rbB.LJIIIIZZ().ordinal()];
                    if (i3 != 1) {
                        if (i3 != 2) {
                            C1600430rdm c1600430rdm = (C1600430rdm) c1598820rbB.LIZIZ().LJ(C1600430rdm.class);
                            if (c1600430rdm != null && (num = c1600430rdm.d) != null && num.intValue() == 0) {
                                ((PriorityQueue) this.LJFF).add(c1598820rbB);
                            } else {
                                this.LJ.add(c1598820rbB);
                            }
                        } else {
                            this.LIZJ.add(c1598820rbB);
                        }
                    } else {
                        this.LIZLLL.add(c1598820rbB);
                    }
                }
                if (CarnivalDanmakuWidget.P && this.LJII >= this.LJI) {
                    if (!this.LIZJ.isEmpty()) {
                        queue = this.LIZJ;
                    } else {
                        queue = this.LIZLLL;
                    }
                    if (queue.size() > 0) {
                        C1600910reY c1600910reYRemove2 = queue.remove();
                        C1600430rdm c1600430rdm2 = (C1600430rdm) c1600910reYRemove2.LIZIZ().LJ(C1600430rdm.class);
                        if (c1600430rdm2 != null && Intrinsics.areEqual(c1600430rdm2.c, Boolean.TRUE)) {
                            C1600900reX c1600900reX2 = this.LIZIZ;
                            int size = c1600900reX2.LIZ.size() - 1;
                            Intrinsics.checkNotNull(c1600910reYRemove2);
                            c1600900reX2.LIZLLL(size, c1600910reYRemove2);
                        } else {
                            C1600900reX c1600900reX3 = this.LIZIZ;
                            Intrinsics.checkNotNull(c1600910reYRemove2);
                            c1600900reX3.LIZLLL(iIntValue, c1600910reYRemove2);
                        }
                        runningDanmakuList.add(c1600910reYRemove2);
                        this.LJII = 0;
                        if (this.LJ.isEmpty()) {
                            continue;
                        }
                    } else {
                        continue;
                    }
                } else if (this.LJ.size() > 0) {
                    C1600910reY c1600910reYRemove3 = this.LJ.remove();
                    C1600900reX c1600900reX4 = this.LIZIZ;
                    Intrinsics.checkNotNull(c1600910reYRemove3);
                    c1600900reX4.LIZLLL(iIntValue, c1600910reYRemove3);
                    runningDanmakuList.add(c1600910reYRemove3);
                    this.LJII++;
                    CarnivalStatistics.LIZ.getClass();
                    CarnivalStatistics.LIZJ++;
                    if (this.LJ.isEmpty() && this.LJFF.isEmpty() && this.LIZLLL.isEmpty()) {
                        return;
                    }
                } else {
                    continue;
                }
            } else {
                return;
            }
        }
    }
}
