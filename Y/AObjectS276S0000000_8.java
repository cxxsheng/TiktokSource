package Y;

import X.C0EXX;
import X.C370310EXa;
import X.C384760Ew3;
import X.C384910EwI;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public class AObjectS276S0000000_8 implements Function2 {
    public final int $t;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            default:
                return null;
        }
    }

    public AObjectS276S0000000_8(int i) {
        this.$t = i;
    }

    public static final Object invoke$5(AObjectS276S0000000_8 aObjectS276S0000000_8, Object a, Object b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        return Boolean.valueOf(C370310EXa.LIZIZ(a, b, false));
    }

    public static final Object invoke$0(AObjectS276S0000000_8 aObjectS276S0000000_8, Object obj, Object obj2) {
        String eventName = (String) obj;
        String jsonData = (String) obj2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(jsonData, "jsonData");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[compose_perf]:event:");
        sb.append(eventName);
        sb.append(", params:");
        sb.append(jsonData);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        C384910EwI.LIZIZ.LJFF("KPerf", msg, false);
        C384760Ew3.LIZIZ.LJJJI(eventName, jsonData);
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS276S0000000_8 aObjectS276S0000000_8, Object a, Object b) {
        boolean z;
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        if (!((Boolean) C0EXX.LIZIZ.invoke(a, b)).booleanValue() && !((Boolean) C0EXX.LIZJ.invoke(a, b)).booleanValue()) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static final Object invoke$2(AObjectS276S0000000_8 aObjectS276S0000000_8, Object a, Object b) {
        boolean z;
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        if (!((Boolean) C0EXX.LIZ.invoke(a, b)).booleanValue() && !((Boolean) C0EXX.LIZJ.invoke(a, b)).booleanValue()) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static final Object invoke$3(AObjectS276S0000000_8 aObjectS276S0000000_8, Object obj, Object obj2) {
        boolean z;
        Object a = (Comparable) obj;
        Object b = (Comparable) obj2;
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        if (!(a instanceof Number) || !(b instanceof Number) ? a.toString().compareTo(b.toString()) > 0 : ((Number) a).doubleValue() > ((Number) b).doubleValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static final Object invoke$4(AObjectS276S0000000_8 aObjectS276S0000000_8, Object obj, Object obj2) {
        boolean z;
        Object a = (Comparable) obj;
        Object b = (Comparable) obj2;
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        if (!(a instanceof Number) || !(b instanceof Number) ? a.toString().compareTo(b.toString()) < 0 : ((Number) a).doubleValue() < ((Number) b).doubleValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
