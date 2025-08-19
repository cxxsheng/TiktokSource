package Y;

import X.AbstractC2208801BQd;
import X.C2208781BQb;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* loaded from: classes42.dex */
public class AComparatorS821S0100000_46 implements Comparator {
    public final int $t;
    public Object l0;

    @Override // java.util.Comparator
    public final int compare(T t2, T t3) {
        switch (this.$t) {
            case 0:
                return compare$0(this, t2, t3);
            case 1:
                return compare$1(this, t2, t3);
            default:
                return 0;
        }
    }

    public AComparatorS821S0100000_46(C2208781BQb c2208781BQb, int i) {
        this.$t = i;
        this.l0 = c2208781BQb;
    }

    public static final int compare$0(AComparatorS821S0100000_46 aComparatorS821S0100000_46, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((C2208781BQb) aComparatorS821S0100000_46.l0).LIZ.get(((AbstractC2208801BQd) obj).LIZ), ((C2208781BQb) aComparatorS821S0100000_46.l0).LIZ.get(((AbstractC2208801BQd) obj2).LIZ));
    }

    public static final int compare$1(AComparatorS821S0100000_46 aComparatorS821S0100000_46, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((C2208781BQb) aComparatorS821S0100000_46.l0).LIZ.get(((AbstractC2208801BQd) obj).LIZ), ((C2208781BQb) aComparatorS821S0100000_46.l0).LIZ.get(((AbstractC2208801BQd) obj2).LIZ));
    }
}
