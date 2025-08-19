package X;

import com.bytedance.android.livesdk.interactivity.barrage.widget.CarnivalDanmakuWidget;
import com.bytedance.android.livesdk.interactivity.zdanmaku.attributes.DanmakuType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0reT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1600860reT extends AbstractC1600840reR<C1600910reY> {
    public C1600980ref LIZ;
    public final C1600900reX LIZIZ;
    public final List<C1600910reY> LIZJ;
    public final List<C1600910reY> LIZLLL;
    public int LJ;
    public int LJFF;
    public final C1600960red LJI;

    @Override // X.InterfaceC1601970rgG
    public final boolean LJFF() {
        return false;
    }

    @Override // X.AbstractC1600840reR
    public final void LIZ() {
        ((ArrayList) this.LIZJ).clear();
        ((ArrayList) this.LIZLLL).clear();
    }

    @Override // X.AbstractC1600840reR
    public final void LIZJ(int i) {
        this.LJ = i;
    }

    @Override // X.AbstractC1600840reR
    public final void LIZIZ(C1600980ref newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        this.LIZ = newConfig;
        this.LIZIZ.LJ(newConfig);
        this.LJFF = 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1600860reT(C1600980ref initialConfig) {
        super(initialConfig);
        C1601330rfE linePriorityStrategy = C1601330rfE.LIZ;
        Intrinsics.checkNotNullParameter(initialConfig, "initialConfig");
        Intrinsics.checkNotNullParameter(linePriorityStrategy, "linePriorityStrategy");
        this.LIZ = initialConfig;
        this.LIZIZ = new C1600900reX(initialConfig);
        this.LIZJ = new ArrayList();
        this.LIZLLL = new ArrayList();
        this.LJ = 5;
        this.LJI = new C1600960red(this, linePriorityStrategy);
    }

    @Override // X.InterfaceC1601970rgG
    public final void LJ(C1602240rgh runningDanmakuList, float f, Function0 nextPreparedDanmakuSupplier) {
        C1598820rbB c1598820rbB;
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
            C1600910reY c1600910reY = (C1600910reY) c1602230rgg.next();
            if (!this.LIZ.LJFF) {
                if (c1600910reY.LIZJ() < 0.0f) {
                    c1602230rgg.remove();
                } else {
                    c1600910reY.LJIILIIL(f, this.LIZ.LJFF);
                    this.LIZIZ.LJFF(c1600910reY.LJFF, c1600910reY);
                }
            } else if (c1600910reY.LIZ() > i) {
                c1602230rgg.remove();
            } else {
                c1600910reY.LJIILIIL(f, this.LIZ.LJFF);
                this.LIZIZ.LJFF(c1600910reY.LJFF, c1600910reY);
            }
        }
        C1600900reX c1600900reX = this.LIZIZ;
        C1600960red c1600960red = this.LJI;
        c1600960red.a = i;
        c1600960red.b = this.LIZ.LJI;
        Iterator<Integer> it2 = c1600900reX.LIZ(c1600960red).iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Integer next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            int iIntValue = next.intValue();
            if (this.LIZ.LIZJ * iIntValue <= i2 && (c1598820rbB = (C1598820rbB) nextPreparedDanmakuSupplier.invoke()) != null) {
                if (c1598820rbB.LJIIIIZZ() == DanmakuType.CarnivalEgg) {
                    ((ArrayList) this.LIZJ).add(c1598820rbB);
                } else {
                    ((ArrayList) this.LIZLLL).add(c1598820rbB);
                }
                if (CarnivalDanmakuWidget.P && this.LJFF >= this.LJ) {
                    if (((ArrayList) this.LIZJ).size() > 0) {
                        C1600910reY c1600910reY2 = (C1600910reY) ((ArrayList) this.LIZJ).remove(0);
                        C1600430rdm c1600430rdm = (C1600430rdm) c1598820rbB.LIZIZ().LJ(C1600430rdm.class);
                        if (c1600430rdm != null && Intrinsics.areEqual(c1600430rdm.c, Boolean.TRUE)) {
                            C1600900reX c1600900reX2 = this.LIZIZ;
                            c1600900reX2.LIZLLL(c1600900reX2.LIZ.size() - 1, c1600910reY2);
                        } else {
                            this.LIZIZ.LIZLLL(iIntValue, c1600910reY2);
                        }
                        runningDanmakuList.add(c1600910reY2);
                        this.LJFF = 0;
                    }
                } else if (((ArrayList) this.LIZLLL).size() > 0) {
                    C1600910reY c1600910reY3 = (C1600910reY) ((ArrayList) this.LIZLLL).remove(0);
                    this.LIZIZ.LIZLLL(iIntValue, c1600910reY3);
                    runningDanmakuList.add(c1600910reY3);
                    this.LJFF++;
                }
            } else {
                return;
            }
        }
    }
}
