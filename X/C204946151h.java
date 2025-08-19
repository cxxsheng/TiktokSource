package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogALog;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogSDKApiManager;
import com.bytedance.ug.sdk.luckydog.api.model.AppExtraConfig;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.151h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C204946151h {
    public static boolean LIZ;
    public static volatile boolean LIZIZ;
    public static boolean LIZJ;
    public static volatile boolean LIZLLL;
    public static boolean LJ;
    public static volatile boolean LJFF;
    public static boolean LJI;
    public static volatile boolean LJII;
    public static boolean LJIIIIZZ;
    public static volatile boolean LJIIIZ;
    public static List<String> LJIIJ;
    public static volatile boolean LJIIJJI;
    public static boolean LJIIL;
    public static volatile boolean LJIILIIL;
    public static volatile boolean LJIILL;
    public static volatile long LJIIZILJ;
    public static volatile long LJIJ;
    public static final Map<String, C152A> LJIILJJIL = new ConcurrentHashMap();
    public static volatile String LJIILLIIL = "";

    public static boolean LIZ() {
        boolean zIsEnableActivityStageDelayInit;
        if (LJFF) {
            return LJ;
        }
        LJFF = true;
        AppExtraConfig appExtraConfig = LuckyDogApiConfigManager.INSTANCE.getAppExtraConfig();
        if (appExtraConfig != null) {
            zIsEnableActivityStageDelayInit = appExtraConfig.isEnableActivityStageDelayInit();
        } else {
            zIsEnableActivityStageDelayInit = false;
        }
        LJ = zIsEnableActivityStageDelayInit;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableActivityStageDelayInit: ");
        sb.append(LJ);
        LuckyDogALog.i("AppLaunchOptimizeManager", StringBuilderCache.release(sb));
        return LJ;
    }

    public static boolean LIZIZ() {
        boolean zIsEnableAutoStaticSettingsCacheSnapshot;
        if (LIZLLL) {
            return LIZJ;
        }
        LIZLLL = true;
        AppExtraConfig appExtraConfig = LuckyDogApiConfigManager.INSTANCE.getAppExtraConfig();
        if (appExtraConfig != null) {
            zIsEnableAutoStaticSettingsCacheSnapshot = appExtraConfig.isEnableAutoStaticSettingsCacheSnapshot();
        } else {
            zIsEnableAutoStaticSettingsCacheSnapshot = false;
        }
        LIZJ = zIsEnableAutoStaticSettingsCacheSnapshot;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableAutoStaticSettingsCacheSnapshot: ");
        sb.append(LIZJ);
        LuckyDogALog.i("AppLaunchOptimizeManager", StringBuilderCache.release(sb));
        return LIZJ;
    }

    public static boolean LIZJ() {
        boolean zIsEnableStaticSettingsCacheSnapshot;
        if (LIZIZ) {
            return LIZ;
        }
        LIZIZ = true;
        AppExtraConfig appExtraConfig = LuckyDogApiConfigManager.INSTANCE.getAppExtraConfig();
        if (appExtraConfig != null) {
            zIsEnableStaticSettingsCacheSnapshot = appExtraConfig.isEnableStaticSettingsCacheSnapshot();
        } else {
            zIsEnableStaticSettingsCacheSnapshot = false;
        }
        LIZ = zIsEnableStaticSettingsCacheSnapshot;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableStaticSettingsCacheSnapshot: ");
        sb.append(LIZ);
        LuckyDogALog.i("AppLaunchOptimizeManager", StringBuilderCache.release(sb));
        return LIZ;
    }

    public static void LIZLLL(String str) {
        C152A c152a;
        if (LuckyDogApiConfigManager.INSTANCE.isDebug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onStageEnd stageName: ");
            sb.append(str);
            LuckyDogALog.i("AppLaunchOptimizeManager", StringBuilderCache.release(sb));
        }
        LuckyDogSDKApiManager luckyDogSDKApiManager = LuckyDogSDKApiManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyDogSDKApiManager, "LuckyDogSDKApiManager.getInstance()");
        if (luckyDogSDKApiManager.LJIJJ) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LJIILJJIL;
        if (concurrentHashMap.containsKey(str) && (c152a = (C152A) concurrentHashMap.get(str)) != null) {
            c152a.LIZIZ = System.currentTimeMillis();
        }
    }

    public static void LJ(String str) {
        if (LuckyDogApiConfigManager.INSTANCE.isDebug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onStageStart stageName: ");
            sb.append(str);
            LuckyDogALog.i("AppLaunchOptimizeManager", StringBuilderCache.release(sb));
        }
        if (LJIJ == 0) {
            LJIJ = System.currentTimeMillis();
        }
        LuckyDogSDKApiManager luckyDogSDKApiManager = LuckyDogSDKApiManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyDogSDKApiManager, "LuckyDogSDKApiManager.getInstance()");
        if (luckyDogSDKApiManager.LJIJJ) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LJIILJJIL;
        if (concurrentHashMap.containsKey(str)) {
            return;
        }
        C152A c152a = new C152A();
        c152a.LIZ = System.currentTimeMillis();
        concurrentHashMap.put(str, c152a);
    }

    public static void LJFF(String str, boolean z) {
        LuckyDogALog.i("AppLaunchOptimizeManager", "key str: " + str + ", isSave: " + z);
        if (TextUtils.isEmpty(str)) {
            LuckyDogALog.i("AppLaunchOptimizeManager", "key str is null");
        }
        Integer numValueOf = null;
        try {
            List<String> list = (List) new Gson().fromJson(str, new TypeToken<List<? extends String>>() { // from class: X.01mH
            }.getType());
            if (list != null) {
                if (z) {
                    SharePrefHelper.getInstance().setPref("static_settings_cache_snapshot_keys", str);
                }
                StringBuilder sb = new StringBuilder("static settings cache snapshot keys size: ");
                List<String> list2 = LJIIJ;
                if (list2 != null) {
                    numValueOf = Integer.valueOf(list2.size());
                }
                sb.append(numValueOf);
                LuckyDogALog.i("AppLaunchOptimizeManager", sb.toString());
                LJIIJ = list;
                return;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.man.AppLaunchOptimizeManager", "updateStaticSettingSnapshotKeys", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogALog.LIZ("AppLaunchOptimizeManager", th.getMessage(), th);
        }
        LuckyDogALog.i("AppLaunchOptimizeManager", "parse static settings snapshot failed");
    }
}
