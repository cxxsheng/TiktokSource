package Y;

import X.C0XZ1;
import X.C832620Wef;
import X.C836030WkA;
import X.C854790XYk;
import X.C855020XZh;
import X.C858740Xfh;
import com.ss.android.ugc.aweme.poi.anchor.common.ui.MinorTag;
import com.ss.android.ugc.aweme.poi.model.PoiAnchorContentStruct;
import com.ss.android.ugc.aweme.profile.dot.ProfileDotBusiness;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* loaded from: classes14.dex */
public class AComparatorS73S0000000_20 implements Comparator {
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

    public AComparatorS73S0000000_20(int i) {
        this.$t = i;
    }

    public static final int compare$1(AComparatorS73S0000000_20 aComparatorS73S0000000_20, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((C832620Wef) obj).LIZIZ, ((C832620Wef) obj2).LIZIZ);
    }

    public static final int compare$2(AComparatorS73S0000000_20 aComparatorS73S0000000_20, Object obj, Object obj2) {
        return ((C858740Xfh) obj).LJFF - ((C858740Xfh) obj2).LJFF;
    }

    public static final int compare$0(AComparatorS73S0000000_20 aComparatorS73S0000000_20, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((PoiAnchorContentStruct) obj2).getPriority()), Integer.valueOf(((PoiAnchorContentStruct) obj).getPriority()));
    }

    public static final int compare$11(AComparatorS73S0000000_20 aComparatorS73S0000000_20, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((PoiAnchorContentStruct) obj2).getPriority()), Integer.valueOf(((PoiAnchorContentStruct) obj).getPriority()));
    }

    public static final int compare$12(AComparatorS73S0000000_20 aComparatorS73S0000000_20, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Boolean.valueOf(!((C855020XZh) obj).LIZJ), Boolean.valueOf(!((C855020XZh) obj2).LIZJ));
    }

    public static final int compare$3(AComparatorS73S0000000_20 aComparatorS73S0000000_20, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((PoiAnchorContentStruct) obj2).getPriority()), Integer.valueOf(((PoiAnchorContentStruct) obj).getPriority()));
    }

    public static final int compare$4(AComparatorS73S0000000_20 aComparatorS73S0000000_20, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((PoiAnchorContentStruct) obj2).getPriority()), Integer.valueOf(((PoiAnchorContentStruct) obj).getPriority()));
    }

    public static final int compare$10(AComparatorS73S0000000_20 aComparatorS73S0000000_20, Object obj, Object obj2) {
        int i;
        MinorTag data = ((C836030WkA) obj2).LIZ.getData();
        int i2 = -1;
        if (data != null) {
            i = data.LJ;
        } else {
            i = -1;
        }
        Integer numValueOf = Integer.valueOf(i);
        MinorTag data2 = ((C836030WkA) obj).LIZ.getData();
        if (data2 != null) {
            i2 = data2.LJ;
        }
        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, Integer.valueOf(i2));
    }

    public static final int compare$6(AComparatorS73S0000000_20 aComparatorS73S0000000_20, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C0XZ1) obj).LJ().getPriorityX()), Integer.valueOf(((C0XZ1) obj2).LJ().getPriorityX()));
    }

    public static final int compare$7(AComparatorS73S0000000_20 aComparatorS73S0000000_20, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C0XZ1) obj2).LJ().getPriorityX()), Integer.valueOf(((C0XZ1) obj).LJ().getPriorityX()));
    }

    public static final int compare$8(AComparatorS73S0000000_20 aComparatorS73S0000000_20, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C0XZ1) obj).LJ().getPriorityX()), Integer.valueOf(((C0XZ1) obj2).LJ().getPriorityX()));
    }

    public static final int compare$9(AComparatorS73S0000000_20 aComparatorS73S0000000_20, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C0XZ1) obj2).LJ().getPriorityY()), Integer.valueOf(((C0XZ1) obj).LJ().getPriorityY()));
    }

    public static final int compare$5(AComparatorS73S0000000_20 aComparatorS73S0000000_20, Object obj, Object obj2) {
        Integer numValueOf;
        Integer numValueOf2;
        ProfileDotBusiness profileDotBusiness;
        ProfileDotBusiness profileDotBusiness2;
        C854790XYk c854790XYk = (C854790XYk) obj;
        ProfileDotBusiness[] profileDotBusinessArrValues = ProfileDotBusiness.values();
        int length = profileDotBusinessArrValues.length;
        int i = 0;
        while (true) {
            numValueOf = null;
            if (i >= length) {
                break;
            }
            ProfileDotBusiness profileDotBusiness3 = profileDotBusinessArrValues[i];
            if (c854790XYk != null) {
                profileDotBusiness2 = c854790XYk.LIZIZ;
            } else {
                profileDotBusiness2 = null;
            }
            if (profileDotBusiness3 == profileDotBusiness2) {
                if (profileDotBusiness3 != null) {
                    numValueOf2 = Integer.valueOf(profileDotBusiness3.getPriority());
                }
            } else {
                i++;
            }
        }
        numValueOf2 = null;
        C854790XYk c854790XYk2 = (C854790XYk) obj2;
        ProfileDotBusiness[] profileDotBusinessArrValues2 = ProfileDotBusiness.values();
        int length2 = profileDotBusinessArrValues2.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length2) {
                break;
            }
            ProfileDotBusiness profileDotBusiness4 = profileDotBusinessArrValues2[i2];
            if (c854790XYk2 != null) {
                profileDotBusiness = c854790XYk2.LIZIZ;
            } else {
                profileDotBusiness = null;
            }
            if (profileDotBusiness4 == profileDotBusiness) {
                if (profileDotBusiness4 != null) {
                    numValueOf = Integer.valueOf(profileDotBusiness4.getPriority());
                }
            } else {
                i2++;
            }
        }
        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf2, numValueOf);
    }
}
