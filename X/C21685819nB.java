package X;

import Y.AObjectS44S0000000_40;
import Y.AObjectS48S0000000_45;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

@ABKey("multi_process_stay_duration")
/* renamed from: X.19nB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21685819nB {

    @Group(isDefault = true, value = "默认不调整")
    public static final C21685919nC LIZ = new C21685919nC();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new AObjectS44S0000000_40(8));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new AObjectS48S0000000_45(6));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new AObjectS48S0000000_45(7));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(new AObjectS48S0000000_45(8));

    public static Keva LIZ() {
        return (Keva) LIZIZ.getValue();
    }

    public static boolean LIZIZ() {
        return ((Boolean) LJ.getValue()).booleanValue();
    }

    public static boolean LIZJ() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }

    public static void LJ() {
        String[] strArr;
        ABManager aBManager = ABManager.getInstance();
        C21685919nC c21685919nC = LIZ;
        C21685919nC c21685919nC2 = (C21685919nC) aBManager.getValueSafely(true, "multi_process_stay_duration", 31744, C21685919nC.class, c21685919nC);
        if (c21685919nC2 != null) {
            c21685919nC = c21685919nC2;
        }
        LIZ().storeBoolean("new_statistics_strategy", c21685919nC.LIZ());
        LIZ().storeBoolean("statistics_not_abs_activity", c21685919nC.LIZJ());
        Keva kevaLIZ = LIZ();
        ArrayList<String> arrayListLIZIZ = c21685919nC.LIZIZ();
        if (arrayListLIZIZ != null) {
            strArr = (String[]) arrayListLIZIZ.toArray(new String[0]);
        } else {
            strArr = null;
        }
        kevaLIZ.storeStringArray("process_name_list", strArr);
    }

    public static boolean LIZLLL(String processName) {
        String[] stringArray;
        Intrinsics.checkNotNullParameter(processName, "processName");
        if (LIZJ() && (stringArray = LIZ().getStringArray("process_name_list", null)) != null && ArraysKt___ArraysKt.contains(stringArray, processName)) {
            return true;
        }
        return false;
    }
}
