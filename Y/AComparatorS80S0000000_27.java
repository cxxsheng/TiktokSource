package Y;

import X.C1243620iMH;
import X.C1257580iin;
import X.C1259330ilc;
import X.C1265790iw2;
import X.C1266400ix1;
import X.C1266660ixR;
import X.C1270200j39;
import X.C1278320jGF;
import X.C1281930jM4;
import X.C1282530jN2;
import X.C1287210jUa;
import X.InterfaceC1262360iqV;
import androidx.core.util.Pair;
import androidx.core.view.MotionEventCompat;
import com.bytedance.crash.crash.CrashSummary;
import com.bytedance.timon.network.api.INetworkComplianceApi;
import com.bytedance.timonbase.ITMBasicModeLifecycleService;
import com.bytedance.timonbase.ITMLifecycleService;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.legoImp.task.FastEventBusConfigTask;
import com.ss.android.ugc.route_monitor.impl.route_out.control.bean.ControlRule;
import java.io.File;
import java.util.Comparator;
import java.util.Map;
import java.util.PriorityQueue;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* loaded from: classes21.dex */
public class AComparatorS80S0000000_27 implements Comparator {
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
            case 29:
                return compare$29(this, obj, obj2);
            case 30:
                return compare$30(this, obj, obj2);
            case 31:
                return compare$31(this, obj, obj2);
            case 32:
                return compare$32(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return compare$33(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return compare$34(this, obj, obj2);
            default:
                return 0;
        }
    }

    public AComparatorS80S0000000_27(int i) {
        this.$t = i;
    }

    public static final int compare$5(AComparatorS80S0000000_27 aComparatorS80S0000000_27, Object obj, Object obj2) {
        return ((Comparable) obj).compareTo(obj2);
    }

    public static final int compare$6(AComparatorS80S0000000_27 aComparatorS80S0000000_27, Object obj, Object obj2) {
        return ((CrashSummary) obj2).compareTo(obj);
    }

    public static final int compare$0(AComparatorS80S0000000_27 aComparatorS80S0000000_27, Object obj, Object obj2) {
        return (int) ((((C1282530jN2) obj2).LIZLLL * 100.0d) - (((C1282530jN2) obj).LIZLLL * 100.0d));
    }

    public static final int compare$1(AComparatorS80S0000000_27 aComparatorS80S0000000_27, Object obj, Object obj2) {
        return ((C1278320jGF) obj2).LIZ - ((C1278320jGF) obj).LIZ;
    }

    public static final int compare$18(AComparatorS80S0000000_27 aComparatorS80S0000000_27, Object obj, Object obj2) {
        return ((int[]) obj2)[0] - ((int[]) obj)[0];
    }

    public static final int compare$19(AComparatorS80S0000000_27 aComparatorS80S0000000_27, Object obj, Object obj2) {
        return ((int[]) obj2)[1] - ((int[]) obj)[1];
    }

    public static final int compare$2(AComparatorS80S0000000_27 aComparatorS80S0000000_27, Object obj, Object obj2) {
        return ((C1278320jGF) obj2).LIZ - ((C1278320jGF) obj).LIZ;
    }

    public static final int compare$22(AComparatorS80S0000000_27 aComparatorS80S0000000_27, Object obj, Object obj2) {
        return ((Integer) obj2).intValue() - ((Integer) obj).intValue();
    }

    public static final int compare$23(AComparatorS80S0000000_27 aComparatorS80S0000000_27, Object obj, Object obj2) {
        Map<String, PriorityQueue<C1257580iin>> map = FastEventBusConfigTask.a;
        return ((C1257580iin) obj).LIZLLL() - ((C1257580iin) obj2).LIZLLL();
    }

    public static final int compare$24(AComparatorS80S0000000_27 aComparatorS80S0000000_27, Object obj, Object obj2) {
        return ((InterfaceC1262360iqV) obj).getPriority() - ((InterfaceC1262360iqV) obj2).getPriority();
    }

    public static final int compare$25(AComparatorS80S0000000_27 aComparatorS80S0000000_27, Object obj, Object obj2) {
        return ((InterfaceC1262360iqV) obj).getPriority() - ((InterfaceC1262360iqV) obj2).getPriority();
    }

    public static final int compare$28(AComparatorS80S0000000_27 aComparatorS80S0000000_27, Object obj, Object obj2) {
        return (int) (((C1281930jM4) obj2).LJIIL - ((C1281930jM4) obj).LJIIL);
    }

    public static final int compare$3(AComparatorS80S0000000_27 aComparatorS80S0000000_27, Object obj, Object obj2) {
        return ((int[]) obj)[0] - ((int[]) obj2)[0];
    }

    public static final int compare$32(AComparatorS80S0000000_27 aComparatorS80S0000000_27, Object obj, Object obj2) {
        return (int) ((((C1270200j39) obj2).LIZIZ * 100.0d) - (((C1270200j39) obj).LIZIZ * 100.0d));
    }

    public static final int compare$15(AComparatorS80S0000000_27 aComparatorS80S0000000_27, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(-((C1243620iMH) obj).LIZ), Long.valueOf(-((C1243620iMH) obj2).LIZ));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final int compare$20(AComparatorS80S0000000_27 aComparatorS80S0000000_27, Object obj, Object obj2) {
        return ((String) ((Pair) obj).first).compareTo((String) ((Pair) obj2).first);
    }

