package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.ab_launch_snapshot.core.ABLSController;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.01Uv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C385001Uv {
    public static final Map<String, Integer> LJ = new ConcurrentHashMap();
    public static final Map<String, Long> LJFF = new ConcurrentHashMap();
    public static final Map<String, Boolean> LJI = new ConcurrentHashMap();
    public static final Map<String, Double> LJII = new ConcurrentHashMap();
    public static final Map<String, Float> LJIIIIZZ = new ConcurrentHashMap();
    public static final Map<String, String> LJIIIZ = new ConcurrentHashMap();
    public static final Map<String, String[]> LJIIJ = new ConcurrentHashMap();
    public static final Map<String, Object> LJIIJJI = new ConcurrentHashMap();
    public final Keva LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public Gson LIZLLL;

    public static C385001Uv LJ(String str) {
        return new C385001Uv(str, false);
    }

    public C385001Uv(String str, boolean z) {
        this.LIZ = Keva.getRepo(str);
        this.LIZJ = str;
        this.LIZIZ = z;
    }

    public final float LIZIZ(String str, String str2) {
        if (!ABLSController.LIZ("default")) {
            return C02EL.LJFF().LJ(str, 0.0f, !this.LIZIZ);
        }
        if (this.LIZIZ) {
            return this.LIZ.getFloat(str2, 0.0f);
        }
        Map<String, Float> map = LJIIIIZZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZJ);
        sb.append(str2);
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) map;
        if (concurrentHashMap.get(StringBuilderCache.release(sb)) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LIZJ);
            sb2.append(str2);
            return ((Float) concurrentHashMap.get(StringBuilderCache.release(sb2))).floatValue();
        }
        float f = this.LIZ.getFloat(str2, 0.0f);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this.LIZJ);
        sb3.append(str2);
        concurrentHashMap.put(StringBuilderCache.release(sb3), Float.valueOf(f));
        return f;
    }

    public final Object LJI(Class cls, Object obj, String str) {
        try {
            String string = this.LIZ.getString(str, null);
            if (string == null) {
                return obj;
            }
            if (this.LIZLLL == null) {
                synchronized (this) {
                    if (this.LIZLLL == null) {
                        this.LIZLLL = new Gson();
                    }
                }
            }
            return this.LIZLLL.fromJson(string, cls);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ab_launch_snapshot.co.KevaABLSProxy", "getValueFromRepo", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "abls getValueFromRepo failed");
            return obj;
        }
    }

    public final void LJIIIIZZ(Object obj, String str, String str2) {
        String json;
        if (!C02EL.LJFF().LJIILL(str2)) {
            if (this.LIZ.contains(str2)) {
                this.LIZ.erase(str2);
                return;
            }
            return;
        }
        if (obj != null) {
            if (this.LIZLLL == null) {
                synchronized (this) {
                    if (this.LIZLLL == null) {
                        this.LIZLLL = new Gson();
                    }
                }
            }
            json = GsonProtectorUtils.toJson(this.LIZLLL, obj);
        } else {
            json = null;
        }
        this.LIZ.storeString(str, json);
    }

    public final boolean LIZ(String str, String str2, String str3, boolean z) {
        if (!ABLSController.LIZ(str3)) {
            return C02EL.LJFF().LIZIZ(str, z, !this.LIZIZ);
        }
        if (this.LIZIZ) {
            return this.LIZ.getBoolean(str2, z);
        }
        Map<String, Boolean> map = LJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZJ);
        sb.append(str2);
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) map;
        if (concurrentHashMap.get(StringBuilderCache.release(sb)) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LIZJ);
            sb2.append(str2);
            return ((Boolean) concurrentHashMap.get(StringBuilderCache.release(sb2))).booleanValue();
        }
        boolean z2 = this.LIZ.getBoolean(str2, z);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this.LIZJ);
        sb3.append(str2);
        concurrentHashMap.put(StringBuilderCache.release(sb3), Boolean.valueOf(z2));
        return z2;
    }

    public final int LIZJ(int i, String str, String str2, String str3) {
        if (!ABLSController.LIZ(str3)) {
            return C02EL.LJFF().LJI(str, i, !this.LIZIZ);
        }
        if (this.LIZIZ) {
            return this.LIZ.getInt(str2, i);
        }
        Map<String, Integer> map = LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZJ);
        sb.append(str2);
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) map;
        if (concurrentHashMap.get(StringBuilderCache.release(sb)) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LIZJ);
            sb2.append(str2);
            return ((Integer) concurrentHashMap.get(StringBuilderCache.release(sb2))).intValue();
        }
        int i2 = this.LIZ.getInt(str2, i);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this.LIZJ);
        sb3.append(str2);
        concurrentHashMap.put(StringBuilderCache.release(sb3), Integer.valueOf(i2));
        return i2;
    }

    public final long LIZLLL(long j, String str, String str2, String str3) {
        if (!ABLSController.LIZ(str3)) {
            return C02EL.LJFF().LJII(str, j, !this.LIZIZ);
        }
        if (this.LIZIZ) {
            return this.LIZ.getLong(str2, j);
        }
        Map<String, Long> map = LJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZJ);
        sb.append(str2);
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) map;
        if (concurrentHashMap.get(StringBuilderCache.release(sb)) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LIZJ);
            sb2.append(str2);
            return ((Long) concurrentHashMap.get(StringBuilderCache.release(sb2))).longValue();
        }
        long j2 = this.LIZ.getLong(str2, j);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this.LIZJ);
        sb3.append(str2);
        concurrentHashMap.put(StringBuilderCache.release(sb3), Long.valueOf(j2));
        return j2;
    }

    public final String LJFF(String str, String str2, String str3, String str4) {
        if (!ABLSController.LIZ(str4)) {
            return C02EL.LJFF().LJIIL(str, str3, !this.LIZIZ);
        }
        if (this.LIZIZ) {
            return this.LIZ.getString(str2, str3);
        }
        Map<String, String> map = LJIIIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZJ);
        sb.append(str2);
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) map;
        if (concurrentHashMap.get(StringBuilderCache.release(sb)) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LIZJ);
            sb2.append(str2);
            return (String) concurrentHashMap.get(StringBuilderCache.release(sb2));
        }
        String string = this.LIZ.getString(str2, str3);
        if (string != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(this.LIZJ);
            sb3.append(str2);
            concurrentHashMap.put(StringBuilderCache.release(sb3), string);
        }
        return string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> T LJII(String str, String str2, Class cls, Object obj, String str3) {
        if (!ABLSController.LIZ(str3)) {
            T t2 = (T) C02EL.LJFF().LJIILIIL(str, !this.LIZIZ, false, cls);
            if (t2 == null && !C02EL.LJFF().LJIILL(str)) {
                return obj;
            }
            return t2;
        }
        try {
            if (this.LIZIZ) {
                return (T) LJI(cls, obj, str2);
            }
            Map<String, Object> map = LJIIJJI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZJ);
            sb.append(str2);
            if (((ConcurrentHashMap) map).get(StringBuilderCache.release(sb)) != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.LIZJ);
                sb2.append(str2);
                return (T) ((ConcurrentHashMap) map).get(StringBuilderCache.release(sb2));
            }
            T t3 = (T) LJI(cls, obj, str2);
            if (t3 != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(this.LIZJ);
                sb3.append(str2);
                ((ConcurrentHashMap) map).put(StringBuilderCache.release(sb3), t3);
            }
            return t3;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ab_launch_snapshot.co.KevaABLSProxy", "gvasaf1", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th, "abls getValueSafely failed");
            return obj;
        }
    }
}
