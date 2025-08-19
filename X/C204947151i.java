package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.151i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C204947151i {
    public static C152K LIZ;
    public static volatile boolean LIZIZ;
    public static final Map<String, SharedPreferences> LIZJ;
    public static final Map<String, Long> LIZLLL;

    public static void LIZLLL() {
        if (LIZIZ || LIZ != null) {
            return;
        }
        LIZIZ = true;
        String pref = SharePrefHelper.getInstance().getPref("luckydog_cache_clean", "");
        if (pref != null && !StringsKt__StringsKt.isBlank(pref)) {
            try {
                LIZ = (C152K) new Gson().fromJson(pref, C152K.class);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.man.LuckySPCleanManager", "tryInitConfig", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    static {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add("web_x_prefetch_config");
        linkedHashSet.add("luckycat_container_local_storage");
        linkedHashSet.add("luckydog_sdk_config.prefs");
        linkedHashSet.add("luckycat_product_configs.prefs");
        linkedHashSet.add("token_union_sdk_config.prefs");
        linkedHashSet.add("luckydog_cross_over_guide");
        linkedHashSet.add("luckydog_tab_prefs");
        linkedHashSet.add("luckydog_task_union.prefs");
        linkedHashSet.add("luckydog_debug_local_config");
        linkedHashSet.add("luckydog_task_full_path_config");
        linkedHashSet.add("action_task_prefs_config");
        LIZJ = new ConcurrentHashMap();
        LIZLLL = new ConcurrentHashMap();
    }

    public static SharedPreferences LIZ(String str) {
        boolean z;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZJ;
        if (concurrentHashMap.containsKey(str)) {
            return (SharedPreferences) concurrentHashMap.get(str);
        }
        Context appContext = LuckyDogApiConfigManager.INSTANCE.getAppContext();
        if (appContext == null) {
            return null;
        }
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(appContext, str, 0);
        if (sharedPreferences != null) {
            concurrentHashMap.put(str, sharedPreferences);
        }
        return sharedPreferences;
    }

    public static void LIZIZ(C958910ax4 c958910ax4) {
        SharedPreferences sharedPreferencesLIZ;
        Map<String, ?> all;
        Set<String> setKeySet;
        SharedPreferences sharedPreferencesLIZ2;
        if (c958910ax4 == null || c958910ax4.LIZLLL != null) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        List<String> listLIZIZ = c958910ax4.LIZIZ();
        if (listLIZIZ != null) {
            Iterator<T> it = listLIZIZ.iterator();
            while (it.hasNext()) {
                C633950On0 c633950On0 = new C633950On0((String) it.next());
                if (c633950On0.LIZ() && (sharedPreferencesLIZ2 = LIZ(c633950On0.LIZ)) != null && sharedPreferencesLIZ2.contains(c633950On0.LIZIZ)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(c633950On0.LIZ);
                    sb.append('.');
                    sb.append(c633950On0.LIZIZ);
                    concurrentHashMap.put(StringBuilderCache.release(sb), c633950On0);
                }
            }
        }
        List<String> listLIZ = c958910ax4.LIZ();
        if (listLIZ != null) {
            Iterator<T> it2 = listLIZ.iterator();
            while (it2.hasNext()) {
                C633950On0 c633950On02 = new C633950On0((String) it2.next());
                if (c633950On02.LIZ() && (sharedPreferencesLIZ = LIZ(c633950On02.LIZ)) != null && (all = sharedPreferencesLIZ.getAll()) != null && (setKeySet = all.keySet()) != null) {
                    for (String it3 : setKeySet) {
                        String str = c633950On02.LIZIZ;
                        if (str != null) {
                            Intrinsics.checkExpressionValueIsNotNull(it3, "it");
                            if (StringsKt__StringsKt.contains$default((CharSequence) it3, (CharSequence) str, false, 2, (Object) null)) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(c633950On02.LIZ);
                                sb2.append('.');
                                sb2.append(it3);
                                String strRelease = StringBuilderCache.release(sb2);
                                if (!concurrentHashMap.containsKey(strRelease)) {
                                    concurrentHashMap.put(strRelease, new C633950On0(strRelease));
                                }
                            }
                        }
                    }
                }
            }
        }
        c958910ax4.LIZLLL = concurrentHashMap;
    }

    public static boolean LIZJ(String str, String str2) {
        C152K c152k;
        C152L c152lLIZIZ;
        C958910ax4 c958910ax4LIZ;
        C152L c152lLIZIZ2;
        C958910ax4 c958910ax4LIZIZ;
        C152L c152lLIZIZ3;
        C958910ax4 c958910ax4LIZJ;
        if (str == null || StringsKt__StringsKt.isBlank(str) || str2 == null || StringsKt__StringsKt.isBlank(str2) || (c152k = LIZ) == null || Intrinsics.areEqual(c152k.LIZ(), Boolean.FALSE)) {
            return false;
        }
        C152K c152k2 = LIZ;
        if (c152k2 != null && (c152lLIZIZ3 = c152k2.LIZIZ()) != null && (c958910ax4LIZJ = c152lLIZIZ3.LIZJ()) != null) {
            LIZIZ(c958910ax4LIZJ);
            Map<String, C633950On0> map = c958910ax4LIZJ.LIZLLL;
            if (map != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append('.');
                sb.append(str2);
                if (map.containsKey(StringBuilderCache.release(sb))) {
                    return true;
                }
            }
        }
        C152K c152k3 = LIZ;
        if (c152k3 != null && (c152lLIZIZ2 = c152k3.LIZIZ()) != null && (c958910ax4LIZIZ = c152lLIZIZ2.LIZIZ()) != null) {
            LIZIZ(c958910ax4LIZIZ);
            Map<String, C633950On0> map2 = c958910ax4LIZIZ.LIZLLL;
            if (map2 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append('.');
                sb2.append(str2);
                if (map2.containsKey(StringBuilderCache.release(sb2))) {
                    return true;
                }
            }
        }
        C152K c152k4 = LIZ;
        if (c152k4 != null && (c152lLIZIZ = c152k4.LIZIZ()) != null && (c958910ax4LIZ = c152lLIZIZ.LIZ()) != null) {
            LIZIZ(c958910ax4LIZ);
            Map<String, C633950On0> map3 = c958910ax4LIZ.LIZLLL;
            if (map3 != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(str);
                sb3.append('.');
                sb3.append(str2);
                if (map3.containsKey(StringBuilderCache.release(sb3))) {
                    return true;
                }
            }
        }
        return false;
    }
}
