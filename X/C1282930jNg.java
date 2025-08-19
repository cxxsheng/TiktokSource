package X;

import com.bytedance.apm.ApmContext;
import com.bytedance.apm6.cpu.ApmCpuManager;
import com.bytedance.apm6.hub.config.internal.ConfigManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0jNg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1282930jNg implements InterfaceC1283210jO8 {
    public C1282920jNf LIZ;
    public C1282330jMi LIZIZ;

    public C1282930jNg() {
        ConfigManager.getInstance().init();
        ConfigManager.getInstance().registerConfigListener(new InterfaceC1267160iyF() { // from class: X.0jNU
            @Override // X.InterfaceC1267160iyF
            public final void LIZ(JSONObject jSONObject) {
                JSONObject jSONObjectOptJSONObject;
                boolean z;
                boolean z2;
                boolean z3;
                boolean z4;
                C1282930jNg c1282930jNg = this.LIZ;
                c1282930jNg.getClass();
                if (jSONObject != null) {
                    try {
                        jSONObjectOptJSONObject = jSONObject.optJSONObject("performance_modules").optJSONObject("cpu");
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.apm6.per1.ba.BasePerfConfigParser", "pad", "java/lang/Throwable", ProfileManager.VERSION);
                        jSONObjectOptJSONObject = null;
                    }
                    if (jSONObjectOptJSONObject != null) {
                        c1282930jNg.LIZ = new C1282920jNf();
                        boolean z5 = false;
                        if (jSONObjectOptJSONObject.optInt("enable_upload", 0) == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        c1282930jNg.LIZ.LIZ = z;
                        if (jSONObjectOptJSONObject.optInt("enable_collect_all_process", 0) == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        c1282930jNg.LIZ.LIZIZ = z2;
                        long jOptLong = jSONObjectOptJSONObject.optLong("front_collect_interval", 0L);
                        if (jOptLong > 0) {
                            c1282930jNg.LIZ.LIZJ = jOptLong;
                        }
                        long jOptLong2 = jSONObjectOptJSONObject.optLong("back_collect_interval", 0L);
                        if (jOptLong2 > 0) {
                            c1282930jNg.LIZ.LIZLLL = jOptLong2;
                        }
                        long jOptLong3 = jSONObjectOptJSONObject.optLong("monitor_interval", 0L);
                        if (jOptLong3 > 0) {
                            c1282930jNg.LIZ.LJ = jOptLong3;
                        }
                        long jOptLong4 = jSONObjectOptJSONObject.optLong("front_thread_collect_interval", 0L);
                        if (jOptLong4 > 0) {
                            c1282930jNg.LIZ.LJFF = jOptLong4;
                        }
                        long jOptLong5 = jSONObjectOptJSONObject.optLong("back_thread_collect_interval", 0L);
                        if (jOptLong5 > 0) {
                            c1282930jNg.LIZ.LJI = jOptLong5;
                        }
                        c1282930jNg.LIZIZ = new C1282330jMi();
                        if (jSONObjectOptJSONObject.optInt("exception_switch", 0) == 1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        c1282930jNg.LIZIZ.LIZ = z3;
                        double dOptDouble = jSONObjectOptJSONObject.optDouble("exception_process_back_max_speed", 0.0d);
                        if (dOptDouble > 0.0d) {
                            c1282930jNg.LIZIZ.LIZJ = dOptDouble;
                        }
                        double dOptDouble2 = jSONObjectOptJSONObject.optDouble("exception_process_fore_max_speed", 0.0d);
                        if (dOptDouble2 > 0.0d) {
                            c1282930jNg.LIZIZ.LIZLLL = dOptDouble2;
                        }
                        if (jSONObjectOptJSONObject.optInt("main_thread_collect_enabled", 0) == 1) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        c1282930jNg.LIZIZ.LIZIZ = z4;
                        if (jSONObjectOptJSONObject.optInt("exception_collect_all_process", 0) == 1) {
                            z5 = true;
                        }
                        c1282930jNg.LIZIZ.LJFF = z5;
                        double dOptDouble3 = jSONObjectOptJSONObject.optDouble("exception_thread_max_usage", 0.0d);
                        if (dOptDouble3 > 0.0d) {
                            c1282930jNg.LIZIZ.LJ = dOptDouble3;
                        }
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("exception_fore_max_speed_scene");
                        HashMap map = new HashMap();
                        if (jSONObjectOptJSONObject2 != null) {
                            Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                double dOptDouble4 = jSONObjectOptJSONObject2.optDouble(next, 0.0d);
                                if (dOptDouble4 > 0.0d) {
                                    map.put(next, Double.valueOf(dOptDouble4));
                                }
                            }
                        }
                        c1282930jNg.LIZIZ.LJII = map;
                        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("exception_back_max_speed_scene");
                        HashMap map2 = new HashMap();
                        if (jSONObjectOptJSONObject3 != null) {
                            Iterator<String> itKeys2 = jSONObjectOptJSONObject3.keys();
                            while (itKeys2.hasNext()) {
                                String next2 = itKeys2.next();
                                double dOptDouble5 = jSONObjectOptJSONObject3.optDouble(next2, 0.0d);
                                if (dOptDouble5 > 0.0d) {
                                    map2.put(next2, Double.valueOf(dOptDouble5));
                                }
                            }
                        }
                        c1282930jNg.LIZIZ.LJI = map2;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(c1282930jNg.LIZ);
                    sb.append(" ");
                    sb.append(c1282930jNg.LIZIZ);
                    C1284320jPv.LIZ("APM-CPU", StringBuilderCache.release(sb));
                    C1282840jNX c1282840jNX = C1282940jNh.LIZ;
                    C1282920jNf c1282920jNf = c1282930jNg.LIZ;
                    c1282840jNX.getClass();
                    if (c1282920jNf != null) {
                        synchronized (C1282750jNO.class) {
                            C1282750jNO.LIZJ = true;
                            List<C1282860jNZ> list = C1282750jNO.LIZIZ;
                            if (!list.isEmpty()) {
                                Iterator<C1282860jNZ> it = list.iterator();
                                while (it.hasNext()) {
                                    C1283930jPI.LIZ(it.next());
                                }
                                ((LinkedList) C1282750jNO.LIZIZ).clear();
                            }
                        }
                        if (!ApmCpuManager.isPowerOpt()) {
                            c1282840jNX.LIZIZ.LIZIZ(c1282920jNf);
                            if (c1282920jNf.LIZ) {
                                c1282840jNX.LIZJ.LJ(c1282920jNf);
                            }
                        } else if ((ApmContext.isMainProcess() || c1282920jNf.LIZIZ) && c1282920jNf.LIZ) {
                            if (C1282840jNX.LJII) {
                                try {
                                    C1281950jM6 c1281950jM6LIZ = C1282060jMH.LIZ(ApmContext.getContext());
                                    c1282840jNX.LJI = c1281950jM6LIZ;
                                    c1282840jNX.LIZJ.LIZJ = c1281950jM6LIZ;
                                    c1282840jNX.LIZIZ.LJIIIIZZ = c1281950jM6LIZ;
                                } catch (Throwable th2) {
                                    CatcherTrace.reportThrowable(th2, "c.b.apm6.cpu5.col.CpuCollectManager", "ucon", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                            }
                            c1282840jNX.LIZIZ.LIZIZ(c1282920jNf);
                            c1282840jNX.LIZJ.LJ(c1282920jNf);
                        }
                    }
                    C1282480jMx.LIZ.LIZIZ(c1282930jNg.LIZIZ);
                }
            }
        });
    }
}
