package Y;

import android.util.Size;
import com.ss.android.ugc.aweme.search.visualsearch.searchvtag.SearchVTagInfo;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* loaded from: classes20.dex */
public class AComparatorS79S0000000_26 implements Comparator {
    public final int $t;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return compare$0(this, obj, obj2);
            case 1:
                return compare$1(this, obj, obj2);
            case 2:
                return compare$2(this, obj, obj2);
            case 3:
                return compare$3(this, obj, obj2);
            default:
                return 0;
        }
    }

    public AComparatorS79S0000000_26(int i) {
        this.$t = i;
    }

    public static final int compare$1(AComparatorS79S0000000_26 aComparatorS79S0000000_26, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((SearchVTagInfo) obj).score, ((SearchVTagInfo) obj2).score);
    }

    public static final int compare$2(AComparatorS79S0000000_26 aComparatorS79S0000000_26, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((SearchVTagInfo) obj).score, ((SearchVTagInfo) obj2).score);
    }

    public static final int compare$3(AComparatorS79S0000000_26 aComparatorS79S0000000_26, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((SearchVTagInfo) obj).score, ((SearchVTagInfo) obj2).score);
    }

    public static final int compare$0(AComparatorS79S0000000_26 aComparatorS79S0000000_26, Object obj, Object obj2) {
        Size size = (Size) obj;
        Size size2 = (Size) obj2;
        int width = size.getWidth() - size2.getWidth();
        if (width >= 0) {
            return size.getHeight() - size2.getHeight();
        }
        return width;
    }
}
