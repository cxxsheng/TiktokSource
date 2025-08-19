package Y;

import X.C1778570wH6;
import X.C1779780wJ3;
import X.C1789860wZJ;
import X.C2298271Eqs;
import androidx.core.view.MotionEventCompat;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.ss.android.ttvecamera.TEFrameSizei;
import java.io.File;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* loaded from: classes30.dex */
public class AComparatorS86S0000000_35 implements Comparator {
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
            case 13:
                return compare$13(this, t2, t3);
            case 14:
                return compare$14(this, t2, t3);
            case 15:
                return compare$15(this, t2, t3);
            case 16:
                return compare$16(this, t2, t3);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return compare$17(this, t2, t3);
            case 18:
                return compare$18(this, t2, t3);
            case 19:
                return compare$19(this, t2, t3);
            case 20:
                return compare$20(this, t2, t3);
            case 21:
                return compare$21(this, t2, t3);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return compare$22(this, t2, t3);
            default:
                return 0;
        }
    }

    public AComparatorS86S0000000_35(int i) {
        this.$t = i;
    }

    public static final int compare$22(AComparatorS86S0000000_35 aComparatorS86S0000000_35, Object obj, Object obj2) {
        return ((C1779780wJ3) obj).LIZLLL - ((C1779780wJ3) obj2).LIZLLL;
    }

    public static final int compare$4(AComparatorS86S0000000_35 aComparatorS86S0000000_35, Object obj, Object obj2) {
        TEFrameSizei tEFrameSizei = (TEFrameSizei) obj;
        TEFrameSizei tEFrameSizei2 = (TEFrameSizei) obj2;
        return (tEFrameSizei2.a * tEFrameSizei2.b) - (tEFrameSizei.a * tEFrameSizei.b);
    }

    public static final int compare$5(AComparatorS86S0000000_35 aComparatorS86S0000000_35, Object obj, Object obj2) {
        TEFrameSizei tEFrameSizei = (TEFrameSizei) obj;
        TEFrameSizei tEFrameSizei2 = (TEFrameSizei) obj2;
        return (tEFrameSizei2.a * tEFrameSizei2.b) - (tEFrameSizei.a * tEFrameSizei.b);
    }

    public static final int compare$6(AComparatorS86S0000000_35 aComparatorS86S0000000_35, Object obj, Object obj2) {
        TEFrameSizei tEFrameSizei = (TEFrameSizei) obj;
        TEFrameSizei tEFrameSizei2 = (TEFrameSizei) obj2;
        return (tEFrameSizei2.a * tEFrameSizei2.b) - (tEFrameSizei.a * tEFrameSizei.b);
    }

    public static final int compare$7(AComparatorS86S0000000_35 aComparatorS86S0000000_35, Object obj, Object obj2) {
        TEFrameSizei tEFrameSizei = (TEFrameSizei) obj;
        TEFrameSizei tEFrameSizei2 = (TEFrameSizei) obj2;
        return (tEFrameSizei2.a * tEFrameSizei2.b) - (tEFrameSizei.a * tEFrameSizei.b);
    }

    public static final int compare$8(AComparatorS86S0000000_35 aComparatorS86S0000000_35, Object obj, Object obj2) {
        TEFrameSizei tEFrameSizei = (TEFrameSizei) obj;
        TEFrameSizei tEFrameSizei2 = (TEFrameSizei) obj2;
        return (tEFrameSizei2.a * tEFrameSizei2.b) - (tEFrameSizei.a * tEFrameSizei.b);
    }

    public static final int compare$9(AComparatorS86S0000000_35 aComparatorS86S0000000_35, Object obj, Object obj2) {
        TEFrameSizei tEFrameSizei = (TEFrameSizei) obj;
        TEFrameSizei tEFrameSizei2 = (TEFrameSizei) obj2;
        return (tEFrameSizei2.a * tEFrameSizei2.b) - (tEFrameSizei.a * tEFrameSizei.b);
    }

    public static final int compare$0(AComparatorS86S0000000_35 aComparatorS86S0000000_35, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((C1778570wH6) obj2).LIZIZ), Long.valueOf(((C1778570wH6) obj).LIZIZ));
    }

    public static final int compare$1(AComparatorS86S0000000_35 aComparatorS86S0000000_35, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((BdpPermission) obj).getPermissionId()), Integer.valueOf(((BdpPermission) obj2).getPermissionId()));
    }

    public static final int compare$10(AComparatorS86S0000000_35 aComparatorS86S0000000_35, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((C1789860wZJ) obj).LIZ.LJFF), Long.valueOf(((C1789860wZJ) obj2).LIZ.LJFF));
    }

    public static final int compare$11(AComparatorS86S0000000_35 aComparatorS86S0000000_35, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((C1789860wZJ) obj).LIZ.LJFF), Long.valueOf(((C1789860wZJ) obj2).LIZ.LJFF));
    }

    public static final int compare$12(AComparatorS86S0000000_35 aComparatorS86S0000000_35, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((C1789860wZJ) obj).LIZ.LJFF), Long.valueOf(((C1789860wZJ) obj2).LIZ.LJFF));
    }

    public static final int compare$13(AComparatorS86S0000000_35 aComparatorS86S0000000_35, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((C1789860wZJ) obj).LIZ.LJFF), Long.valueOf(((C1789860wZJ) obj2).LIZ.LJFF));
    }

    public static final int compare$14(AComparatorS86S0000000_35 aComparatorS86S0000000_35, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((C1789860wZJ) obj).LIZ.LJFF), Long.valueOf(((C1789860wZJ) obj2).LIZ.LJFF));
    }

    public static final int compare$15(AComparatorS86S0000000_35 aComparatorS86S0000000_35, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((C1789860wZJ) obj).LIZ.LJFF), Long.valueOf(((C1789860wZJ) obj2).LIZ.LJFF));
    }

    public static final int compare$16(AComparatorS86S0000000_35 aComparatorS86S0000000_35, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((C1789860wZJ) obj).LIZ.LJFF), Long.valueOf(((C1789860wZJ) obj2).LIZ.LJFF));
    }

    public static final int compare$17(AComparatorS86S0000000_35 aComparatorS86S0000000_35, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((C1789860wZJ) obj2).LIZ.LJFF), Long.valueOf(((C1789860wZJ) obj).LIZ.LJFF));
    }

    public static final int compare$18(AComparatorS86S0000000_35 aComparatorS86S0000000_35, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((C1789860wZJ) obj2).LIZ.LJFF), Long.valueOf(((C1789860wZJ) obj).LIZ.LJFF));
    }

    public static final int compare$19(AComparatorS86S0000000_35 aComparatorS86S0000000_35, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((C1789860wZJ) obj2).LIZ.LJFF), Long.valueOf(((C1789860wZJ) obj).LIZ.LJFF));
    }

    public static final int compare$20(AComparatorS86S0000000_35 aComparatorS86S0000000_35, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((C1789860wZJ) obj2).LIZ.LJFF), Long.valueOf(((C1789860wZJ) obj).LIZ.LJFF));
    }

    public static final int compare$21(AComparatorS86S0000000_35 aComparatorS86S0000000_35, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((C1789860wZJ) obj2).LIZ.LJFF), Long.valueOf(((C1789860wZJ) obj).LIZ.LJFF));
    }

    public static final int compare$3(AComparatorS86S0000000_35 aComparatorS86S0000000_35, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C2298271Eqs) obj).LIZIZ), Integer.valueOf(((C2298271Eqs) obj2).LIZIZ));
    }

    public static final int compare$2(AComparatorS86S0000000_35 aComparatorS86S0000000_35, Object obj, Object obj2) {
        File file = (File) obj;
        File file2 = (File) obj2;
        if (file.lastModified() > file2.lastModified()) {
            return 1;
        }
        if (file.lastModified() < file2.lastModified()) {
            return -1;
        }
        return 0;
    }
}
