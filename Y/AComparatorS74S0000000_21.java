package Y;

import android.graphics.Rect;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* loaded from: classes15.dex */
public class AComparatorS74S0000000_21 implements Comparator {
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
            default:
                return 0;
        }
    }

    public AComparatorS74S0000000_21(int i) {
        this.$t = i;
    }

    public static final int compare$0(AComparatorS74S0000000_21 aComparatorS74S0000000_21, Object obj, Object obj2) {
        Rect location = ((ScrollStateObserver) obj).getLocation();
        Rect location2 = ((ScrollStateObserver) obj2).getLocation();
        int i = location.top;
        int i2 = location2.top;
        if (i != i2) {
            return i - i2;
        }
        return location.left - location2.left;
    }

    public static final int compare$1(AComparatorS74S0000000_21 aComparatorS74S0000000_21, Object obj, Object obj2) {
        return ((ScrollStateObserver) obj).getLocation().top - ((ScrollStateObserver) obj2).getLocation().top;
    }

    public static final int compare$2(AComparatorS74S0000000_21 aComparatorS74S0000000_21, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((ScrollStateObserver) obj).LJIIJJI()), Integer.valueOf(((ScrollStateObserver) obj2).LJIIJJI()));
    }
}
