package X;

import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pcj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC653060Pcj implements InterfaceC656740Pif {
    public final AbstractC654000PeF LIZ;
    public final ArrayList<C652880PcR> LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public final ArrayList<Function1<List<C652880PcR>, Unit>> LJFF;
    public final ArrayList<C652880PcR> LJI;
    public Integer LJII;
    public Integer LJIIIIZZ;

    @Override // X.InterfaceC656740Pif
    public final int LIZJ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC656740Pif
    public final List LIZLLL() {
        return this.LIZIZ;
    }

    public final void LJI() {
        Integer num = this.LJII;
        Integer num2 = this.LJIIIIZZ;
        if (num != null && num2 != null && num.intValue() >= 0 && num.intValue() < num2.intValue() && num2.intValue() > 0 && num2.intValue() < this.LJI.size()) {
            List<C652880PcR> listSubList = this.LJI.subList(num.intValue(), num2.intValue());
            Intrinsics.checkNotNullExpressionValue(listSubList, "subList(...)");
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(listSubList);
            this.LIZIZ.clear();
            this.LIZIZ.addAll(arrayList);
            ArrayList<C652880PcR> arrayList2 = this.LIZIZ;
            C652880PcR c652880PcR = new C652880PcR();
            c652880PcR.LIZ = 3;
            arrayList2.add(c652880PcR);
        }
    }

    public AbstractC653060Pcj(AbstractC654000PeF baseConfig) {
        Intrinsics.checkNotNullParameter(baseConfig, "baseConfig");
        this.LIZ = baseConfig;
        this.LIZIZ = new ArrayList<>();
        this.LJFF = new ArrayList<>();
        this.LJI = new ArrayList<>();
    }

    public final int LJFF(long j) {
        int size = this.LIZIZ.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            if (this.LIZIZ.get(i).LIZ == 0) {
                if (j < this.LIZIZ.get(0).LIZIZ) {
                    this.LIZLLL = 0;
                    break;
                }
                if (j < this.LIZIZ.get(i).LIZIZ && i > 0) {
                    int i2 = i - 1;
                    C652880PcR c652880PcR = (C652880PcR) KtvUtilsKt.LJJIJLIJ(i2, this.LIZIZ);
                    if (c652880PcR != null && c652880PcR.LIZ == 0) {
                        this.LIZLLL = i2;
                    } else {
                        this.LIZLLL = i;
                    }
                } else {
                    if (i == this.LIZIZ.size() - 1 && j >= this.LIZIZ.get(i).LIZIZ) {
                        this.LIZLLL = this.LIZIZ.size() - 1;
                        break;
                    }
                    if (i < this.LIZIZ.size() && j > this.LIZIZ.get(i).LIZIZ && j < this.LIZIZ.get(i).LIZJ) {
                        this.LIZLLL = i;
                    }
                }
            }
            i++;
        }
        return this.LIZLLL;
    }

    @Override // X.InterfaceC656740Pif
    public final void LIZ(int i, int i2) {
        this.LJII = Integer.valueOf(i);
        this.LJIIIIZZ = Integer.valueOf(i2);
        LJI();
    }
}
