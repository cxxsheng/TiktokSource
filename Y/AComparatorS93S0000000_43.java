package Y;

import X.C170B;
import X.C21215217tT;
import X.InterfaceC21127417fJ;
import com.bytedance.android.livesdk.revenue.service.livecore.IRegion;
import java.util.Comparator;
import java.util.Map;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class AComparatorS93S0000000_43 implements Comparator {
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
            case 4:
                return compare$4(this, obj, obj2);
            case 5:
                return compare$5(this, obj, obj2);
            case 6:
                return compare$6(this, obj, obj2);
            case 7:
                return compare$7(this, obj, obj2);
            case 8:
                return compare$8(this, obj, obj2);
            default:
                return 0;
        }
    }

    public AComparatorS93S0000000_43(int i) {
        this.$t = i;
    }

    public static final int compare$0(AComparatorS93S0000000_43 aComparatorS93S0000000_43, Object obj, Object obj2) {
        C21215217tT c21215217tT = (C21215217tT) obj;
        C21215217tT c21215217tT2 = (C21215217tT) obj2;
        int i = c21215217tT2.LJIIIIZZ - c21215217tT.LJIIIIZZ;
        if (i <= 0) {
            if (i >= 0) {
                long j = c21215217tT2.LJIIIZ - c21215217tT.LJIIIZ;
                if (j <= 0) {
                    if (j >= 0) {
                        return 0;
                    }
                    return -1;
                }
                return 1;
            }
            return -1;
        }
        return 1;
    }

    public static final int compare$1(AComparatorS93S0000000_43 aComparatorS93S0000000_43, Object obj, Object obj2) {
        return ((String) ((Map.Entry) obj2).getKey()).length() - ((String) ((Map.Entry) obj).getKey()).length();
    }

    public static final int compare$2(AComparatorS93S0000000_43 aComparatorS93S0000000_43, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((InterfaceC21127417fJ) obj).getLastUsedTime()), Long.valueOf(((InterfaceC21127417fJ) obj2).getLastUsedTime()));
    }

    public static final int compare$3(AComparatorS93S0000000_43 aComparatorS93S0000000_43, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((InterfaceC21127417fJ) obj).getLastUsedTime()), Long.valueOf(((InterfaceC21127417fJ) obj2).getLastUsedTime()));
    }

    public static final int compare$4(AComparatorS93S0000000_43 aComparatorS93S0000000_43, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((InterfaceC21127417fJ) obj).getLastUsedTime()), Long.valueOf(((InterfaceC21127417fJ) obj2).getLastUsedTime()));
    }

    public static final int compare$5(AComparatorS93S0000000_43 aComparatorS93S0000000_43, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((InterfaceC21127417fJ) obj).getLastUsedTime()), Long.valueOf(((InterfaceC21127417fJ) obj2).getLastUsedTime()));
    }

    public static final int compare$8(AComparatorS93S0000000_43 aComparatorS93S0000000_43, Object obj, Object obj2) {
        C21215217tT c21215217tT = (C21215217tT) obj;
        C21215217tT c21215217tT2 = (C21215217tT) obj2;
        if (c21215217tT != null && c21215217tT2 != null) {
            long j = c21215217tT2.LJIIIIZZ - c21215217tT.LJIIIIZZ;
            if (j <= 0) {
                if (j >= 0) {
                    long j2 = c21215217tT2.LJIIIZ - c21215217tT.LJIIIZ;
                    if (j2 <= 0) {
                        if (j2 >= 0) {
                            return 0;
                        }
                    } else {
                        return -1;
                    }
                } else {
                    return -1;
                }
            }
            return 1;
        }
        return 0;
    }

    public static final int compare$6(AComparatorS93S0000000_43 aComparatorS93S0000000_43, Object obj, Object obj2) {
        IRegion regionL = (IRegion) obj;
        IRegion regionR = (IRegion) obj2;
        Intrinsics.checkNotNullParameter(regionL, "regionL");
        Intrinsics.checkNotNullParameter(regionR, "regionR");
        if (regionL.getY() == regionR.getY()) {
            if (regionL.getX() == regionR.getX()) {
                return 0;
            }
            if (regionL.getX() >= regionR.getX()) {
                return 1;
            }
        } else if (regionL.getY() >= regionR.getY()) {
            return 1;
        }
        return -1;
    }

    public static final int compare$7(AComparatorS93S0000000_43 aComparatorS93S0000000_43, Object obj, Object obj2) {
        C170B wrapL = (C170B) obj;
        C170B wrapR = (C170B) obj2;
        Intrinsics.checkNotNullParameter(wrapL, "wrapL");
        Intrinsics.checkNotNullParameter(wrapR, "wrapR");
        if (wrapL.LIZIZ.LJI() == wrapR.LIZIZ.LJI()) {
            if (wrapL.LIZIZ.LJFF() == wrapR.LIZIZ.LJFF()) {
                return 0;
            }
            if (wrapL.LIZIZ.LJFF() >= wrapR.LIZIZ.LJFF()) {
                return 1;
            }
        } else if (wrapL.LIZIZ.LJI() >= wrapR.LIZIZ.LJI()) {
            return 1;
        }
        return -1;
    }
}
