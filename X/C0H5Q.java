package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.entity.BatteryLogEntity;
import com.bytedance.apm.logging.DebugLogger;
import com.bytedance.apm.logging.Logger;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.apm.util.ListUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: X.0H5Q, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H5Q {
    public volatile boolean LIZ;
    public String LIZJ;
    public C0H5O LIZLLL;
    public String LIZIZ = "";
    public final LinkedList<BatteryLogEntity> LJ = new LinkedList<>();

    public final C0H5O LIZIZ() {
        if (this.LIZLLL == null) {
            if (C0H5O.LJ == null) {
                synchronized (C0H5O.class) {
                    if (C0H5O.LJ == null) {
                        C0H5O.LJ = new C0H5O();
                    }
                }
            }
            this.LIZLLL = C0H5O.LJ;
        }
        return this.LIZLLL;
    }

    public final JSONObject LIZJ() {
        JSONObject jSONObjectLIZIZ;
        JSONObject jSONObject = new JSONObject();
        List<BatteryLogEntity> listLIZ = LIZ(0L, true);
        if (ListUtils.isEmpty(listLIZ)) {
            return jSONObject;
        }
        C0H5T c0h5t = new C0H5T();
        Map<String, C0H5V> map = C0H5U.LIZ.h;
        StringBuilder sb = new StringBuilder();
        String startUuid = null;
        for (BatteryLogEntity batteryLogEntity : listLIZ) {
            if (startUuid == null || !startUuid.equals(batteryLogEntity.getStartUuid())) {
                startUuid = batteryLogEntity.getStartUuid();
                sb.append(startUuid);
            }
            if ("ground_record".equals(batteryLogEntity.type)) {
                if (batteryLogEntity.isFront()) {
                    c0h5t.LIZ += batteryLogEntity.getAccumulation();
                } else {
                    c0h5t.LIZIZ += batteryLogEntity.getAccumulation();
                }
            } else {
                C0H5V c0h5v = (C0H5V) ((ConcurrentHashMap) map).get(batteryLogEntity.type);
                if (c0h5v != null) {
                    c0h5v.LIZJ(c0h5t, batteryLogEntity);
                }
            }
        }
        BatteryLogEntity batteryLogEntity2 = (BatteryLogEntity) listLIZ.get(0);
        c0h5t.LJIIL = batteryLogEntity2.isMainProcess();
        c0h5t.LJIILIIL = batteryLogEntity2.getProcessName();
        c0h5t.LJIILJJIL = sb.toString();
        try {
            jSONObjectLIZIZ = c0h5t.LIZIZ(true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.bat13.in.BatteryDataManager", "getMainThreadBatteryData", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (jSONObjectLIZIZ != null) {
            return jSONObjectLIZIZ;
        }
        return jSONObject;
    }

    public final void LIZLLL(final BatteryLogEntity batteryLogEntity) {
        if (batteryLogEntity == null) {
            return;
        }
        if (ApmContext.isDebugMode()) {
            String str = DebugLogger.TAG_BATTERY;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("record batteryLog: ");
            sb.append(batteryLogEntity.toString());
            Logger.i(str, StringBuilderCache.release(sb));
        }
        AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0H5P
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0H5Q c0h5q = this.b;
                BatteryLogEntity batteryLogEntity2 = batteryLogEntity;
                c0h5q.getClass();
                if (ApmContext.isDebugMode()) {
                    String str2 = DebugLogger.TAG_BATTERY;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("record batteryLog: ");
                    sb2.append(batteryLogEntity2.toString());
                    sb2.append(" , mReportedInMainProcess: ");
                    sb2.append(c0h5q.LIZ);
                    Logger.i(str2, StringBuilderCache.release(sb2));
                }
                if (!c0h5q.LIZ && ApmContext.isMainProcess()) {
                    batteryLogEntity2.setScene(c0h5q.LIZIZ);
                    synchronized (c0h5q.LJ) {
                        if (c0h5q.LJ.size() > 100) {
                            c0h5q.LJ.poll();
                        }
                        c0h5q.LJ.add(batteryLogEntity2);
                    }
                    return;
                }
                if (TextUtils.isEmpty(c0h5q.LIZJ)) {
                    c0h5q.LIZJ = String.valueOf(System.currentTimeMillis());
                }
                batteryLogEntity2.setMainProcess(ApmContext.isMainProcess());
                batteryLogEntity2.setProcessName(ApmContext.getCurrentProcessName());
                batteryLogEntity2.setStartUuid(c0h5q.LIZJ);
                if (TextUtils.isEmpty(batteryLogEntity2.getScene())) {
                    batteryLogEntity2.setScene(c0h5q.LIZIZ);
                }
                try {
                    if (ApmContext.isDebugMode()) {
                        String str3 = DebugLogger.TAG_BATTERY;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("saveBatteryLog into db: ");
                        sb3.append(batteryLogEntity2);
                        Logger.i(str3, StringBuilderCache.release(sb3));
                    }
                    c0h5q.LIZIZ().LJFF(batteryLogEntity2);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.apm.bat13.in.BatteryDataManager", "saveBatteryLog", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    public final List LIZ(long j, boolean z) {
        List listLIZJ;
        try {
            C0H5O c0h5oLIZIZ = LIZIZ();
            synchronized (c0h5oLIZIZ) {
                if (z) {
                    listLIZJ = c0h5oLIZIZ.LIZJ("main_process = 1 AND delete_flag = 0", null, c0h5oLIZIZ);
                } else {
                    listLIZJ = c0h5oLIZIZ.LIZJ("main_process = 0 AND delete_flag = 0 AND timestamp <= ? ", new String[]{String.valueOf(j)}, c0h5oLIZIZ);
                }
            }
            return listLIZJ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.bat13.in.BatteryDataManager", "getBatteryLog", "java/lang/Exception", ProfileManager.VERSION);
            return Collections.emptyList();
        }
    }

    public static boolean LJ(C0H5T c0h5t, List list) {
        Map<String, C0H5V> map = C0H5U.LIZ.h;
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        String startUuid = null;
        while (it.hasNext()) {
            BatteryLogEntity batteryLogEntity = (BatteryLogEntity) it.next();
            if (startUuid == null || !startUuid.equals(batteryLogEntity.getStartUuid())) {
                startUuid = batteryLogEntity.getStartUuid();
                sb.append(startUuid);
            }
            if ("ground_record".equals(batteryLogEntity.type)) {
                if (batteryLogEntity.isFront()) {
                    c0h5t.LIZ += batteryLogEntity.getAccumulation();
                } else {
                    c0h5t.LIZIZ += batteryLogEntity.getAccumulation();
                }
            } else {
                C0H5V c0h5v = (C0H5V) ((ConcurrentHashMap) map).get(batteryLogEntity.type);
                if (c0h5v != null) {
                    c0h5v.LIZJ(c0h5t, batteryLogEntity);
                }
            }
        }
        BatteryLogEntity batteryLogEntity2 = (BatteryLogEntity) list.get(0);
        boolean zIsMainProcess = batteryLogEntity2.isMainProcess();
        c0h5t.LJIIL = zIsMainProcess;
        if (!zIsMainProcess || (c0h5t.LIZ > 60000 && c0h5t.LIZIZ > 5000)) {
            c0h5t.LJIILIIL = batteryLogEntity2.getProcessName();
            c0h5t.LJIILJJIL = sb.toString();
            return c0h5t.LIZJ(true);
        }
        c0h5t.LIZ();
        if (ApmContext.isDebugMode()) {
            Logger.w(DebugLogger.TAG_BATTERY, "main process front or back duration is not valid, stop report ");
        }
        return false;
    }
}
