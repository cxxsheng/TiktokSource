package X;

import androidx.recyclerview.widget.RecyclerView;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0uyw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1728870uyw extends RecyclerView.RecycledViewPool {
    public InterfaceC1728880uyx LIZ;
    public final Map<Integer, Long> LIZIZ = new LinkedHashMap();
    public final Map<Integer, Long> LIZJ = new LinkedHashMap();

    @Override // androidx.recyclerview.widget.RecyclerView.RecycledViewPool
    public final void factorInBindTime(int i, long j) {
        long jLongValue;
        super.factorInBindTime(i, j);
        InterfaceC1728880uyx interfaceC1728880uyx = this.LIZ;
        if (interfaceC1728880uyx != null) {
            interfaceC1728880uyx.LIZIZ(i, j);
        }
        Long l = (Long) ((LinkedHashMap) this.LIZIZ).get(Integer.valueOf(i));
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        this.LIZIZ.put(Integer.valueOf(i), Long.valueOf(runningAverage(jLongValue, j)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.RecycledViewPool
    public final void factorInCreateTime(int i, long j) {
        long jLongValue;
        super.factorInCreateTime(i, j);
        InterfaceC1728880uyx interfaceC1728880uyx = this.LIZ;
        if (interfaceC1728880uyx != null) {
            interfaceC1728880uyx.LIZ(i, j);
        }
        Long l = (Long) ((LinkedHashMap) this.LIZJ).get(Integer.valueOf(i));
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        this.LIZJ.put(Integer.valueOf(i), Long.valueOf(runningAverage(jLongValue, j)));
    }
}
