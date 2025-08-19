package X;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import android.os.SystemClock;
import com.bytedance.apm.data.type.ExceptionLogData;
import com.bytedance.apm.entity.BatteryLogEntity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0jV0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1287470jV0 extends AbstractC1287520jV5<C1287500jV3> implements C02VS {
    public int[] LJ;
    public int LJFF;
    public final List<Long> LJI;
    public int LJII;
    public final Object LJIIIIZZ;
    public final List<Long> LJIIIZ;

    @Override // X.C02VS
    public final String LJ() {
        return "android.app.IAlarmManager";
    }

    public C1287470jV0() {
        super("alarm");
        this.LJI = new ArrayList();
        this.LJIIIIZZ = new Object();
        this.LJIIIZ = new ArrayList();
    }

    @Override // X.C0H5V
    public final void LIZ() {
        this.LIZJ = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this.LJIIIIZZ) {
            ((ArrayList) this.LJI).add(Long.valueOf(jCurrentTimeMillis));
        }
    }

    @Override // X.C0H5V
    public final void onBack() {
        this.LIZJ = false;
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this.LJIIIIZZ) {
            ((ArrayList) this.LJI).add(Long.valueOf(jCurrentTimeMillis));
        }
    }

    public final void LJII(Object[] objArr) {
        long j;
        String string;
        C1287500jV3 c1287500jV3 = new C1287500jV3();
        boolean z = false;
        int i = 0;
        int iHashCode = -1;
        for (Object obj : objArr) {
            if ((obj instanceof Integer) && !z) {
                c1287500jV3.LJ = ((Integer) obj).intValue();
                z = true;
            } else if (obj instanceof Long) {
                if (i == 0) {
                    long jLongValue = ((Long) obj).longValue();
                    c1287500jV3.LIZ = jLongValue;
                    int i2 = c1287500jV3.LJ;
                    if (i2 != 1 && i2 != 0) {
                        jLongValue = (jLongValue + System.currentTimeMillis()) - SystemClock.elapsedRealtime();
                    }
                    c1287500jV3.LIZ = jLongValue;
                } else if (i == 2) {
                    c1287500jV3.LJFF = ((Long) obj).longValue();
                }
                i++;
            } else if (obj instanceof PendingIntent) {
                PendingIntent pendingIntent = (PendingIntent) obj;
                if (Build.VERSION.SDK_INT <= 23 && pendingIntent != null) {
                    string = ((Intent) Reflect.on(pendingIntent).call("getIntent").get()).toString();
                } else {
                    string = "";
                }
                c1287500jV3.LJI = string;
                iHashCode = pendingIntent.hashCode();
            }
        }
        if (iHashCode != -1) {
            if (c1287500jV3.LJFF == 0) {
                j = c1287500jV3.LIZ;
            } else {
                j = -1;
            }
            c1287500jV3.LIZIZ = j;
            if (C0H5U.LIZ.l) {
                c1287500jV3.LIZJ = ThreadMethodProxy.currentThread().getName();
                c1287500jV3.LIZLLL = ThreadMethodProxy.currentThread().getStackTrace();
            }
            this.LIZLLL.put(Integer.valueOf(iHashCode), c1287500jV3);
        }
    }

    @Override // X.C0H5V
    public final void LIZJ(C0H5T c0h5t, BatteryLogEntity batteryLogEntity) {
        if (!this.LIZ.equals(batteryLogEntity.type)) {
            return;
        }
        if (batteryLogEntity.isBack()) {
            c0h5t.LJIIJ += batteryLogEntity.getAccumulation();
        } else {
            c0h5t.LJFF += batteryLogEntity.getAccumulation();
        }
    }

    @Override // X.C02VS
    public final void LIZIZ(Method method, Object[] objArr) {
        int iHashCode;
        try {
            String name = method.getName();
            if ("set".equals(name)) {
                LJII(objArr);
                return;
            }
            if ("remove".equals(name)) {
                Object obj = objArr[0];
                if (obj != null && (obj instanceof PendingIntent)) {
                    iHashCode = obj.hashCode();
                } else {
                    iHashCode = -1;
                }
                C1287500jV3 c1287500jV3 = (C1287500jV3) this.LIZLLL.get(Integer.valueOf(iHashCode));
                if (c1287500jV3 != null && c1287500jV3.LJFF > 0) {
                    c1287500jV3.LIZIZ = System.currentTimeMillis();
                    this.LIZLLL.put(Integer.valueOf(iHashCode), c1287500jV3);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.bat13.sta28.BatteryAlarmStatsImpl", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractC1287520jV5
    public final void LJI(long j, long j2) {
        int i = 0;
        this.LJFF = 0;
        this.LJ = new int[2];
        ((ArrayList) this.LJIIIZ).add(Long.valueOf(j));
        synchronized (this.LJIIIIZZ) {
            ((ArrayList) this.LJIIIZ).addAll(this.LJI);
            ((ArrayList) this.LJI).clear();
        }
        ((ArrayList) this.LJIIIZ).add(Long.valueOf(j2));
        this.LJII = 1;
        while (this.LJII < ((ArrayList) this.LJIIIZ).size()) {
            super.LJI(((Long) ((ArrayList) this.LJIIIZ).get(this.LJII - 1)).longValue(), ((Long) ((ArrayList) this.LJIIIZ).get(this.LJII)).longValue());
            this.LJII++;
        }
        int[] iArr = this.LJ;
        if (iArr[0] + iArr[1] != 0) {
            int size = ((ArrayList) this.LJIIIZ).size();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!this.LIZJ ? size % 2 != 1 : size % 2 != 0) {
                C0H5Q c0h5q = C0H5R.LIZ;
                c0h5q.LIZLLL(new BatteryLogEntity(true, jCurrentTimeMillis, this.LIZ, iArr[0]));
                c0h5q.LIZLLL(new BatteryLogEntity(false, jCurrentTimeMillis, this.LIZ, iArr[1]));
            } else {
                C0H5Q c0h5q2 = C0H5R.LIZ;
                c0h5q2.LIZLLL(new BatteryLogEntity(false, jCurrentTimeMillis, this.LIZ, iArr[0]));
                c0h5q2.LIZLLL(new BatteryLogEntity(true, jCurrentTimeMillis, this.LIZ, iArr[1]));
            }
        }
        ((ArrayList) this.LJIIIZ).clear();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        int[] iArr2 = this.LJ;
        double d = iArr2[0] + iArr2[1];
        double d2 = jCurrentTimeMillis2 - this.LIZIZ;
        double d3 = (d / d2) * 60000.0d * 10.0d;
        double d4 = (this.LJFF / d2) * 60000.0d * 10.0d;
        if (d3 >= C1287450jUy.LIZLLL) {
            i = 49;
        }
        if (d4 >= C1287450jUy.LJ) {
            i |= 50;
        }
        if (i != 0) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("issue_type", i).put("wake_up_count", d3).put("normal_count", d4);
                ConcurrentHashMap<Integer, T> concurrentHashMap = this.LIZLLL;
                if (concurrentHashMap != 0 && concurrentHashMap.size() > 0) {
                    JSONArray jSONArray = new JSONArray();
                    Iterator it = this.LIZLLL.values().iterator();
                    while (it.hasNext()) {
                        jSONArray.put(((C1287500jV3) it.next()).LIZIZ());
                    }
                    jSONObject.put("detail", jSONArray);
                }
                C1283920jPH.LIZ(jSONObject);
                C1284700jQX.LJI().LIZIZ(new ExceptionLogData("battery_trace", jSONObject));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.apm.bat13.sta28.BatteryAlarmStatsImpl", "reportIssue", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    @Override // X.AbstractC1287520jV5
    public final void LJFF(AbstractC1287560jV9 abstractC1287560jV9, long j, long j2) {
        int i;
        C1287500jV3 c1287500jV3 = (C1287500jV3) abstractC1287560jV9;
        long j3 = c1287500jV3.LJFF;
        if (j3 <= 0) {
            long j4 = c1287500jV3.LIZ;
            if (j <= j4 && j4 <= j2) {
                i = 1;
            } else {
                return;
            }
        } else {
            long j5 = c1287500jV3.LIZ;
            if (j5 < j) {
                j5 = (j + j3) - ((j - j5) % j3);
            }
            long j6 = c1287500jV3.LIZIZ;
            if (j6 <= j2 && j6 > 0) {
                j2 = j6;
            }
            long j7 = j2 - j5;
            if (j7 <= 0) {
                return;
            } else {
                i = ((int) (j7 / j3)) + 1;
            }
        }
        int i2 = c1287500jV3.LJ;
        if (i2 != 2 && i2 != 0) {
            this.LJFF += i;
            return;
        }
        int[] iArr = this.LJ;
        int i3 = this.LJII % 2;
        iArr[i3] = iArr[i3] + i;
    }
}
