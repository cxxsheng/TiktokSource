package X;

import com.bytedance.apm6.cpu.ApmCpuManager;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.0jMh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1282320jMh {
    public static String LIZ;

    public static boolean LIZ(C1282330jMi c1282330jMi, double d, boolean z) {
        Map<String, Double> map;
        Map<String, Double> map2;
        if (z) {
            if (c1282330jMi != null && (map2 = c1282330jMi.LJI) != null && !map2.isEmpty()) {
                Iterator<String> it = ApmCpuManager.getInstance().getCpuSceneSet().iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    if (c1282330jMi.LJI.containsKey(next)) {
                        double dDoubleValue = c1282330jMi.LJI.get(next).doubleValue();
                        if (dDoubleValue >= 0.0d && d > dDoubleValue) {
                            return true;
                        }
                    }
                }
            }
            if (d > c1282330jMi.LIZJ) {
                return true;
            }
            return false;
        }
        if (c1282330jMi != null && (map = c1282330jMi.LJII) != null && !map.isEmpty()) {
            Iterator<String> it2 = ApmCpuManager.getInstance().getCpuSceneSet().iterator();
            while (it2.hasNext()) {
                String next2 = it2.next();
                if (c1282330jMi.LJII.containsKey(next2)) {
                    double dDoubleValue2 = c1282330jMi.LJII.get(next2).doubleValue();
                    if (dDoubleValue2 >= 0.0d && d > dDoubleValue2) {
                        return true;
                    }
                }
            }
        }
        if (d > c1282330jMi.LIZLLL) {
            return true;
        }
        return false;
    }
}
