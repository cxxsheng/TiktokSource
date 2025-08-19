package Y;

import X.AbstractC21251817zN;
import X.AnonymousClass1538;
import X.C204988152x;
import X.C205079156k;
import com.bytedance.sync.v4.protocal.BsyncPacket;
import com.bytedance.sync.v4.protocal.BsyncTopic;
import com.larus.business.markdown.api.widget.IMarkdownWidgetHandler;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* loaded from: classes37.dex */
public class AComparatorS91S0000000_41 implements Comparator {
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
            case 10:
                return compare$10(this, t2, t3);
            case 11:
                return compare$11(this, t2, t3);
            case 12:
                return compare$12(this, t2, t3);
            default:
                return 0;
        }
    }

    public AComparatorS91S0000000_41(int i) {
        this.$t = i;
    }

    public static final int compare$0(AComparatorS91S0000000_41 aComparatorS91S0000000_41, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((BsyncTopic) obj).ref_cursor, ((BsyncTopic) obj2).ref_cursor);
    }

    public static final int compare$12(AComparatorS91S0000000_41 aComparatorS91S0000000_41, Object obj, Object obj2) {
        return Long.compare(((AnonymousClass1538) obj).LIZIZ, ((AnonymousClass1538) obj2).LIZIZ);
    }

    public static final int compare$2(AComparatorS91S0000000_41 aComparatorS91S0000000_41, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((BsyncTopic) obj).ref_cursor, ((BsyncTopic) obj2).ref_cursor);
    }

    public static final int compare$3(AComparatorS91S0000000_41 aComparatorS91S0000000_41, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((BsyncTopic) obj).ref_cursor, ((BsyncTopic) obj2).ref_cursor);
    }

    public static final int compare$1(AComparatorS91S0000000_41 aComparatorS91S0000000_41, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((BsyncPacket) obj).cursor.cursor, ((BsyncPacket) obj2).cursor.cursor);
    }

    public static final int compare$11(AComparatorS91S0000000_41 aComparatorS91S0000000_41, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((AbstractC21251817zN) obj).LIZ), Integer.valueOf(((AbstractC21251817zN) obj2).LIZ));
    }

    public static final int compare$4(AComparatorS91S0000000_41 aComparatorS91S0000000_41, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((BsyncPacket) obj).cursor.cursor, ((BsyncPacket) obj2).cursor.cursor);
    }

    public static final int compare$5(AComparatorS91S0000000_41 aComparatorS91S0000000_41, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((IMarkdownWidgetHandler) obj).priority()), Integer.valueOf(((IMarkdownWidgetHandler) obj2).priority()));
    }

    public static final int compare$6(AComparatorS91S0000000_41 aComparatorS91S0000000_41, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((IMarkdownWidgetHandler) obj).priority()), Integer.valueOf(((IMarkdownWidgetHandler) obj2).priority()));
    }

    public static final int compare$7(AComparatorS91S0000000_41 aComparatorS91S0000000_41, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((IMarkdownWidgetHandler) obj).priority()), Integer.valueOf(((IMarkdownWidgetHandler) obj2).priority()));
    }

    public static final int compare$8(AComparatorS91S0000000_41 aComparatorS91S0000000_41, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((IMarkdownWidgetHandler) obj).priority()), Integer.valueOf(((IMarkdownWidgetHandler) obj2).priority()));
    }

    public static final int compare$9(AComparatorS91S0000000_41 aComparatorS91S0000000_41, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C205079156k) obj).LIZ()), Integer.valueOf(((C205079156k) obj2).LIZ()));
    }

    public static final int compare$10(AComparatorS91S0000000_41 aComparatorS91S0000000_41, Object obj, Object obj2) {
        C204988152x c204988152x = (C204988152x) obj;
        C204988152x c204988152x2 = (C204988152x) obj2;
        int i = c204988152x2.LJI.priority.value;
        int i2 = c204988152x.LJI.priority.value;
        if (i == i2) {
            long j = c204988152x2.LIZLLL;
            long j2 = c204988152x.LIZLLL;
            if (j >= j2) {
                if (j != j2) {
                    return -1;
                }
                return 0;
            }
            return 1;
        }
        if (i < i2) {
            return -1;
        }
        return 1;
    }
}
