package X;

import android.os.IBinder;
import com.bytedance.apm.data.type.ExceptionLogData;
import com.bytedance.apm.entity.BatteryLogEntity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jV1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1287480jV1 extends AbstractC1287540jV7<C1287510jV4> implements C02VS {
    @Override // X.C02VS
    public final String LJ() {
        return "android.os.IPowerManager";
    }

    public C1287480jV1() {
        super("power");
    }

    public final void LJIIL(Object[] objArr) {
        Object obj;
        LJIIIIZZ();
        if (C0H5U.LIZ.l && objArr.length == 2 && (obj = objArr[0]) != null && (obj instanceof IBinder)) {
            int iHashCode = obj.hashCode();
            AbstractC1287560jV9 abstractC1287560jV9 = (AbstractC1287560jV9) this.LIZLLL.get(Integer.valueOf(iHashCode));
            if (abstractC1287560jV9 != null) {
                abstractC1287560jV9.LIZIZ = System.currentTimeMillis();
                this.LIZLLL.put(Integer.valueOf(iHashCode), abstractC1287560jV9);
            }
        }
    }

    public final void LJIIJJI(Object[] objArr) {
        Object obj;
        AbstractC1287560jV9 abstractC1287560jV9;
        synchronized (this) {
            this.LJ++;
            if (this.LJ == 1) {
                this.LJII = System.currentTimeMillis();
            }
        }
        if (C0H5U.LIZ.l && objArr.length <= 6 && objArr.length >= 4 && (obj = objArr[0]) != null && (obj instanceof IBinder)) {
            int iHashCode = obj.hashCode();
            if (!this.LIZLLL.containsKey(Integer.valueOf(iHashCode))) {
                C1287510jV4 c1287510jV4 = new C1287510jV4();
                Object obj2 = objArr[1];
                if (obj2 != null && (obj2 instanceof Integer)) {
                    c1287510jV4.LJ = ((Integer) obj2).intValue();
                    Object obj3 = objArr[2];
                    if (obj3 != null && (obj3 instanceof String)) {
                        c1287510jV4.LJFF = (String) obj3;
                        c1287510jV4.LIZIZ = -1L;
                        abstractC1287560jV9 = c1287510jV4;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } else {
                AbstractC1287560jV9 abstractC1287560jV92 = (AbstractC1287560jV9) this.LIZLLL.get(Integer.valueOf(iHashCode));
                abstractC1287560jV9 = abstractC1287560jV92;
                if (abstractC1287560jV92 == null) {
                    return;
                }
            }
            abstractC1287560jV9.LIZLLL = ThreadMethodProxy.currentThread().getStackTrace();
            abstractC1287560jV9.LIZJ = ThreadMethodProxy.currentThread().getName();
            abstractC1287560jV9.LIZ = System.currentTimeMillis();
            this.LIZLLL.put(Integer.valueOf(iHashCode), abstractC1287560jV9);
        }
    }

    @Override // X.C02VS
    public final synchronized void LIZIZ(Method method, Object[] objArr) {
        try {
            String name = method.getName();
            if ("acquireWakeLock".equals(name)) {
                LJIIJJI(objArr);
            } else if ("releaseWakeLock".equals(name)) {
                LJIIL(objArr);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.bat13.sta28.BatteryWakeLockStatsImpl", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C0H5V
    public final void LIZJ(C0H5T c0h5t, BatteryLogEntity batteryLogEntity) {
        if (this.LIZ.equals(batteryLogEntity.type)) {
            if (batteryLogEntity.isFront()) {
                c0h5t.LJ += batteryLogEntity.getAccumulation();
            } else {
                c0h5t.LJIIIZ += batteryLogEntity.getAccumulation();
            }
        }
    }

    @Override // X.AbstractC1287540jV7
    public final void LJIIIZ(double d, double d2) {
        int i;
        if (d >= C1287450jUy.LIZJ) {
            i = 17;
        } else {
            i = 0;
        }
        if (d2 >= C1287450jUy.LIZIZ) {
            i |= 18;
        }
        if (i == 0) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("issue_type", i).put("total_hold_time", d).put("total_acquire_count", d2);
            ConcurrentHashMap<Integer, T> concurrentHashMap = this.LIZLLL;
            if (concurrentHashMap != 0 && concurrentHashMap.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                Iterator it = this.LIZLLL.values().iterator();
                while (it.hasNext()) {
                    jSONArray.put(((C1287510jV4) it.next()).LIZIZ());
                }
                jSONObject.put("detail", jSONArray);
            }
            C1283920jPH.LIZ(jSONObject);
            C1284700jQX.LJI().LIZIZ(new ExceptionLogData("battery_trace", jSONObject));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm.bat13.sta28.BatteryWakeLockStatsImpl", "reportAccumulatedIssue", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractC1287540jV7
    public final void LJIIJ(AbstractC1287560jV9 abstractC1287560jV9, long j) throws JSONException {
        C1287510jV4 c1287510jV4 = (C1287510jV4) abstractC1287560jV9;
        if (j >= C1287450jUy.LIZ) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("event_type", "battery_trace");
                jSONObject.put("issue_type", 16).put("single_hold_time", j).put("wake_lock_info", c1287510jV4.toString());
                C1283920jPH.LIZ(jSONObject);
                C1284700jQX.LJI().LIZIZ(new ExceptionLogData("battery_trace", jSONObject));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.bat13.sta28.BatteryWakeLockStatsImpl", "reportSingleIssue", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }
}