    public static final int compare$21(AComparatorS80S0000000_27 aComparatorS80S0000000_27, Object obj, Object obj2) {
        C1265790iw2 c1265790iw2 = (C1265790iw2) obj2;
        String str = ((C1265790iw2) obj).LJ;
        if (str == null) {
            if (c1265790iw2.LJ == null) {
                return 0;
            }
            return 1;
        }
        String str2 = c1265790iw2.LJ;
        if (str2 == null) {
            return -1;
        }
        return str.compareTo(str2);
    }

    public static final int compare$26(AComparatorS80S0000000_27 aComparatorS80S0000000_27, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((ControlRule) obj).getPriority()), Integer.valueOf(((ControlRule) obj2).getPriority()));
    }

    public static final int compare$27(AComparatorS80S0000000_27 aComparatorS80S0000000_27, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((ControlRule) obj).getPriority()), Integer.valueOf(((ControlRule) obj2).getPriority()));
    }

    public static final int compare$29(AComparatorS80S0000000_27 aComparatorS80S0000000_27, Object obj, Object obj2) {
        long j = ((C1259330ilc) obj).LIZIZ;
        long j2 = ((C1259330ilc) obj2).LIZIZ;
        if (j == j2) {
            return 0;
        }
        if (j > j2) {
            return -1;
        }
        return 1;
    }

    public static final int compare$30(AComparatorS80S0000000_27 aComparatorS80S0000000_27, Object obj, Object obj2) {
        int i = ((C1287210jUa) obj2).LJFF;
        int i2 = ((C1287210jUa) obj).LJFF;
        if (i < i2) {
            return -1;
        }
        if (i == i2) {
            return 0;
        }
        return 1;
    }

    public static final int compare$31(AComparatorS80S0000000_27 aComparatorS80S0000000_27, Object obj, Object obj2) {
        long jLastModified = ((File) obj).lastModified() - ((File) obj2).lastModified();
        if (jLastModified > 0) {
            return 1;
        }
        if (jLastModified == 0) {
            return 0;
        }
        return -1;
    }

    public static final int compare$4(AComparatorS80S0000000_27 aComparatorS80S0000000_27, Object obj, Object obj2) {
        return Long.compare(((File) obj).lastModified(), ((File) obj2).lastModified());
    }

    public static final int compare$7(AComparatorS80S0000000_27 aComparatorS80S0000000_27, Object obj, Object obj2) {
        long j = ((C1266660ixR) obj).LIZ;
        long j2 = ((C1266660ixR) obj2).LIZ;
        if (j > j2) {
            return -1;
        }
        if (j == j2) {
            return 0;
        }
        return 1;
    }

    public static final int compare$10(AComparatorS80S0000000_27 aComparatorS80S0000000_27, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((INetworkComplianceApi) obj).priority().getPriority()), Integer.valueOf(((INetworkComplianceApi) obj2).priority().getPriority()));
    }

    public static final int compare$11(AComparatorS80S0000000_27 aComparatorS80S0000000_27, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((INetworkComplianceApi) obj).priority().getPriority()), Integer.valueOf(((INetworkComplianceApi) obj2).priority().getPriority()));
    }

    public static final int compare$12(AComparatorS80S0000000_27 aComparatorS80S0000000_27, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((INetworkComplianceApi) obj).priority().getPriority()), Integer.valueOf(((INetworkComplianceApi) obj2).priority().getPriority()));
    }

    public static final int compare$13(AComparatorS80S0000000_27 aComparatorS80S0000000_27, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((INetworkComplianceApi) obj).priority().getPriority()), Integer.valueOf(((INetworkComplianceApi) obj2).priority().getPriority()));
    }

    public static final int compare$14(AComparatorS80S0000000_27 aComparatorS80S0000000_27, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((INetworkComplianceApi) obj).priority().getPriority()), Integer.valueOf(((INetworkComplianceApi) obj2).priority().getPriority()));
    }

    public static final int compare$16(AComparatorS80S0000000_27 aComparatorS80S0000000_27, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((ITMLifecycleService) obj2).priority().getValue()), Integer.valueOf(((ITMLifecycleService) obj).priority().getValue()));
    }

    public static final int compare$17(AComparatorS80S0000000_27 aComparatorS80S0000000_27, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((ITMBasicModeLifecycleService) obj2).priority().getValue()), Integer.valueOf(((ITMBasicModeLifecycleService) obj).priority().getValue()));
    }

    public static final int compare$33(AComparatorS80S0000000_27 aComparatorS80S0000000_27, Object obj, Object obj2) {
        long j = ((C1266400ix1) ((Map.Entry) obj).getValue()).LJ - ((C1266400ix1) ((Map.Entry) obj2).getValue()).LJ;
        if (j > 0) {
            return 1;
        }
        if (j < 0) {
            return -1;
        }
        return 0;
    }

    public static final int compare$34(AComparatorS80S0000000_27 aComparatorS80S0000000_27, Object obj, Object obj2) {
        long j = ((C1266400ix1) ((Map.Entry) obj).getValue()).LJ - ((C1266400ix1) ((Map.Entry) obj2).getValue()).LJ;
        if (j > 0) {
            return 1;
        }
        if (j < 0) {
            return -1;
        }
        return 0;
    }

    public static final int compare$8(AComparatorS80S0000000_27 aComparatorS80S0000000_27, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((INetworkComplianceApi) obj).priority().getPriority()), Integer.valueOf(((INetworkComplianceApi) obj2).priority().getPriority()));
    }

    public static final int compare$9(AComparatorS80S0000000_27 aComparatorS80S0000000_27, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((INetworkComplianceApi) obj).priority().getPriority()), Integer.valueOf(((INetworkComplianceApi) obj2).priority().getPriority()));
    }
}
