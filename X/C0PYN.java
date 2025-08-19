package X;

import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.LinkedList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PYN, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PYN {
    public final Function1<? super Integer, Unit> LIZ;
    public List<C652880PcR> LIZIZ;
    public Integer LIZJ;
    public long LIZLLL;
    public final long LJ;
    public final int LJFF;
    public final LinkedList<Integer> LJI;

    public C0PYN(Function1<? super Integer, Unit> countDownCallback) {
        Intrinsics.checkNotNullParameter(countDownCallback, "countDownCallback");
        this.LIZ = countDownCallback;
        this.LIZLLL = -1L;
        this.LJ = PageSessionHandleDelay.DEFAULT;
        this.LJFF = ((int) PageSessionHandleDelay.DEFAULT) / 1000;
        this.LJI = new LinkedList<>();
    }

    public final void LIZ(long j) {
        Integer num = this.LIZJ;
        if (num == null) {
            return;
        }
        long jIntValue = num.intValue();
        if (j < jIntValue) {
            return;
        }
        long j2 = j - jIntValue;
        long j3 = 1000;
        Long lValueOf = Long.valueOf(j2 / j3);
        if (lValueOf.longValue() != this.LIZLLL && 1 != 0) {
            long jLongValue = lValueOf.longValue();
            long j4 = 0;
            if (jLongValue >= 0) {
                j4 = jLongValue;
            }
            if (jLongValue * j3 >= this.LJ) {
                this.LIZ.invoke(null);
                if (this.LJI.isEmpty()) {
                    this.LIZ.invoke(-1);
                }
                this.LIZJ = this.LJI.poll();
                this.LIZLLL = -1L;
                return;
            }
            this.LIZLLL = j4;
            this.LIZ.invoke(Integer.valueOf(this.LJFF - ((int) j4)));
        }
    }
}
