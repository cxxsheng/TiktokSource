package X;

import com.bytedance.timon.network.trans.detect.v2.detect.TransDetectInputItems;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iKy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1242810iKy {
    public static final Map<TransDetectInputItems, C385401Uz> LIZ = new ConcurrentHashMap();
    public static final Map<TransDetectInputItems, Integer> LIZIZ = new ConcurrentHashMap();
    public static final ArrayList<String> LIZJ = new ArrayList<>();
    public static final ArrayList<String> LIZLLL = new ArrayList<>();
    public static int LJ = 2;

    public static boolean LIZ(TransDetectInputItems transDetectInputItems) {
        int iIntValue;
        if (LIZLLL.contains(transDetectInputItems.LIZ())) {
            return false;
        }
        Integer num = (Integer) ((ConcurrentHashMap) LIZIZ).get(transDetectInputItems);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue >= 100) {
            return false;
        }
        Iterator it = ((ConcurrentHashMap) LIZ).keySet().iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next(), transDetectInputItems)) {
                return true;
            }
        }
        return false;
    }
}
