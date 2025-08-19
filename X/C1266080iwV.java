package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.jni.NativeBridge;
import com.bytedance.crash.util.FileUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0iwV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1266080iwV {
    public static void LIZ() {
        try {
            C1265900iwD c1265900iwD = C1265900iwD.LJII;
            FileUtils.deleteFile(c1265900iwD.LIZJ);
            FileUtils.deleteFile(c1265900iwD.LIZ);
            FileUtils.deleteFile(c1265900iwD.LIZLLL);
            FileUtils.deleteFile(c1265900iwD.LIZIZ);
            FileUtils.deleteFile(c1265900iwD.LJ);
            FileUtils.deleteFile(c1265900iwD.LJFF);
            FileUtils.deleteFile(c1265900iwD.LJI);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.res2.ResourceMonitor", "deleteCrashLog", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void LIZJ(JSONObject jSONObject) {
        C1266120iwZ c1266120iwZ = new C1266120iwZ(jSONObject.optJSONArray("native_heap_params"));
        if (C1266170iwe.LJIIL == null) {
            synchronized (C1266170iwe.class) {
                if (C1266170iwe.LJIIL == null) {
                    C1266170iwe.LJIIL = new C1266170iwe();
                }
            }
        }
        C1266170iwe c1266170iwe = C1266170iwe.LJIIL;
        c1266170iwe.LJIIJJI = c1266120iwZ;
        c1266170iwe.LIZJ(c1266120iwZ);
    }

    public final void LIZIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        boolean z = true;
        if (jSONObject.optInt("allow_loop_monitor") != 1) {
            z = false;
        }
        C1266100iwX c1266100iwX = new C1266100iwX(jSONObject.optInt("track_water_line"), jSONObject.optInt("track_dump_line"), z, jSONObject.optInt("backtrace_limit"), jSONObject.optInt("track_sleep_time"));
        if (C1266180iwf.LJIIJ == null) {
            synchronized (C1266180iwf.class) {
                if (C1266180iwf.LJIIJ == null) {
                    C1266180iwf.LJIIJ = new C1266180iwf();
                }
            }
        }
        C1266180iwf c1266180iwf = C1266180iwf.LJIIJ;
        c1266180iwf.LJIIIZ = c1266100iwX;
        c1266180iwf.LIZJ(c1266100iwX);
    }

    public final void LIZLLL(JSONObject jSONObject) {
        final int iOptInt = jSONObject.optInt("ref_monitor_type");
        final int iOptInt2 = jSONObject.optInt("ref_monitor_bt_flag");
        final JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ref_monitor_limits");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() < 3) {
            jSONArrayOptJSONArray = new JSONArray();
            jSONArrayOptJSONArray.put(20000);
            jSONArrayOptJSONArray.put(20000);
            jSONArrayOptJSONArray.put(LivePhotoEditExperiments.DEFAULT);
        }
        C1266070iwU c1266070iwU = new C1266070iwU(iOptInt, iOptInt2, jSONArrayOptJSONArray) { // from class: X.0iwW
            public final int LJII;
            public final int LJIIIIZZ;
            public final int LJIIIZ;
            public final int LJIIJ;
            public final int LJIIJJI;
            public final int LJIIL;

            @Override // X.C1266070iwU
            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("monitorType=");
                sb.append(this.LJII);
                sb.append("\nlimitGlobal=");
                sb.append(this.LJIIJ);
                sb.append("\nlimitWeak=");
                sb.append(this.LJIIJJI);
                sb.append("\nlimitLocal=");
                sb.append(this.LJIIL);
                sb.append("\nbtFlag=");
                sb.append(this.LJIIIIZZ);
                sb.append("\ndebugType=");
                sb.append(this.LJIIIZ);
                sb.append("\n");
                return StringBuilderCache.release(sb);
            }

            {
                super(23, 33, 5);
                this.LJIIJ = 50000;
                this.LJIIJJI = 50000;
                this.LJIIL = LivePhotoEditExperiments.DEFAULT;
                if (C1264610iu8.LIZIZ()) {
                    this.LJII = 7;
                    this.LJIIIIZZ = 3;
                    this.LJIIJ = 1000;
                    this.LJIIJJI = 1000;
                    this.LJIIL = 350;
                    this.LJIIIZ = 4;
                    return;
                }
                this.LJII = iOptInt;
                this.LJIIIIZZ = iOptInt2;
                int length = jSONArrayOptJSONArray.length();
                if (length >= 2) {
                    this.LJIIJ = jSONArrayOptJSONArray.optInt(0);
                    this.LJIIJJI = jSONArrayOptJSONArray.optInt(1);
                    if (length == 3) {
                        this.LJIIL = jSONArrayOptJSONArray.optInt(2);
                    }
                }
                this.LJIIJ = Math.max(1000, this.LJIIJ);
                this.LJIIJJI = Math.max(1000, this.LJIIJJI);
                this.LJIIL = Math.max(LivePhotoEditExperiments.DEFAULT, this.LJIIL);
            }
        };
        if (C1266340iwv.LJII == null) {
            synchronized (C1266340iwv.class) {
                if (C1266340iwv.LJII == null) {
                    C1266340iwv.LJII = new C1266340iwv();
                }
            }
        }
        C1266340iwv c1266340iwv = C1266340iwv.LJII;
        c1266340iwv.getClass();
        c1266340iwv.LIZJ(c1266070iwU);
    }

    public static void LJFF(JSONObject jSONObject, JSONObject jSONObject2) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        C1266080iwV c1266080iwV = C1266740ixZ.LIZ;
        boolean z9 = false;
        if (jSONObject.optInt("enable_native_heap_track") == 1) {
            z = true;
        } else {
            z = false;
        }
        if (jSONObject.optInt("app_32_or_64") == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (jSONObject.optInt("enable_gwp_asan") == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (jSONObject.optInt("enable_mmap_monitor") == 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (jSONObject.optInt("enable_mprotect_monitor") == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (jSONObject.optInt("enable_monitor_reference") == 1) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (jSONObject2.optInt("enable_fd_track") == 1) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (jSONObject.optInt("enable_pthread_key_monitor") == 1) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (z4 || z5) {
            z9 = true;
        }
        if (z8) {
            C1266070iwU c1266070iwU = new C1266070iwU() { // from class: X.0ixY
                @Override // X.C1266070iwU
                public final String toString() {
                    return "";
                }
            };
            if (C1266720ixX.LJII == null) {
                synchronized (C1266720ixX.class) {
                    if (C1266720ixX.LJII == null) {
                        C1266720ixX.LJII = new C1266720ixX();
                    }
                }
            }
            C1266720ixX c1266720ixX = C1266720ixX.LJII;
            c1266720ixX.getClass();
            c1266720ixX.LIZJ(c1266070iwU);
        }
        if (z && NativeBridge.LJJIJIIJI() == z2) {
            c1266080iwV.LIZJ(jSONObject);
        }
        if (z3 && !z) {
            if (!z9) {
                C1266190iwg c1266190iwg = new C1266190iwg(jSONObject.optJSONArray("gwp_asan_set_init_param"));
                C1266430ix4 c1266430ix4LJ = C1266430ix4.LJ();
                c1266430ix4LJ.getClass();
                c1266430ix4LJ.LIZJ(c1266190iwg);
            }
        } else if (z9 && !z && !z3) {
            c1266080iwV.LJ(jSONObject, z4, z5);
        }
        if (z7) {
            c1266080iwV.LIZIZ(jSONObject2);
        }
        if ((!z9 || z || z3) && z6) {
            c1266080iwV.LIZLLL(jSONObject);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJ(JSONObject jSONObject, boolean z, boolean z2) {
        boolean z3 = z;
        int i = z3;
        if (z2) {
            i = (z3 ? 1 : 0) | 2;
        }
        C1266130iwa c1266130iwa = new C1266130iwa(i, jSONObject.optJSONArray("mmap_water_config"), jSONObject.optJSONArray("mmap_monitor_params"), jSONObject.optJSONArray("mprotect_monitor_prots"), jSONObject.optJSONArray("mmap_phy_config"));
        if (C1266150iwc.LJIIL == null) {
            synchronized (C1266150iwc.class) {
                if (C1266150iwc.LJIIL == null) {
                    C1266150iwc.LJIIL = new C1266150iwc();
                }
            }
        }
        C1266150iwc c1266150iwc = C1266150iwc.LJIIL;
        c1266150iwc.LJII = c1266130iwa;
        c1266150iwc.LIZJ(c1266130iwa);
    }
}
