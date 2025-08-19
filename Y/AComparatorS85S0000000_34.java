package Y;

import X.C1723530uqK;
import X.C1738170vDw;
import X.C1743830vN4;
import com.bytedance.im.core.model.Member;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.ServiceComponentSingleConf;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* loaded from: classes29.dex */
public class AComparatorS85S0000000_34 implements Comparator {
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
            default:
                return 0;
        }
    }

    public AComparatorS85S0000000_34(int i) {
        this.$t = i;
    }

    public static final int compare$0(AComparatorS85S0000000_34 aComparatorS85S0000000_34, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((ServiceComponentSingleConf) obj).LJIIIIZZ(), ((ServiceComponentSingleConf) obj2).LJIIIIZZ());
    }

    public static final int compare$1(AComparatorS85S0000000_34 aComparatorS85S0000000_34, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((ServiceComponentSingleConf) obj).LJIIIIZZ(), ((ServiceComponentSingleConf) obj2).LJIIIIZZ());
    }

    public static final int compare$2(AComparatorS85S0000000_34 aComparatorS85S0000000_34, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((C1743830vN4) obj).LIZ.LIZ.create_time, ((C1743830vN4) obj2).LIZ.LIZ.create_time);
    }

    public static final int compare$4(AComparatorS85S0000000_34 aComparatorS85S0000000_34, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C1723530uqK) obj).LIZIZ), Integer.valueOf(((C1723530uqK) obj2).LIZIZ));
    }

    public static final int compare$5(AComparatorS85S0000000_34 aComparatorS85S0000000_34, Object obj, Object obj2) {
        C1738170vDw c1738170vDw = (C1738170vDw) obj2;
        long j = 100;
        C1738170vDw c1738170vDw2 = (C1738170vDw) obj;
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf((c1738170vDw.LIZJ * j) / c1738170vDw.LIZLLL), Long.valueOf((c1738170vDw2.LIZJ * j) / c1738170vDw2.LIZLLL));
    }

    public static final int compare$3(AComparatorS85S0000000_34 aComparatorS85S0000000_34, Object obj, Object obj2) {
        Long lValueOf;
        Member member = ((IMMember) obj2).getMember();
        Long lValueOf2 = null;
        if (member != null) {
            lValueOf = Long.valueOf(member.getSilentUtilTime());
        } else {
            lValueOf = null;
        }
        Member member2 = ((IMMember) obj).getMember();
        if (member2 != null) {
            lValueOf2 = Long.valueOf(member2.getSilentUtilTime());
        }
        return ComparisonsKt__ComparisonsKt.compareValues(lValueOf, lValueOf2);
    }
}
