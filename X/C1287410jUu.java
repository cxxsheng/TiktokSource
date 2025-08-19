package X;

import android.app.Activity;
import android.os.Build;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.core.ActivityLifeObserver;
import com.bytedance.apm.entity.BatteryLogEntity;
import com.bytedance.apm.logging.DebugLogger;
import com.bytedance.apm.logging.Logger;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.apm.util.CommonMonitorUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.news.common.service.manager.ServiceManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.slardar.config.IConfigManager;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: X.0jUu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1287410jUu extends AbstractC1283320jOJ {
    public final Map<String, C0H5V> h = new ConcurrentHashMap();
    public long i = -1;
    public boolean j;
    public long k;
    public boolean l;

    @Override // X.AbstractC1283320jOJ
    public final boolean LIZJ() {
        return true;
    }

    @Override // X.AbstractC1283320jOJ
    public final long LJIIIIZZ() {
        return this.k * 60000;
    }

    public C1287410jUu() {
        this.e = "battery";
    }

    @Override // X.AbstractC1283320jOJ, com.bytedance.services.slardar.config.IConfigListener
    public final void onReady() {
        super.onReady();
        C0H5Q c0h5q = C0H5R.LIZ;
        c0h5q.getClass();
        AsyncEventManager.getInstance().post(new C0H5S(c0h5q));
    }

    public final void LJIIIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.i != -1) {
            C0H5Q c0h5q = C0H5R.LIZ;
            c0h5q.LIZIZ = ActivityLifeObserver.getInstance().getTopActivityClassName();
            c0h5q.LIZLLL(new BatteryLogEntity(this.j, jCurrentTimeMillis, "ground_record", jCurrentTimeMillis - this.i));
        }
        this.i = jCurrentTimeMillis;
    }

    @Override // X.AbstractC1283320jOJ
    public final void LJ() {
        if (ApmContext.isDebugMode()) {
            String str = DebugLogger.TAG_BATTERY;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onTimer record, current is background? : ");
            sb.append(ActivityLifeObserver.getInstance().isForeground());
            Logger.i(str, StringBuilderCache.release(sb));
        }
        LJIIIZ();
        Iterator it = ((ConcurrentHashMap) this.h).values().iterator();
        while (it.hasNext()) {
            ((C0H5V) it.next()).LIZLLL();
        }
    }

    @Override // X.AbstractC1283320jOJ
    public final void LIZLLL() {
        if (Build.VERSION.SDK_INT > 29) {
            return;
        }
        this.j = ActivityLifeObserver.getInstance().isForeground();
        this.i = System.currentTimeMillis();
        C1287470jV0 c1287470jV0 = new C1287470jV0();
        C1287490jV2 c1287490jV2 = new C1287490jV2();
        C1287480jV1 c1287480jV1 = new C1287480jV1();
        try {
            C02VP c02vp = new C02VP();
            ((HashMap) c02vp.LIZ).put("alarm", c1287470jV0);
            ((HashMap) c02vp.LIZ).put("location", c1287490jV2);
            ((HashMap) c02vp.LIZ).put("power", c1287480jV1);
            c02vp.LIZ();
            AbstractC1287430jUw abstractC1287430jUw = new AbstractC1287430jUw() { // from class: X.0jUx
                public long LIZLLL;

                @Override // X.AbstractC1287430jUw, X.C0H5V
                public final void LIZ() {
                    AsyncEventManager.getInstance().post(new RunnableC1287460jUz(this, this.LIZ));
                    this.LIZ = true;
                }

                @Override // X.AbstractC1287430jUw, X.C0H5V
                public final void onBack() {
                    AsyncEventManager.getInstance().post(new RunnableC1287460jUz(this, this.LIZ));
                    this.LIZ = false;
                }

                @Override // X.AbstractC1287430jUw
                public final void LIZIZ(boolean z) throws Throwable {
                    long appCpuActiveTime = CommonMonitorUtil.getAppCpuActiveTime();
                    long j = appCpuActiveTime - this.LIZLLL;
                    if (j > 0) {
                        LJ(j, z);
                        this.LIZLLL = appCpuActiveTime;
                    }
                }

                @Override // X.C0H5V
                public final void LIZJ(C0H5T c0h5t, BatteryLogEntity batteryLogEntity) {
                    if (batteryLogEntity.isFront()) {
                        c0h5t.LIZJ += (long) ((batteryLogEntity.getAccumulation() / CommonMonitorUtil.getScClkTck(100L)) * 1000.0d);
                    } else {
                        c0h5t.LJII += (long) ((batteryLogEntity.getAccumulation() / CommonMonitorUtil.getScClkTck(100L)) * 1000.0d);
                    }
                }
            };
            AbstractC1287430jUw abstractC1287430jUw2 = new AbstractC1287430jUw() { // from class: X.0jUv
                public volatile boolean LIZLLL;
                public long LJ = -1;
                public long LJFF = -1;
                public final C1286820jTx LJI = C1287100jUP.LIZ;

                public final void LJFF() {
                    if (!this.LIZLLL) {
                        this.LIZLLL = true;
                    }
                    long jLJII = this.LJI.LIZ.LJII();
                    long jLJFF = this.LJI.LIZ.LJFF();
                    if (this.LJFF > -1) {
                        long j = this.LJ;
                        if (j > -1) {
                            LJ(jLJII - j, true);
                            LJ(jLJFF - this.LJFF, false);
                        }
                    }
                    this.LJ = jLJII;
                    this.LJFF = jLJFF;
                }

                @Override // X.AbstractC1287430jUw
                public final void LIZIZ(boolean z) {
                    if (this.LIZJ) {
                        try {
                            LJFF();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.apm.bat13.sta28.BatteryTrafficStatsImpl", "computeValue", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }

                @Override // X.C0H5V
                public final void LIZJ(C0H5T c0h5t, BatteryLogEntity batteryLogEntity) {
                    if (batteryLogEntity.isFront()) {
                        c0h5t.LJI += batteryLogEntity.getAccumulation();
                    } else {
                        c0h5t.LJIIJJI += batteryLogEntity.getAccumulation();
                    }
                }
            };
            ((ConcurrentHashMap) this.h).put("alarm", c1287470jV0);
            ((ConcurrentHashMap) this.h).put("cpu_active_time", abstractC1287430jUw);
            ((ConcurrentHashMap) this.h).put("traffic", abstractC1287430jUw2);
            ((ConcurrentHashMap) this.h).put("location", c1287490jV2);
            ((ConcurrentHashMap) this.h).put("power", c1287480jV1);
            AsyncEventManager.getInstance().addTimeTask(this);
            if (ApmContext.isMainProcess() && this.a) {
                C0H5Q c0h5q = C0H5R.LIZ;
                c0h5q.getClass();
                AsyncEventManager.getInstance().post(new C0H5S(c0h5q));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.bat13.BatteryCollector", "oin", "java/lang/Exception", ProfileManager.VERSION);
            if (ApmContext.isDebugMode()) {
                String str = DebugLogger.TAG_BATTERY;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Binder hook failed: ");
                sb.append(e.getMessage());
                Logger.e(str, StringBuilderCache.release(sb));
            }
            ActivityLifeObserver.getInstance().unregister(this);
            ((IConfigManager) ServiceManager.getService(IConfigManager.class)).unregisterConfigListener(this);
        }
    }

    @Override // X.AbstractC1283320jOJ, com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onBackground(Activity activity) {
        super.onBackground(activity);
        if (ApmContext.isDebugMode()) {
            Logger.i(DebugLogger.TAG_BATTERY, "onChangeToBack, record data");
        }
        LJIIIZ();
        Iterator it = ((ConcurrentHashMap) this.h).values().iterator();
        while (it.hasNext()) {
            ((C0H5V) it.next()).onBack();
        }
        this.j = false;
    }

    @Override // X.AbstractC1283320jOJ, com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onFront(Activity activity) {
        super.onFront(activity);
        if (ApmContext.isDebugMode()) {
            Logger.i(DebugLogger.TAG_BATTERY, "onChangeToFront, record data");
        }
        LJIIIZ();
        Iterator it = ((ConcurrentHashMap) this.h).values().iterator();
        while (it.hasNext()) {
            ((C0H5V) it.next()).LIZ();
        }
        this.j = true;
    }

    @Override // X.AbstractC1283320jOJ
    public final void LIZ(JSONObject jSONObject) {
        this.k = jSONObject.optLong("battery_record_interval", 10L);
        boolean z = false;
        int iOptInt = jSONObject.optInt("enable_upload", 0);
        if (ApmContext.isDebugMode()) {
            String str = DebugLogger.TAG_BATTERY;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mRecordInterval:");
            sb.append(this.k);
            sb.append(",mBatteryCollectEnabled");
            sb.append(iOptInt);
            Logger.e(str, StringBuilderCache.release(sb));
        }
        if (iOptInt <= 0 || this.k <= 0) {
            ((ConcurrentHashMap) this.h).clear();
            ActivityLifeObserver.getInstance().unregister(this);
            AsyncEventManager.getInstance().removeTimeTask(this);
        }
        if (jSONObject.optInt("trace_enable", 0) == 1) {
            z = true;
        }
        this.l = z;
        if (z) {
            C1287450jUy.LIZ = jSONObject.optLong("max_single_wake_lock_hold_time_second", 120L) * 1000;
            C1287450jUy.LIZIZ = jSONObject.optInt("max_total_wake_lock_acquire_count", 5);
            C1287450jUy.LIZJ = jSONObject.optLong("max_total_wake_lock_hold_time_second", 240L) * 1000;
            C1287450jUy.LIZLLL = jSONObject.optInt("max_wake_up_alarm_invoke_count", 5);
            C1287450jUy.LJ = jSONObject.optInt("max_normal_alarm_invoke_count", 10);
            C1287450jUy.LJFF = jSONObject.optLong("max_single_loc_request_time_second", 120L) * 1000;
            C1287450jUy.LJI = jSONObject.optInt("max_total_loc_request_count", 5);
            C1287450jUy.LJII = jSONObject.optLong("max_total_loc_request_time_second", 240L) * 1000;
        }
    }
}
