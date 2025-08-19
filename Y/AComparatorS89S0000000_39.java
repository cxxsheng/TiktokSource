package Y;

import X.C11UN;
import X.C12IB;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import java.util.Comparator;

/* loaded from: classes35.dex */
public class AComparatorS89S0000000_39 implements Comparator {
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

    public AComparatorS89S0000000_39(int i) {
        this.$t = i;
    }

    public static final int compare$0(AComparatorS89S0000000_39 aComparatorS89S0000000_39, Object obj, Object obj2) {
        return Long.compare(((IXPlayApiForLive.IResolutionInfo) obj2).getBitRate(), ((IXPlayApiForLive.IResolutionInfo) obj).getBitRate());
    }

    public static final int compare$1(AComparatorS89S0000000_39 aComparatorS89S0000000_39, Object obj, Object obj2) {
        return Long.compare(((IXPlayApiForLive.IResolutionInfo) obj).getBitRate(), ((IXPlayApiForLive.IResolutionInfo) obj2).getBitRate());
    }

    public static final int compare$2(AComparatorS89S0000000_39 aComparatorS89S0000000_39, Object obj, Object obj2) {
        return Long.compare(((C11UN) obj).LIZIZ.getId(), ((C11UN) obj2).LIZIZ.getId());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final int compare$3(AComparatorS89S0000000_39 aComparatorS89S0000000_39, Object obj, Object obj2) {
        return Integer.compare(((Integer) ((C12IB) obj).LIZ).intValue(), ((Integer) ((C12IB) obj2).LIZ).intValue());
    }
}
