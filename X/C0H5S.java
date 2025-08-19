package X;

import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.entity.BatteryLogEntity;
import com.bytedance.apm.logging.DebugLogger;
import com.bytedance.apm.logging.Logger;
import com.bytedance.apm.util.ListUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* renamed from: X.0H5S, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H5S implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C0H5Q a;

    @Override // java.lang.Runnable
    public final void run() {
        LinkedList linkedList;
        boolean zLJ;
        C0H5Q c0h5q = this.a;
        c0h5q.getClass();
        if (ApmContext.isMainProcess()) {
            C0H5T c0h5t = new C0H5T();
            List listLIZ = c0h5q.LIZ(0L, true);
            if (!ListUtils.isEmpty(listLIZ)) {
                try {
                    zLJ = C0H5Q.LJ(c0h5t, listLIZ);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.apm.bat13.in.BatteryDataManager", "reportLastTimeBattery", "java/lang/Exception", ProfileManager.VERSION);
                    zLJ = false;
                }
                BatteryLogEntity batteryLogEntity = (BatteryLogEntity) listLIZ.get(listLIZ.size() - 1);
                long id = batteryLogEntity.getId();
                long time = batteryLogEntity.getTime();
                if (!zLJ) {
                    if (ApmContext.isDebugMode()) {
                        Logger.w(DebugLogger.TAG_BATTERY, "report main process data failed, clean data and stop calc data of other process");
                    }
                    try {
                        c0h5q.LIZIZ().LJI(id);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.apm.bat13.in.BatteryDataManager", "cleanBatteryLog", "java/lang/Exception", ProfileManager.VERSION);
                    }
                } else {
                    if (ApmContext.isDebugMode()) {
                        Logger.i(DebugLogger.TAG_BATTERY, "report main process data over, begin handle other process data");
                    }
                    List<BatteryLogEntity> listLIZ2 = c0h5q.LIZ(time, false);
                    HashMap map = new HashMap(4);
                    for (BatteryLogEntity batteryLogEntity2 : listLIZ2) {
                        String processName = batteryLogEntity2.getProcessName();
                        List list = (List) map.get(processName);
                        if (list != null) {
                            list.add(batteryLogEntity2);
                        } else {
                            LinkedList linkedList2 = new LinkedList();
                            linkedList2.add(batteryLogEntity2);
                            map.put(processName, linkedList2);
                        }
                    }
                    try {
                        Iterator it = map.values().iterator();
                        while (it.hasNext()) {
                            C0H5Q.LJ(c0h5t, (List) it.next());
                        }
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.apm.bat13.in.BatteryDataManager", "reportLastTimeBattery", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                    }
                    c0h5t.LJFF = c0h5t.LJIIZILJ;
                    c0h5t.LIZJ = c0h5t.LJIJJ;
                    c0h5t.LIZLLL = c0h5t.LJIJ;
                    c0h5t.LJI = c0h5t.LJIJJLI;
                    c0h5t.LJ = c0h5t.LJIJI;
                    c0h5t.LIZ = c0h5t.LJIILL;
                    c0h5t.LJIIJ = c0h5t.LJIL;
                    c0h5t.LJII = c0h5t.LJJIFFI;
                    c0h5t.LJIIIIZZ = c0h5t.LJJ;
                    c0h5t.LJIIJJI = c0h5t.LJJII;
                    c0h5t.LJIIIZ = c0h5t.LJJI;
                    c0h5t.LIZIZ = c0h5t.LJIILLIIL;
                    c0h5t.LJIIL = false;
                    c0h5t.LJIILIIL = "all_process";
                    try {
                        c0h5t.LIZJ(false);
                    } catch (Exception e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.apm.bat13.in.BatteryStatsRet", "reportOverallData", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    try {
                        c0h5q.LIZIZ().LJI(id);
                    } catch (Exception e5) {
                        CatcherTrace.reportThrowable(e5, "c.b.apm.bat13.in.BatteryDataManager", "cleanBatteryLog", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        }
        this.a.LIZ = true;
        synchronized (this.a.LJ) {
            linkedList = new LinkedList(this.a.LJ);
            this.a.LJ.clear();
        }
        Iterator it2 = linkedList.iterator();
        while (it2.hasNext()) {
            this.a.LIZLLL((BatteryLogEntity) it2.next());
        }
    }

    public C0H5S(C0H5Q c0h5q) {
        this.a = c0h5q;
    }
}
