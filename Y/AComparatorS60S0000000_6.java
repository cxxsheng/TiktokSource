package Y;

import X.C0CI6;
import X.C295450BbI;
import X.C296060BcH;
import X.InterfaceC295390BbC;
import X.InterfaceC295990BcA;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* loaded from: classes52.dex */
public class AComparatorS60S0000000_6 implements Comparator {
    public final int $t;

    @Override // java.util.Comparator
    public final int compare(T t2, T t3) {
        switch (this.$t) {
            case 0:
                return compare$0(this, t2, t3);
            case 1:
                return compare$1(this, t2, t3);
            case 2:
                return compare$2(this, t2, t3);
            case 3:
                return compare$3(this, t2, t3);
            default:
                return 0;
        }
    }

    public AComparatorS60S0000000_6(int i) {
        this.$t = i;
    }

    public static final int compare$0(AComparatorS60S0000000_6 aComparatorS60S0000000_6, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((C0CI6) obj2).LIZ.getFanTicket()), Long.valueOf(((C0CI6) obj).LIZ.getFanTicket()));
    }

    public static final int compare$1(AComparatorS60S0000000_6 aComparatorS60S0000000_6, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((C0CI6) obj2).LIZ.getFanTicket()), Long.valueOf(((C0CI6) obj).LIZ.getFanTicket()));
    }

    public static final int compare$2(AComparatorS60S0000000_6 aComparatorS60S0000000_6, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(C296060BcH.LIZJ(((InterfaceC295990BcA) obj).LIZIZ())), Integer.valueOf(C296060BcH.LIZJ(((InterfaceC295990BcA) obj2).LIZIZ())));
    }

    public static final int compare$3(AComparatorS60S0000000_6 aComparatorS60S0000000_6, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(C295450BbI.LIZJ(((InterfaceC295390BbC) obj).LIZIZ())), Integer.valueOf(C295450BbI.LIZJ(((InterfaceC295390BbC) obj2).LIZIZ())));
    }
}
