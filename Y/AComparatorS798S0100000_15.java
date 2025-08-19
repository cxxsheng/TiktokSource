package Y;

import X.C628500OeD;
import com.ss.android.ttvecamera.TEFrameRateRange;
import com.ss.avframework.livestreamv2.capture.CameraVideoCapturer;
import java.util.Comparator;

/* loaded from: classes8.dex */
public class AComparatorS798S0100000_15 implements Comparator {
    public final int $t;
    public Object l0;

    public static final int compare$1(AComparatorS798S0100000_15 aComparatorS798S0100000_15, Object obj, Object obj2) {
        return ((CameraVideoCapturer) aComparatorS798S0100000_15.l0).LJFF((TEFrameRateRange) obj, (TEFrameRateRange) obj2);
    }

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

    public AComparatorS798S0100000_15(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final int compare$0(AComparatorS798S0100000_15 aComparatorS798S0100000_15, Object obj, Object obj2) {
        return ((C628500OeD) aComparatorS798S0100000_15.l0).LJIILIIL((TEFrameRateRange) obj, (TEFrameRateRange) obj2);
    }
}
