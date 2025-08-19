package Y;

import android.text.Spanned;
import com.larus.business.markdown.impl.markwon.MarkwonContent;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* loaded from: classes46.dex */
public class AComparatorS822S0100000_49 implements Comparator {
    public final int $t;
    public Object l0;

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
            default:
                return 0;
        }
    }

    public AComparatorS822S0100000_49(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final int compare$2(AComparatorS822S0100000_49 aComparatorS822S0100000_49, Object obj, Object obj2) {
        if (obj != null && obj2 != null) {
            return ((Spanned) aComparatorS822S0100000_49.l0).getSpanStart(obj) - ((Spanned) aComparatorS822S0100000_49.l0).getSpanStart(obj2);
        }
        return -1;
    }

    public static final int compare$3(AComparatorS822S0100000_49 aComparatorS822S0100000_49, Object obj, Object obj2) {
        if (obj != null && obj2 != null) {
            return ((Spanned) aComparatorS822S0100000_49.l0).getSpanStart(obj) - ((Spanned) aComparatorS822S0100000_49.l0).getSpanStart(obj2);
        }
        return -1;
    }

    public static final int compare$4(AComparatorS822S0100000_49 aComparatorS822S0100000_49, Object obj, Object obj2) {
        if (obj != null && obj2 != null) {
            return ((Spanned) aComparatorS822S0100000_49.l0).getSpanStart(obj) - ((Spanned) aComparatorS822S0100000_49.l0).getSpanStart(obj2);
        }
        return -1;
    }

    public static final int compare$0(AComparatorS822S0100000_49 aComparatorS822S0100000_49, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((MarkwonContent) aComparatorS822S0100000_49.l0).getMarkdown().getSpanStart(obj2)), Integer.valueOf(((MarkwonContent) aComparatorS822S0100000_49.l0).getMarkdown().getSpanStart(obj)));
    }

    public static final int compare$1(AComparatorS822S0100000_49 aComparatorS822S0100000_49, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((MarkwonContent) aComparatorS822S0100000_49.l0).getMarkdown().getSpanStart(obj2)), Integer.valueOf(((MarkwonContent) aComparatorS822S0100000_49.l0).getMarkdown().getSpanStart(obj)));
    }
}
