package X;

import com.bytedance.apm6.hub.config.internal.ConfigManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.monitor.collector.PerfMonitorManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0jOg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1283550jOg implements InterfaceC1283200jO7 {
    public C1284430jQ6 LIZ;

    public C1283550jOg() {
        ConfigManager.getInstance().init();
        ConfigManager.getInstance().registerConfigListener(new InterfaceC1267160iyF() { // from class: X.0jQ5
            @Override // X.InterfaceC1267160iyF
            public final void LIZ(JSONObject jSONObject) {
                boolean z;
                boolean z2;
                boolean z3;
                boolean z4;
                boolean z5;
                boolean z6;
                boolean z7;
                boolean z8;
                boolean z9;
                boolean z10;
                int i;
                C1283550jOg c1283550jOg = this.LIZ;
                c1283550jOg.getClass();
                if (jSONObject != null) {
                    try {
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("performance_modules").optJSONObject("smooth");
                        if (jSONObjectOptJSONObject != null) {
                            c1283550jOg.LIZ = new C1284430jQ6();
                            boolean z11 = false;
                            if (jSONObjectOptJSONObject.optInt("enable_stack_sampling", 0) == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                            c1283550jOg.LIZ.LIZ = z;
                            if (jSONObjectOptJSONObject.optInt("enable_trace", 0) == 1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            c1283550jOg.LIZ.LIZIZ = z2;
                            c1283550jOg.LIZ.LIZJ = jSONObjectOptJSONObject.optLong("atrace_tag", 0L);
                            if (jSONObjectOptJSONObject.optInt("block_dump_stack_enable", 1) == 1) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            c1283550jOg.LIZ.LIZLLL = z3;
                            if (jSONObjectOptJSONObject.optInt("enable_gfx_monitor", 0) == 1) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            c1283550jOg.LIZ.LJ = z4;
                            c1283550jOg.LIZ.LJFF = jSONObjectOptJSONObject.optInt("block_monitor_mode", 1001);
                            if (jSONObjectOptJSONObject.optInt("serious_block_enable_upload", 1) == 1) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            c1283550jOg.LIZ.LJI = z5;
                            c1283550jOg.LIZ.LJII = jSONObjectOptJSONObject.optLong("serious_block_threshold", 4000L);
                            if (jSONObjectOptJSONObject.optInt("slow_method_enable_upload", 0) == 1) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            c1283550jOg.LIZ.LJIIIIZZ = z6;
                            if (jSONObjectOptJSONObject.optInt("drop_enable_upload", 1) == 1) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            c1283550jOg.LIZ.LJIIIZ = z7;
                            if (jSONObjectOptJSONObject.optInt("enable_upload", 0) == 1) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            c1283550jOg.LIZ.LJIIJ = z8;
                            c1283550jOg.LIZ.LJIIJJI = jSONObjectOptJSONObject.optLong("block_threshold", 2500L);
                            c1283550jOg.LIZ.LJIIL = jSONObjectOptJSONObject.optLong("drop_threshold", 1000L);
                            if (jSONObjectOptJSONObject.optInt("block_enable_upload", 0) == 1) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            c1283550jOg.LIZ.LJIILIIL = z9;
                            c1283550jOg.LIZ.LJIILJJIL = jSONObjectOptJSONObject.optBoolean("drop_slow_method_switch", false);
                            if (jSONObjectOptJSONObject.optInt("enable_slow_method_ext", 0) == 1) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            c1283550jOg.LIZ.LJIILL = z10;
                            jSONObjectOptJSONObject.optJSONObject("scene_enable_upload");
                            c1283550jOg.LIZ.getClass();
                            C1283120jNz c1283120jNz = C1283130jO0.LIZ;
                            C1284430jQ6 c1284430jQ6 = c1283550jOg.LIZ;
                            c1283120jNz.getClass();
                            if (c1284430jQ6 != null) {
                                C1284460jQ9.LIZ().getClass();
                                PerfMonitorManager.getInstance().onReady();
                                C1284460jQ9 c1284460jQ9LIZ = C1284460jQ9.LIZ();
                                int i2 = c1284430jQ6.LJFF;
                                c1284460jQ9LIZ.getClass();
                                if (i2 != 11) {
                                    if (i2 != 101) {
                                        if (i2 != 1001) {
                                            i = 1;
                                        } else {
                                            i = 0;
                                        }
                                    } else {
                                        i = 3;
                                    }
                                } else {
                                    i = 2;
                                }
                                c1284460jQ9LIZ.LIZ = i;
                                PerfMonitorManager.getInstance().refreshMonitorConfig(c1284460jQ9LIZ.LIZ);
                                List<InterfaceC1284510jQE> list = C1284500jQD.LIZ;
                                synchronized (C1284500jQD.class) {
                                    Iterator it = ((ArrayList) C1284500jQD.LIZ).iterator();
                                    while (it.hasNext()) {
                                        InterfaceC1284510jQE interfaceC1284510jQE = (InterfaceC1284510jQE) it.next();
                                        if (interfaceC1284510jQE != null) {
                                            interfaceC1284510jQE.LIZ(c1284430jQ6);
                                        }
                                    }
                                }
                                if (c1284430jQ6.LJIIIIZZ && c1284430jQ6.LJIILJJIL) {
                                    z11 = true;
                                }
                                C1284540jQH.LIZ(c1284430jQ6.LJIIL, z11, c1284430jQ6.LJIILL);
                            }
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.apm6.per1.ba.BasePerfConfigParser", "pad", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
        });
    }
}
