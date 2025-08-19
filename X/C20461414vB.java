package X;

import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.notice.api.utils.NoticeLogger$ListLogger;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14vB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20461414vB {
    public static String LIZ;
    public static final Gson LIZIZ = new Gson();
    public static final Type LIZJ = new TypeToken<Map<Integer, Long>>() { // from class: X.1000
    }.getType();
    public static Map<Integer, Long> LIZLLL;

    public static C20461514vC LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("robot_last_delete_timestamp");
        String str = LIZ;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUserId");
            str = null;
        }
        sb.append(str);
        return new C20461514vC(StringBuilderCache.release(sb));
    }

    public static void LIZIZ() {
        Map<Integer, Long> linkedHashMap;
        Object stringSet;
        C20461514vC c20461514vCLIZ = LIZ();
        Object obj = "";
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(C1740710vI2.LIZJ(), "aweme-app", 0);
        try {
            Class<?> cls = "".getClass();
            if (cls == String.class) {
                stringSet = sharedPreferences.getString(c20461514vCLIZ.LIZ, "");
            } else if (cls == Integer.class) {
                stringSet = Integer.valueOf(sharedPreferences.getInt(c20461514vCLIZ.LIZ, ((Integer) "").intValue()));
            } else if (cls == Float.class) {
                stringSet = Float.valueOf(sharedPreferences.getFloat(c20461514vCLIZ.LIZ, ((Float) "").floatValue()));
            } else if (cls == Long.class) {
                stringSet = Long.valueOf(sharedPreferences.getLong(c20461514vCLIZ.LIZ, ((Long) "").longValue()));
            } else if (cls == Boolean.class) {
                stringSet = Boolean.valueOf(sharedPreferences.getBoolean(c20461514vCLIZ.LIZ, ((Boolean) "").booleanValue()));
            } else if (Set.class.isAssignableFrom(cls)) {
                stringSet = sharedPreferences.getStringSet(c20461514vCLIZ.LIZ, (Set) "");
            } else {
                throw new AssertionError();
            }
            if (stringSet == null) {
                c20461514vCLIZ.LIZ("");
                stringSet = "";
            }
            if (stringSet.getClass() == "".getClass()) {
                obj = stringSet;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not.api.ut.sha21", "gca", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        String str = (String) obj;
        try {
            if (str.length() == 0) {
                linkedHashMap = new LinkedHashMap<>();
            } else {
                Object objFromJson = LIZIZ.fromJson(str, LIZJ);
                Intrinsics.checkNotNull(objFromJson);
                linkedHashMap = (Map) objFromJson;
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.not.api.ut.not28", "ind", "java/lang/Exception", ProfileManager.VERSION);
            linkedHashMap = new LinkedHashMap<>();
        }
        LIZLLL = linkedHashMap;
    }

    @JvmStatic
    public static final boolean LIZJ(int i, long j) {
        String str;
        if (LIZLLL == null || (str = LIZ) == null || !Intrinsics.areEqual(str, C1857550yKU.LIZIZ())) {
            LIZ = C1857550yKU.LIZIZ();
            LIZIZ();
        }
        Map<Integer, Long> map = LIZLLL;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCurrentNoticeMap");
            map = null;
        }
        Long l = map.get(Integer.valueOf(i));
        boolean z = false;
        if (l == null) {
            NoticeLogger$ListLogger.LJI(i, false);
            return false;
        }
        if (l.longValue() >= j) {
            z = true;
        }
        NoticeLogger$ListLogger.LJI(i, z);
        return z;
    }

    @JvmStatic
    public static final void LIZLLL(int i, long j) {
        String str;
        if (LIZLLL == null || (str = LIZ) == null || !Intrinsics.areEqual(str, C1857550yKU.LIZIZ())) {
            LIZ = C1857550yKU.LIZIZ();
            LIZIZ();
        }
        Map<Integer, Long> map = LIZLLL;
        Map<Integer, Long> map2 = null;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCurrentNoticeMap");
            map = null;
        }
        map.put(Integer.valueOf(i), Long.valueOf(j));
        C20461514vC c20461514vCLIZ = LIZ();
        Gson gson = LIZIZ;
        Map<Integer, Long> map3 = LIZLLL;
        if (map3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCurrentNoticeMap");
        } else {
            map2 = map3;
        }
        String json = GsonProtectorUtils.toJson(gson, map2, LIZJ);
        if (json != null) {
            c20461514vCLIZ.LIZ(json);
        }
    }
}
