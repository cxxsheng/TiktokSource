package X;

import android.text.TextUtils;
import com.bytedance.apm.data.type.ExceptionLogData;
import com.bytedance.apm.entity.BatteryLogEntity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0jV2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1287490jV2 extends AbstractC1287540jV7<C1287530jV6> implements C02VS {
    @Override // X.C02VS
    public final String LJ() {
        return "android.location.ILocationManager";
    }

    public C1287490jV2() {
        super("location");
    }

    public final void LJIIJJI(Object[] objArr) {
        if (objArr[0] != null) {
            LJIIIIZZ();
            if (C0H5U.LIZ.l) {
                int iHashCode = objArr[0].hashCode();
                AbstractC1287560jV9 abstractC1287560jV9 = (AbstractC1287560jV9) this.LIZLLL.get(Integer.valueOf(iHashCode));
                if (abstractC1287560jV9 != null) {
                    abstractC1287560jV9.LIZIZ = System.currentTimeMillis();
                    this.LIZLLL.put(Integer.valueOf(iHashCode), abstractC1287560jV9);
                }
            }
        }
    }

    public final void LJIIL(Object[] objArr) {
        Object obj;
        synchronized (this) {
            this.LJ++;
            if (this.LJ == 1) {
                this.LJII = System.currentTimeMillis();
            }
        }
        if (C0H5U.LIZ.l && objArr[0] != null && (obj = objArr[1]) != null) {
            int iHashCode = obj.hashCode();
            AbstractC1287560jV9 abstractC1287560jV9 = (AbstractC1287560jV9) this.LIZLLL.get(Integer.valueOf(iHashCode));
            AbstractC1287560jV9 abstractC1287560jV92 = abstractC1287560jV9;
            if (abstractC1287560jV9 == null) {
                C1287530jV6 c1287530jV6 = new C1287530jV6();
                c1287530jV6.LIZIZ = -1L;
                c1287530jV6.LJ = objArr[0].toString();
                abstractC1287560jV92 = c1287530jV6;
            }
            abstractC1287560jV92.LIZ = System.currentTimeMillis();
            abstractC1287560jV92.LIZIZ = -1L;
            abstractC1287560jV92.LIZLLL = ThreadMethodProxy.currentThread().getStackTrace();
            abstractC1287560jV92.LIZJ = ThreadMethodProxy.currentThread().getName();
            this.LIZLLL.put(Integer.valueOf(iHashCode), abstractC1287560jV92);
            throw null;
        }
    }

    @Override // X.C02VS
    public final void LIZIZ(Method method, Object[] objArr) {
        try {
            String name = method.getName();
            if (TextUtils.equals(name, "requestLocationUpdates")) {
                LJIIL(objArr);
            } else if (TextUtils.equals(name, "removeUpdates")) {
                LJIIJJI(objArr);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.bat13.sta28.BatteryLocStatsImpl", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C0H5V
    public final void LIZJ(C0H5T c0h5t, BatteryLogEntity batteryLogEntity) {
        if (this.LIZ.equals(batteryLogEntity.type)) {
            if (batteryLogEntity.isFront()) {
                c0h5t.LIZLLL += batteryLogEntity.getAccumulation();
            } else {
                c0h5t.LJIIIIZZ += batteryLogEntity.getAccumulation();
            }
        }
    }

    @Override // X.AbstractC1287540jV7
    public final void LJIIIZ(double d, double d2) {
        int i;
        if (d >= C1287450jUy.LJII) {
            i = 33;
        } else {
            i = 0;
        }
        if (d2 >= C1287450jUy.LJI) {
            i |= 34;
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
                    jSONArray.put(((C1287530jV6) it.next()).LIZIZ());
                }
                jSONObject.put("detail", jSONArray);
            }
            C1283920jPH.LIZ(jSONObject);
            C1284700jQX.LJI().LIZIZ(new ExceptionLogData("battery_trace", jSONObject));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm.bat13.sta28.BatteryLocStatsImpl", "reportAccumulatedIssue", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractC1287540jV7
    public final void LJIIJ(AbstractC1287560jV9 abstractC1287560jV9, long j) {
        C1287530jV6 c1287530jV6 = (C1287530jV6) abstractC1287560jV9;
        if (j >= C1287450jUy.LJFF) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("issue_type", 32).put("single_hold_time", j);
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(c1287530jV6.LIZIZ());
                jSONObject.put("detail", jSONArray);
                C1283920jPH.LIZ(jSONObject);
                C1284700jQX.LJI().LIZIZ(new ExceptionLogData("battery_trace", jSONObject));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.apm.bat13.sta28.BatteryLocStatsImpl", "reportSingleIssue", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
