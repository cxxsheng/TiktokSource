package X;

import Y.ACallableS406S0100000_19;
import android.os.SystemClock;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.ISharedPreferenceEditor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lancet.ColdBootLoggerLancet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0imc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1259950imc {
    public static boolean LJJIIZI;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public long LJIIL;
    public long LJIILIIL;
    public long LJIILJJIL;
    public long LJIILL;
    public long LJIILLIIL;
    public long LJIIZILJ;
    public long LJIJ;
    public boolean LJIJI;
    public boolean LJIJJ;
    public long LJJI;
    public long LJJIFFI;
    public InterfaceC1258290ijw LJJII;
    public String LJJIIJZLJL;
    public final Map<String, Long> LIZ = new ConcurrentHashMap();
    public final Map<String, Long> LIZIZ = new ConcurrentHashMap();
    public final Map<String, Object> LIZJ = new ConcurrentHashMap();
    public final Map<String, String> LIZLLL = new ConcurrentHashMap();
    public boolean LJ = true;
    public boolean LJFF = false;
    public volatile int LJI = -1;
    public boolean LJII = true;
    public final HashMap<String, Long> LJIJJLI = new HashMap<>();
    public final C1259970ime LJIL = new C1259970ime();
    public int LJJ = 5;
    public boolean LJJIII = true;
    public final AtomicBoolean LJJIIJ = new AtomicBoolean(false);
    public int LJJIIZ = 0;

    public static C1259950imc LJIIIIZZ() {
        return C997103oM.LIZ;
    }

    public static boolean LJIIJJI() {
        String string = ISharedPreferenceEditor.CC.get().getString(null);
        if (string != null && !string.isEmpty()) {
            return false;
        }
        return true;
    }

    public final boolean LJIILL() {
        String str;
        String releaseBuild = AppContextManager.INSTANCE.getReleaseBuild();
        synchronized (this) {
            if (this.LJJIIJZLJL == null) {
                this.LJJIIJZLJL = ISharedPreferenceEditor.CC.get().getString("");
            }
            str = this.LJJIIJZLJL;
        }
        if (releaseBuild.isEmpty()) {
            releaseBuild = "default_version";
        }
        if (!str.equals(releaseBuild)) {
            ISharedPreferenceEditor.CC.get().LIZ(releaseBuild);
            return true;
        }
        return false;
    }

    public final boolean LJIIL() {
        Long l = (Long) ((ConcurrentHashMap) this.LIZJ).get("cold_boot_application_to_main");
        if (l != null && l.longValue() > 1000) {
            return false;
        }
        Long l2 = (Long) ((ConcurrentHashMap) this.LIZJ).get("cold_boot_application_to_splash");
        if (l2 != null && l2.longValue() > 1000) {
            return false;
        }
        Long l3 = (Long) ((ConcurrentHashMap) this.LIZJ).get("cold_boot_splash_to_main");
        if (l3 != null && l3.longValue() > 1000) {
            return false;
        }
        Long l4 = (Long) ((ConcurrentHashMap) this.LIZJ).get("cold_boot_main_create_to_resume");
        if (l4 != null && l4.longValue() > 1000) {
            return false;
        }
        return true;
    }

    public final void LJIILIIL() throws Throwable {
        C1259970ime c1259970ime;
        InterfaceC1258290ijw interfaceC1258290ijw = this.LJJII;
        boolean zLJIIJJI = LJIIJJI();
        String str = "first_feed_show_time_v3_other";
        try {
            if (!zLJIIJJI) {
                if (!this.LJ) {
                    if (interfaceC1258290ijw != null) {
                        ((C1258070ija) interfaceC1258290ijw).LIZ("first_feed_show_time_v3_other", zLJIIJJI, this.LJFF);
                    }
                    this.LJJIIZ = 2;
                    return;
                }
                if (!((ConcurrentHashMap) this.LIZIZ).isEmpty() && !this.LJFF && ((c1259970ime = this.LJIL) == null || c1259970ime.LIZ())) {
                    for (Map.Entry entry : ((ConcurrentHashMap) this.LIZIZ).entrySet()) {
                    }
                } else if (LJIIL()) {
                    if (LJIILL()) {
                        if (interfaceC1258290ijw != null) {
                            ((C1258070ija) interfaceC1258290ijw).LIZ("first_feed_show_time_v3_other", zLJIIJJI, this.LJFF);
                        }
                        this.LJJIIZ = 2;
                        return;
                    } else if (this.LJFF) {
                        LJIILJJIL("first_feed_show_time_v3_cache");
                    } else {
                        LJIILJJIL("first_feed_show_time_v3");
                    }
                }
                if (interfaceC1258290ijw != null) {
                    ((C1258070ija) interfaceC1258290ijw).LIZ("first_feed_show_time_v3_other", zLJIIJJI, this.LJFF);
                }
                this.LJJIIZ = 2;
                return;
            }
            LJIILJJIL("first_feed_show_time_new_user");
            LJIILL();
        } catch (Throwable th) {
            th = th;
        }
        try {
            this.LJ = false;
            this.LJII = false;
            ((ConcurrentHashMap) this.LIZ).clear();
            ((ConcurrentHashMap) this.LIZIZ).clear();
            ((ConcurrentHashMap) this.LIZJ).clear();
            ((ConcurrentHashMap) this.LIZLLL).clear();
            this.LJIL.LIZ.clear();
            if (interfaceC1258290ijw != null) {
                ((C1258070ija) interfaceC1258290ijw).LIZ("first_feed_show_time_v3", zLJIIJJI, this.LJFF);
            }
            this.LJJIIZ = 2;
        } catch (Throwable th2) {
            th = th2;
            str = "first_feed_show_time_v3";
            if (interfaceC1258290ijw != null) {
                ((C1258070ija) interfaceC1258290ijw).LIZ(str, zLJIIJJI, this.LJFF);
            }
            this.LJJIIZ = 2;
            throw th;
        }
    }

    public final boolean LJIIIZ(String str) {
        if (((ConcurrentHashMap) this.LIZ).get(str) != null) {
            return true;
        }
        return false;
    }

    public final boolean LJIIJ(String str) {
        if (((ConcurrentHashMap) this.LIZJ).get(str) != null) {
            return true;
        }
        return false;
    }

    public final long LJII(String str) {
        Object obj = ((ConcurrentHashMap) this.LIZJ).get(str);
        if (obj instanceof Number) {
            return ((Number) obj).longValue();
        }
        return -1L;
    }

    public final void LJIILJJIL(final String str) throws JSONException {
        int i;
        String str2;
        int i2;
        int i3;
        final boolean zLJIIJJI = LJIIJJI();
        HashMap<String, Long> map = this.LJIJJLI;
        if (map != null && !map.isEmpty()) {
            Iterator<Map.Entry<String, Long>> it = map.entrySet().iterator();
            long jLongValue = 0;
            while (it.hasNext()) {
                jLongValue += it.next().getValue().longValue();
            }
            ((ConcurrentHashMap) this.LIZJ).put("load_sp_total", Long.valueOf(jLongValue));
        }
        JSONObject jSONObject = new JSONObject();
        final JSONObject jSONObject2 = new JSONObject();
        final JSONObject jSONObject3 = new JSONObject();
        final JSONObject jSONObject4 = new JSONObject();
        try {
            jSONObject.put("app2main5s", 1);
            if (str.equals("first_feed_show_time_new_user") && (!this.LJII || !LJIIL())) {
                jSONObject2.put("new_user_report_bad_case", 1);
            } else {
                for (Map.Entry entry : ((ConcurrentHashMap) this.LIZJ).entrySet()) {
                    jSONObject2.put((String) entry.getKey(), entry.getValue());
                }
            }
            int i4 = 2;
            if (this.LJFF) {
                i = 1;
            } else {
                i = 2;
            }
            jSONObject2.put("cold_boot_use_cache", i);
            synchronized (this) {
                if (this.LJJIIJZLJL == null) {
                    this.LJJIIJZLJL = ISharedPreferenceEditor.CC.get().getString("");
                }
                str2 = this.LJJIIJZLJL;
            }
            if (!TextUtils.equals(str2, AppContextManager.INSTANCE.getReleaseBuild())) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            jSONObject2.put("is_first_boot_updated", i2);
            jSONObject2.put("launch_network_status", this.LJJ);
            jSONObject2.put("has_splash_marketing", false);
            if (this.LJJIIJ.get()) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            jSONObject2.put("is_show_splash", i3);
            jSONObject2.put("splash_end_method", 0);
            if (str.equals("first_feed_show_time_new_user_v4")) {
                i4 = 3;
            } else if (zLJIIJJI) {
                i4 = 1;
            }
            jSONObject2.put("is_new_user", i4);
            jSONObject2.put("convert_type", this.LJI);
            jSONObject3.put("category", jSONObject);
            jSONObject3.put("metric", jSONObject2);
            jSONObject4.put("placeHolder", ProfileManager.VERSION);
            Map<String, String> map2 = this.LIZLLL;
            if (map2 != null && ((ConcurrentHashMap) map2).size() > 0) {
                C0ODK c0odk = new C0ODK();
                for (Map.Entry entry2 : ((ConcurrentHashMap) this.LIZLLL).entrySet()) {
                    ((HashMap) c0odk.LIZ).put(entry2.getKey(), entry2.getValue());
                }
                jSONObject2.put("virtual_property", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(c0odk.LIZ)));
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.log3.col37", "r", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (ABManager.getInstance().getBooleanValue(true, "is_async_report_coldlog_new", 31744, false)) {
            Task.callInBackground(new Callable() { // from class: X.0imd
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C1259950imc c1259950imc = this.a;
                    String str3 = str;
                    JSONObject jSONObject5 = jSONObject4;
                    JSONObject jSONObject6 = jSONObject3;
                    boolean z = zLJIIJJI;
                    JSONObject jSONObject7 = jSONObject2;
                    if (c1259950imc.LJJIII) {
                        MonitorUtils.monitorDuration(str3, jSONObject5, jSONObject6);
                        if (!z) {
                            MonitorUtils.monitorDuration("first_feed_show_time_v3_all", jSONObject5, jSONObject6);
                        }
                    }
                    TrackerAttributionWrapper.appLogNewUtilsOnEventV3("first_feed_show_time_v3", jSONObject7, "com.ss.android.ugc.aweme.logger.ColdBootLogger", "com.ss.android.ugc.aweme.logger.ColdBootLogger", "lambda$report$0", "(Ljava/lang/String;Lorg/json/JSONObject;Lorg/json/JSONObject;ZLorg/json/JSONObject;)Ljava/lang/Object;", "0");
                    return null;
                }
            });
            return;
        }
        if (this.LJJIII) {
            MonitorUtils.monitorDuration(str, jSONObject4, jSONObject3);
            if (!zLJIIJJI) {
                MonitorUtils.monitorDuration("first_feed_show_time_v3_all", jSONObject4, jSONObject3);
            }
        }
        if (ABManager.getInstance().getBooleanValue(true, "is_async_report_coldlog", 31744, true)) {
            Task.callInBackground(new ACallableS406S0100000_19(jSONObject2, 0));
        } else {
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("first_feed_show_time_v3", jSONObject2, "com.ss.android.ugc.aweme.logger.ColdBootLogger", "com.ss.android.ugc.aweme.logger.ColdBootLogger", "report", "(Ljava/lang/String;)V", "0");
        }
    }

    public final void LIZLLL(String str, boolean z) {
        LIZJ(str, SystemClock.uptimeMillis(), z);
    }

    public final void LJI(String str, boolean z) {
        LJFF(str, SystemClock.uptimeMillis(), z);
    }

    public final void LIZIZ(String str, Object obj) {
        if (str != null && obj != null) {
            ((ConcurrentHashMap) this.LIZJ).put(str, obj);
        }
    }

    public final void LIZ(long j, String str) {
        Long l = (Long) ((ConcurrentHashMap) this.LIZJ).get(str);
        if (l != null) {
            j += l.longValue();
        }
        ((ConcurrentHashMap) this.LIZJ).put(str, Long.valueOf(j));
    }

    public final void LJ(long j, String str) {
        if (((ConcurrentHashMap) this.LIZJ).get(str) != null) {
            return;
        }
        ((ConcurrentHashMap) this.LIZJ).put(str, Long.valueOf(j));
    }

    public final void LIZJ(String str, long j, boolean z) {
        ColdBootLoggerLancet.INSTANCE.begin(str, j, z);
        if (((ConcurrentHashMap) this.LIZ).get(str) != null) {
            if (z) {
                C1259970ime c1259970ime = this.LJIL;
                if (c1259970ime == null || c1259970ime.LIZ()) {
                    this.LJ = false;
                    return;
                }
                return;
            }
            return;
        }
        ((ConcurrentHashMap) this.LIZ).put(str, Long.valueOf(j));
        if (z) {
            ((ConcurrentHashMap) this.LIZIZ).put(str, Long.valueOf(j));
        }
    }

    public final void LJFF(String str, long j, boolean z) {
        C1259970ime c1259970ime;
        ColdBootLoggerLancet.INSTANCE.end(str, j, z);
        Long l = (Long) ((ConcurrentHashMap) this.LIZ).get(str);
        if (l == null) {
            if (z && ((c1259970ime = this.LJIL) == null || c1259970ime.LIZ())) {
                this.LJ = false;
                return;
            } else {
                ((ConcurrentHashMap) this.LIZJ).put(str, 0L);
                return;
            }
        }
        if (((ConcurrentHashMap) this.LIZJ).get(str) == null) {
            ((ConcurrentHashMap) this.LIZJ).put(str, Long.valueOf(j - l.longValue()));
        }
        if (z) {
            ((ConcurrentHashMap) this.LIZIZ).remove(str);
        }
    }
}
