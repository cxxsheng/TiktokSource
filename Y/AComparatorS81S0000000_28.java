package Y;

import X.AbstractC1326990kWk;
import X.C1303730jvE;
import X.C1303860jvR;
import X.C1308060k2D;
import X.C1309740k4v;
import X.C1316590kFy;
import com.ss.android.ugc.aweme.profile.model.SchoolStruct;
import com.ss.android.ugc.aweme.teen.commonfeed.more.ui.TeenClickMoreFragment;
import java.util.Comparator;
import java.util.Map;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class AComparatorS81S0000000_28 implements Comparator {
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
            case 4:
                return compare$4(this, t2, t3);
            case 5:
                return compare$5(this, t2, t3);
            case 6:
                return compare$6(this, t2, t3);
            case 7:
                return compare$7(this, t2, t3);
            case 8:
                return compare$8(this, t2, t3);
            case 9:
                return compare$9(this, t2, t3);
            default:
                return 0;
        }
    }

    public AComparatorS81S0000000_28(int i) {
        this.$t = i;
    }

    public static final int compare$6(AComparatorS81S0000000_28 aComparatorS81S0000000_28, Object obj, Object obj2) {
        return ((C1303860jvR) obj).LJ - ((C1303860jvR) obj2).LJ;
    }

    public static final int compare$8(AComparatorS81S0000000_28 aComparatorS81S0000000_28, Object obj, Object obj2) {
        return ((C1303730jvE) obj).LJ - ((C1303730jvE) obj2).LJ;
    }

    public static final int compare$0(AComparatorS81S0000000_28 aComparatorS81S0000000_28, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((C1316590kFy) obj).LIZLLL()), Long.valueOf(((C1316590kFy) obj2).LIZLLL()));
    }

    public static final int compare$1(AComparatorS81S0000000_28 aComparatorS81S0000000_28, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((C1316590kFy) obj).LIZLLL()), Long.valueOf(((C1316590kFy) obj2).LIZLLL()));
    }

    public static final int compare$2(AComparatorS81S0000000_28 aComparatorS81S0000000_28, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((C1316590kFy) obj).LIZLLL()), Long.valueOf(((C1316590kFy) obj2).LIZLLL()));
    }

    public static final int compare$3(AComparatorS81S0000000_28 aComparatorS81S0000000_28, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((C1316590kFy) obj).LIZLLL()), Long.valueOf(((C1316590kFy) obj2).LIZLLL()));
    }

    public static final int compare$4(AComparatorS81S0000000_28 aComparatorS81S0000000_28, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((AbstractC1326990kWk) obj).LIZJ().left), Integer.valueOf(((AbstractC1326990kWk) obj2).LIZJ().left));
    }

    public static final int compare$5(AComparatorS81S0000000_28 aComparatorS81S0000000_28, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Boolean.valueOf(!((SchoolStruct.School) obj).LIZIZ()), Boolean.valueOf(!((SchoolStruct.School) obj2).LIZIZ()));
    }

    public static final int compare$7(AComparatorS81S0000000_28 aComparatorS81S0000000_28, Object obj, Object obj2) {
        C1309740k4v c1309740k4v = TeenClickMoreFragment.Companion;
        c1309740k4v.getClass();
        Map<String, Integer> map = TeenClickMoreFragment.behaviorPriority;
        Integer num = map.get(obj);
        c1309740k4v.getClass();
        return ComparisonsKt__ComparisonsKt.compareValues(num, map.get(obj2));
    }

    public static final int compare$9(AComparatorS81S0000000_28 aComparatorS81S0000000_28, Object obj, Object obj2) {
        C1308060k2D lhs = (C1308060k2D) obj;
        C1308060k2D rhs = (C1308060k2D) obj2;
        Intrinsics.checkNotNullParameter(lhs, "lhs");
        Intrinsics.checkNotNullParameter(rhs, "rhs");
        return lhs.LIZ - rhs.LIZ;
    }
}
