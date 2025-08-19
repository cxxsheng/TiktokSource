package Y;

import X.C0HE4;
import X.C0HX2;
import X.C0IJZ;
import X.C1790480waJ;
import X.C446690HWu;
import X.C453150Hj4;
import X.C454090Hka;
import X.C454180Hkj;
import X.C459090Hse;
import X.InterfaceC462830Hyg;
import android.content.pm.ResolveInfo;
import androidx.core.view.MotionEventCompat;
import bytedance.io.BdMediaItem;
import com.bytedance.crash.general.AppInfo;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.model.MediaAlbum2;
import java.io.File;
import java.util.Comparator;
import java.util.Map;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class AComparatorS64S0000000_10 implements Comparator {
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
            case 9:
                return compare$9(this, obj, obj2);
            case 10:
                return compare$10(this, obj, obj2);
            case 11:
                return compare$11(this, obj, obj2);
            case 12:
                return compare$12(this, obj, obj2);
            case 13:
                return compare$13(this, obj, obj2);
            case 14:
                return compare$14(this, obj, obj2);
            case 15:
                return compare$15(this, obj, obj2);
            case 16:
                return compare$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return compare$17(this, obj, obj2);
            case 18:
                return compare$18(this, obj, obj2);
            case 19:
                return compare$19(this, obj, obj2);
            case 20:
                return compare$20(this, obj, obj2);
            case 21:
                return compare$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return compare$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return compare$23(this, obj, obj2);
            case 24:
                return compare$24(this, obj, obj2);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return compare$25(this, obj, obj2);
            case 26:
                return compare$26(this, obj, obj2);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return compare$27(this, obj, obj2);
            case 28:
                return compare$28(this, obj, obj2);
            default:
                return 0;
        }
    }

    public AComparatorS64S0000000_10(int i) {
        this.$t = i;
    }

    public static final int compare$0(AComparatorS64S0000000_10 aComparatorS64S0000000_10, Object obj, Object obj2) {
        return ((C0HX2) obj).LIZLLL - ((C0HX2) obj2).LIZLLL;
    }

    public static final int compare$6(AComparatorS64S0000000_10 aComparatorS64S0000000_10, Object obj, Object obj2) {
        return ((C459090Hse) obj).LIZ - ((C459090Hse) obj2).LIZ;
    }

    public static final int compare$1(AComparatorS64S0000000_10 aComparatorS64S0000000_10, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Boolean.valueOf(((C453150Hj4) obj2).LIZIZ), Boolean.valueOf(((C453150Hj4) obj).LIZIZ));
    }

    public static final int compare$10(AComparatorS64S0000000_10 aComparatorS64S0000000_10, Object obj, Object obj2) {
        return ((File) obj).getName().compareTo(((File) obj2).getName());
    }

    public static final int compare$11(AComparatorS64S0000000_10 aComparatorS64S0000000_10, Object obj, Object obj2) {
        return ((Integer) ((Map.Entry) obj).getValue()).compareTo((Integer) ((Map.Entry) obj2).getValue());
    }

    public static final int compare$12(AComparatorS64S0000000_10 aComparatorS64S0000000_10, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((BdMediaItem) obj2).c), Long.valueOf(((BdMediaItem) obj).c));
    }

    public static final int compare$13(AComparatorS64S0000000_10 aComparatorS64S0000000_10, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((BdMediaItem) obj2).c), Long.valueOf(((BdMediaItem) obj).c));
    }

    public static final int compare$14(AComparatorS64S0000000_10 aComparatorS64S0000000_10, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((BdMediaItem) obj2).c), Long.valueOf(((BdMediaItem) obj).c));
    }

    public static final int compare$15(AComparatorS64S0000000_10 aComparatorS64S0000000_10, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((BdMediaItem) obj2).c), Long.valueOf(((BdMediaItem) obj).c));
    }

    public static final int compare$16(AComparatorS64S0000000_10 aComparatorS64S0000000_10, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((MediaAlbum2) obj2).d), Long.valueOf(((MediaAlbum2) obj).d));
    }

    public static final int compare$17(AComparatorS64S0000000_10 aComparatorS64S0000000_10, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C1790480waJ) obj).LJFF), Integer.valueOf(((C1790480waJ) obj2).LJFF));
    }

    public static final int compare$18(AComparatorS64S0000000_10 aComparatorS64S0000000_10, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((BdMediaItem) obj2).c), Long.valueOf(((BdMediaItem) obj).c));
    }

    public static final int compare$19(AComparatorS64S0000000_10 aComparatorS64S0000000_10, Object obj, Object obj2) {
        long j = ((C454180Hkj) obj).LIZIZ;
        long j2 = ((C454180Hkj) obj2).LIZIZ;
        if (j == j2) {
            return 0;
        }
        if (j > j2) {
            return -1;
        }
        return 1;
    }

    public static final int compare$2(AComparatorS64S0000000_10 aComparatorS64S0000000_10, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Boolean.valueOf(((C453150Hj4) obj2).LIZIZ), Boolean.valueOf(((C453150Hj4) obj).LIZIZ));
    }

    public static final int compare$20(AComparatorS64S0000000_10 aComparatorS64S0000000_10, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((C0IJZ) obj2).LIZJ), Long.valueOf(((C0IJZ) obj).LIZJ));
    }

    public static final int compare$21(AComparatorS64S0000000_10 aComparatorS64S0000000_10, Object obj, Object obj2) {
        C454090Hka c454090Hka = (C454090Hka) obj;
        C454090Hka c454090Hka2 = (C454090Hka) obj2;
        if (c454090Hka == null) {
            return 1;
        }
        if (c454090Hka2 != null) {
            if (c454090Hka.equals(c454090Hka2)) {
                return 0;
            }
            if (c454090Hka.LIZIZ > c454090Hka2.LIZIZ) {
                return 1;
            }
            return -1;
        }
        return -1;
    }

    public static final int compare$22(AComparatorS64S0000000_10 aComparatorS64S0000000_10, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((C0HE4) obj2).LIZLLL), Long.valueOf(((C0HE4) obj).LIZLLL));
    }

    public static final int compare$23(AComparatorS64S0000000_10 aComparatorS64S0000000_10, Object obj, Object obj2) {
        return -((Integer) ((Map.Entry) obj).getValue()).compareTo((Integer) ((Map.Entry) obj2).getValue());
    }

    public static final int compare$24(AComparatorS64S0000000_10 aComparatorS64S0000000_10, Object obj, Object obj2) {
        return -((Integer) ((Map.Entry) obj).getValue()).compareTo((Integer) ((Map.Entry) obj2).getValue());
    }

    public static final int compare$26(AComparatorS64S0000000_10 aComparatorS64S0000000_10, Object obj, Object obj2) {
        C446690HWu c446690HWu = (C446690HWu) obj;
        C446690HWu c446690HWu2 = (C446690HWu) obj2;
        if (c446690HWu != null && c446690HWu2 != null) {
            if (c446690HWu.LJFF - c446690HWu2.LJFF < 0) {
                return -1;
            }
            return 1;
        }
        return 0;
    }

    public static final int compare$28(AComparatorS64S0000000_10 aComparatorS64S0000000_10, Object obj, Object obj2) {
        return ((File) obj).getName().compareTo(((File) obj2).getName());
    }

    public static final int compare$3(AComparatorS64S0000000_10 aComparatorS64S0000000_10, Object obj, Object obj2) {
        return Long.compare(AppInfo.getLastUpdateTime((File) obj2), AppInfo.getLastUpdateTime((File) obj));
    }

    public static final int compare$4(AComparatorS64S0000000_10 aComparatorS64S0000000_10, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((BdMediaItem) obj2).c), Long.valueOf(((BdMediaItem) obj).c));
    }

    public static final int compare$5(AComparatorS64S0000000_10 aComparatorS64S0000000_10, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((BdMediaItem) obj2).c), Long.valueOf(((BdMediaItem) obj).c));
    }

    public static final int compare$7(AComparatorS64S0000000_10 aComparatorS64S0000000_10, Object obj, Object obj2) {
        int iHashCode = ((String) obj).hashCode();
        int iHashCode2 = ((String) obj2).hashCode();
        if (iHashCode < iHashCode2) {
            return -1;
        }
        if (iHashCode == iHashCode2) {
            return 0;
        }
        return 1;
    }

    public static final int compare$8(AComparatorS64S0000000_10 aComparatorS64S0000000_10, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((InterfaceC462830Hyg) obj2).getPriority()), Integer.valueOf(((InterfaceC462830Hyg) obj).getPriority()));
    }

    public static final int compare$9(AComparatorS64S0000000_10 aComparatorS64S0000000_10, Object obj, Object obj2) {
        return ((JSONObject) obj).optString("packageName").compareTo(((JSONObject) obj2).optString("packageName"));
    }

    public static final int compare$25(AComparatorS64S0000000_10 aComparatorS64S0000000_10, Object obj, Object obj2) {
        ResolveInfo resolveInfo = (ResolveInfo) obj;
        ResolveInfo resolveInfo2 = (ResolveInfo) obj2;
        int i = resolveInfo.priority;
        int i2 = resolveInfo2.priority;
        if (i != i2) {
            if (i > i2) {
                return -1;
            }
            return 1;
        }
        int i3 = resolveInfo.preferredOrder;
        int i4 = resolveInfo2.preferredOrder;
        if (i3 != i4) {
            if (i3 > i4) {
                return -1;
            }
            return 1;
        }
        boolean z = resolveInfo.isDefault;
        if (z != resolveInfo2.isDefault) {
            if (z) {
                return -1;
            }
            return 1;
        }
        int i5 = resolveInfo.match;
        int i6 = resolveInfo2.match;
        if (i5 != i6) {
            if (i5 > i6) {
                return -1;
            }
            return 1;
        }
        return 0;
    }

    public static final int compare$27(AComparatorS64S0000000_10 aComparatorS64S0000000_10, Object obj, Object obj2) {
        String str = (String) obj;
        String str2 = (String) obj2;
        if (str.length() < str2.length()) {
            return -1;
        }
        if (str.length() > str2.length()) {
            return 1;
        }
        return str.compareTo(str2);
    }
}
