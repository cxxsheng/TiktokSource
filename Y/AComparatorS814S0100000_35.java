package Y;

import com.bytedance.android.live.performance.views.charts.LineChartView;
import com.ss.android.ttvecamera.TEFrameSizei;
import com.ss.android.vesdk.VESize;
import java.util.Comparator;

/* loaded from: classes30.dex */
public class AComparatorS814S0100000_35 implements Comparator {
    public final int $t;
    public Object l0;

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

    public AComparatorS814S0100000_35(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final int compare$0(AComparatorS814S0100000_35 aComparatorS814S0100000_35, Object obj, Object obj2) {
        TEFrameSizei tEFrameSizei = (TEFrameSizei) obj2;
        VESize.Ratio ratio = (VESize.Ratio) aComparatorS814S0100000_35.l0;
        if (ratio == VESize.Ratio.RATIO_4_3) {
            if (tEFrameSizei.a * 3 != tEFrameSizei.b * 4) {
                return -1;
            }
        } else {
            if (ratio == VESize.Ratio.RATIO_16_9) {
                if (tEFrameSizei.a * 9 == tEFrameSizei.b * 16) {
                    return 0;
                }
                return -1;
            }
            int i = tEFrameSizei.a;
            int i2 = i * 9;
            int i3 = tEFrameSizei.b;
            if (i2 == i3 * 16 || i * 3 == i3 * 4) {
                return 0;
            }
            return -1;
        }
        return 0;
    }

    public static final int compare$1(AComparatorS814S0100000_35 aComparatorS814S0100000_35, Object obj, Object obj2) {
        ((LineChartView) aComparatorS814S0100000_35.l0).getClass();
        double dLJI = LineChartView.LJI(((LineChartView.Data) obj).a - LineChartView.LJI(Double.valueOf(((LineChartView.Data) obj2).a).doubleValue()));
        if (dLJI == 0.0d) {
            return 0;
        }
        if (dLJI > 0.0d) {
            return 1;
        }
        return -1;
    }

    public static final int compare$2(AComparatorS814S0100000_35 aComparatorS814S0100000_35, Object obj, Object obj2) {
        ((LineChartView) aComparatorS814S0100000_35.l0).getClass();
        double dLJI = LineChartView.LJI(((LineChartView.Data) obj).a - LineChartView.LJI(Double.valueOf(((LineChartView.Data) obj2).a).doubleValue()));
        if (dLJI == 0.0d) {
            return 0;
        }
        if (dLJI > 0.0d) {
            return 1;
        }
        return -1;
    }
}
