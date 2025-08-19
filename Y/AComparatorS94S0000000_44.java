package Y;

import X.C19S5;
import X.C21622619cz;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* loaded from: classes40.dex */
public class AComparatorS94S0000000_44 implements Comparator {
    public final int $t;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return compare$0(this, obj, obj2);
            case 1:
                return compare$1(this, obj, obj2);
            default:
                return 0;
        }
    }

    public AComparatorS94S0000000_44(int i) {
        this.$t = i;
    }

    public static final int compare$0(AComparatorS94S0000000_44 aComparatorS94S0000000_44, Object obj, Object obj2) {
        C21622619cz c21622619cz = (C21622619cz) obj;
        C21622619cz c21622619cz2 = (C21622619cz) obj2;
        if (c21622619cz != null && c21622619cz2 != null) {
            if (c21622619cz.LIZIZ() >= c21622619cz2.LIZIZ()) {
                return 1;
            }
            return -1;
        }
        return 0;
    }

    public static final int compare$1(AComparatorS94S0000000_44 aComparatorS94S0000000_44, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C19S5) obj2).LIZ().getPriority()), Integer.valueOf(((C19S5) obj).LIZ().getPriority()));
    }
}
