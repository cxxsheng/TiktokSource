package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.serviceapi.defaults.monitor.BdpMonitor;
import com.minigame.merge.miniapphost.ubasicbase.ucbase.service.monitor.UcMonitor;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONObject;

/* renamed from: X.0JCn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C492380JCn {
    public static LinkedList<C492410JCq> LIZ = new LinkedList<>();

    public static void LIZIZ(BdpMonitor bdpMonitor) {
        Iterator<C492410JCq> it = LIZ.iterator();
        while (it.hasNext()) {
            C492410JCq next = it.next();
            int i = C492370JCm.LIZ[next.LIZ.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                BdpLogger.e("UcMonitorCache", "unknow report type");
                            } else {
                                bdpMonitor.monitorEvent(next.LIZIZ, next.LJI, next.LJII, next.LJ);
                            }
                        } else {
                            bdpMonitor.monitorCommonLog(next.LJFF, next.LJ);
                        }
                    } else {
                        bdpMonitor.monitorDuration(next.LIZIZ, next.LIZLLL, next.LJ);
                    }
                } else {
                    bdpMonitor.monitorStatusRate(next.LIZIZ, next.LIZJ, next.LJ);
                }
            } else {
                bdpMonitor.monitorStatusAndDuration(next.LIZIZ, next.LIZJ, next.LIZLLL, next.LJ);
            }
        }
        LIZ.clear();
        LIZ = null;
    }

    public static synchronized void LIZ(UcMonitor.MonitorType monitorType, String str, int i, JSONObject jSONObject, JSONObject jSONObject2, String str2, JSONObject jSONObject3, JSONObject jSONObject4) {
        LinkedList<C492410JCq> linkedList = LIZ;
        if (linkedList != null) {
            linkedList.add(new C492410JCq(monitorType, str, i, jSONObject, jSONObject2, str2, jSONObject3, jSONObject4));
        } else {
            BdpLogger.e("UcMonitorCache", "queueCacheItem error");
        }
    }
}
