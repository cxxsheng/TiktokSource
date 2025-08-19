package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.detail.FreeFlowToast.experiment.FreeFlowToastConfig;
import com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeMemberManager;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1G1J, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G1J {
    public static Gson LIZJ() {
        return FreeFlowToastConfig.LJ.getValue();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @JvmStatic
    public static void LIZLLL(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        long jCurrentTimeMillis = System.currentTimeMillis();
        switch (key.hashCode()) {
            case -1360938502:
                if (key.equals("KEY_FREE_FLOW_TOAST_SHOW_TIMESTAMP_RECORD_NETWORK_CHANGE")) {
                    Lazy<List<Long>> lazy = FreeFlowToastConfig.LJI;
                    lazy.getValue().add(Long.valueOf(jCurrentTimeMillis));
                    FreeMemberManager.a.LIZLLL().storeString("KEY_FREE_FLOW_TOAST_SHOW_TIMESTAMP_RECORD_NETWORK_CHANGE", GsonProtectorUtils.toJson(LIZJ(), lazy.getValue()));
                    break;
                }
                break;
            case 320220774:
                if (key.equals("KEY_FREE_FLOW_TOAST_SHOW_TIMESTAMP_RECORD")) {
                    Lazy<List<Long>> lazy2 = FreeFlowToastConfig.LJFF;
                    lazy2.getValue().add(Long.valueOf(jCurrentTimeMillis));
                    FreeMemberManager.a.LIZLLL().storeString("KEY_FREE_FLOW_TOAST_SHOW_TIMESTAMP_RECORD", GsonProtectorUtils.toJson(LIZJ(), lazy2.getValue()));
                    break;
                }
                break;
            case 743626715:
                if (key.equals("KEY_WARN_NON_FREE_FLOW_TOAST_SHOW_TIMESTAMP_RECORD")) {
                    Lazy<List<Long>> lazy3 = FreeFlowToastConfig.LJII;
                    lazy3.getValue().add(Long.valueOf(jCurrentTimeMillis));
                    FreeMemberManager.a.LIZLLL().storeString("KEY_WARN_NON_FREE_FLOW_TOAST_SHOW_TIMESTAMP_RECORD", GsonProtectorUtils.toJson(LIZJ(), lazy3.getValue()));
                    break;
                }
                break;
            case 1491831317:
                if (key.equals("KEY_ORDER_FREE_FLOW_TOAST_SHOW_TIMESTAMP_RECORD")) {
                    Lazy<List<Long>> lazy4 = FreeFlowToastConfig.LJIIIIZZ;
                    lazy4.getValue().add(Long.valueOf(jCurrentTimeMillis));
                    FreeMemberManager.a.LIZLLL().storeString("KEY_ORDER_FREE_FLOW_TOAST_SHOW_TIMESTAMP_RECORD", GsonProtectorUtils.toJson(LIZJ(), lazy4.getValue()));
                    break;
                }
                break;
        }
    }

    @JvmStatic
    public static boolean LIZIZ(String key, C1G1K toastBean) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(toastBean, "toastBean");
        long jCurrentTimeMillis = System.currentTimeMillis();
        switch (key.hashCode()) {
            case -1360938502:
                if (!key.equals("KEY_FREE_FLOW_TOAST_SHOW_TIMESTAMP_RECORD_NETWORK_CHANGE")) {
                    return false;
                }
                List<Long> value = FreeFlowToastConfig.LJI.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                return LIZ(jCurrentTimeMillis, value, toastBean);
            case 320220774:
                if (!key.equals("KEY_FREE_FLOW_TOAST_SHOW_TIMESTAMP_RECORD")) {
                    return false;
                }
                List<Long> value2 = FreeFlowToastConfig.LJFF.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "<get-value>(...)");
                return LIZ(jCurrentTimeMillis, value2, toastBean);
            case 743626715:
                if (!key.equals("KEY_WARN_NON_FREE_FLOW_TOAST_SHOW_TIMESTAMP_RECORD")) {
                    return false;
                }
                List<Long> value3 = FreeFlowToastConfig.LJII.getValue();
                Intrinsics.checkNotNullExpressionValue(value3, "<get-value>(...)");
                return LIZ(jCurrentTimeMillis, value3, toastBean);
            case 1491831317:
                if (!key.equals("KEY_ORDER_FREE_FLOW_TOAST_SHOW_TIMESTAMP_RECORD")) {
                    return false;
                }
                List<Long> value4 = FreeFlowToastConfig.LJIIIIZZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value4, "<get-value>(...)");
                return LIZ(jCurrentTimeMillis, value4, toastBean);
            default:
                return false;
        }
    }

    public static boolean LIZ(long j, List list, C1G1K c1g1k) {
        long jLIZIZ = c1g1k.LIZIZ() * 1000;
        Iterator it = CollectionsKt___CollectionsKt.reversed(list).iterator();
        int i = 0;
        while (it.hasNext() && j - ((Number) it.next()).longValue() <= jLIZIZ) {
            i++;
        }
        if (i >= c1g1k.LIZ()) {
            return false;
        }
        return true;
    }
}
