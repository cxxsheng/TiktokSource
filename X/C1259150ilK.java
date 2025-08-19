package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0ilK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1259150ilK {
    public static volatile int LIZ;
    public static boolean LIZIZ;
    public static volatile boolean LIZJ;
    public static Keva LIZLLL;
    public static boolean LJ;
    public static volatile Gson LJFF;
    public static final ConcurrentHashMap<String, Class> LJI = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Boolean> LJII = new ConcurrentHashMap<>();
    public static final String LJIIIIZZ;
    public static volatile int LJIIIZ;
    public static Long LJIIJ;
    public static boolean LJIIJJI;

    public static Keva LIZLLL() {
        Keva keva = LIZLLL;
        if (keva == null) {
            Keva repo = Keva.getRepo("ab_repo_cold_boot");
            LIZLLL = repo;
            return repo;
        }
        return keva;
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bson_pre_");
        sb.append(LIZJ());
        sb.append("_");
        LJIIIIZZ = StringBuilderCache.release(sb);
        LJIIIZ = 0;
        LJIIJ = null;
        LJIIJJI = false;
    }

    public static long LIZJ() {
        long j;
        Long l = LJIIJ;
        if (l != null) {
            return l.longValue();
        }
        synchronized (C1259150ilK.class) {
            try {
                j = Long.parseLong(C467990IGs.LIZJ(ApplicationHolder.getApplication()).LIZ("build_timestamp", "0"));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ab.abo3", "getBuildTime", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "AbObject.parseLong", null);
                j = 0;
            }
            Long lValueOf = Long.valueOf(j);
            LJIIJ = lValueOf;
            if (lValueOf.longValue() == 0) {
                LJIIIZ = -1;
            }
        }
        return LJIIJ.longValue();
    }

    public static String LJFF(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJIIIIZZ);
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static void LJI(Class cls, String str) {
        if (LIZ != 1 || str == null || cls == null || JsonElement.class.isAssignableFrom(cls)) {
            return;
        }
        LJI.put(str, cls);
    }

    public static void LIZ(String str, boolean z) {
        if (LIZIZ && str != null) {
            LJII.put(str, Boolean.valueOf(z));
            Keva kevaLIZLLL = LIZLLL();
            String strLJFF = LJFF(str);
            if (kevaLIZLLL.contains(strLJFF)) {
                kevaLIZLLL.erase(strLJFF);
            }
        }
    }

    public static Object LJ(String str, Class cls) {
        byte[] bytes;
        if (!LIZJ && cls != JsonElement.class && LIZIZ) {
            int i = LJIIIZ;
            if (i == 0) {
                if (AppContextManager.INSTANCE.getUpdateVersionCode() == LIZLLL().getLong("bson_app_version", -1L)) {
                    i = 1;
                } else {
                    i = -1;
                }
                LJIIIZ = i;
            }
            if (i != 1 || (bytes = LIZLLL().getBytes(LJFF(str), null)) == null) {
                return null;
            }
            if (LJFF == null) {
                synchronized (C1259150ilK.class) {
                    if (LJFF == null) {
                        LJFF = new Gson();
                    }
                }
            }
            Object objLIZJ = C1290860jaT.LIZJ(LJFF, bytes);
            if (cls != null && objLIZJ != null && !cls.isAssignableFrom(objLIZJ.getClass())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getValue obj.getClass() = ");
                sb.append(objLIZJ.getClass());
                sb.append(", classOfT = ");
                sb.append(cls);
                sb.append(", key = ");
                sb.append(LJFF(str));
                sb.append(", value = ");
                sb.append(bytes);
                EnsureManager.ensureNotReachHere(new RuntimeException(StringBuilderCache.release(sb)), "AbObject.getValue", null);
                return null;
            }
            return objLIZJ;
        }
        return null;
    }

    public static void LIZIZ(String str, Object obj, Gson gson, byte[] bArr, Class cls) {
        if (!LJ) {
            return;
        }
        Object objLIZJ = C1290860jaT.LIZJ(gson, bArr);
        JsonParser jsonParser = C710102jA.LIZ;
        String json = GsonProtectorUtils.toJson(gson, obj);
        String json2 = GsonProtectorUtils.toJson(gson, objLIZJ);
        if (!C709902j8.LIZ(json, json2)) {
            JsonParser jsonParser2 = C710102jA.LIZ;
            if (!C710102jA.LIZ(GsonProtectorUtils.parse(jsonParser2, str), GsonProtectorUtils.parse(jsonParser2, json), GsonProtectorUtils.parse(jsonParser2, json2))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("");
                sb.append(cls.getName());
                sb.append(" isNull:");
                sb.append(false);
                sb.append(" ");
                sb.append(str);
                EnsureManager.ensureNotReachHere(new RuntimeException(StringBuilderCache.release(sb)), "AbObjectManager", null);
            }
        }
    }
}
