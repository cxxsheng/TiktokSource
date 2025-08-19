package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogEventConfig;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogSDKApiManager;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0gCx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1160960gCx {
    public static volatile boolean LIZIZ;
    public static boolean LIZJ;
    public static final C1160960gCx LJ = new C1160960gCx();
    public static int LIZ = -1;
    public static final CopyOnWriteArrayList<C779500UbB> LIZLLL = new CopyOnWriteArrayList<>();

    public static boolean LIZJ() {
        LuckyDogSDKApiManager luckyDogSDKApiManager = LuckyDogSDKApiManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyDogSDKApiManager, "LuckyDogSDKApiManager.getInstance()");
        luckyDogSDKApiManager.getClass();
        if (!LuckyDogSDKApiManager.LJJIIJZLJL.get()) {
            ALog.e("AppLogCacheManager", "isEnable() 还没注册，理论上不存在，默认返回false");
            return false;
        }
        if (LIZ == -1) {
            if (SharePrefHelper.getInstance().getPref("enable_event_init_cache", Boolean.TRUE)) {
                LIZ = 1;
            } else {
                LIZ = 0;
            }
        }
        if (LIZ != 1) {
            return false;
        }
        return true;
    }

    public static void LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleCacheEvent() called; cacheMap.size =  ");
        CopyOnWriteArrayList<C779500UbB> copyOnWriteArrayList = LIZLLL;
        sb.append(copyOnWriteArrayList.size());
        ALog.i("AppLogCacheManager", StringBuilderCache.release(sb));
        Iterator<C779500UbB> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            C779500UbB next = it.next();
            LuckyDogApiConfigManager.INSTANCE.getClass();
            ILuckyDogEventConfig iLuckyDogEventConfig = LuckyDogApiConfigManager.LJIIIIZZ;
            if (iLuckyDogEventConfig != null) {
                iLuckyDogEventConfig.onAppLogEvent(next.LIZ, next.LIZIZ);
            } else {
                ALog.e("AppLogCacheManager", "onAppLogReady() getEventConfig is null;");
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("handleCacheEvent() event = ");
            sb2.append(next.LIZ);
            ALog.i("AppLogCacheManager", StringBuilderCache.release(sb2));
        }
        LIZLLL.clear();
    }

    public static void LIZIZ() {
        LuckyDogSDKApiManager luckyDogSDKApiManager = LuckyDogSDKApiManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyDogSDKApiManager, "LuckyDogSDKApiManager.getInstance()");
        if (luckyDogSDKApiManager.LJIILJJIL.get() && LuckyDogApiConfigManager.INSTANCE.isDebug()) {
            ALog.i("AppLogCacheManager", "handleDebugPendingInitAppLog() 为debug模式");
            if (SharePrefHelper.getInstance().getPref("debug_pending_init_applog", Boolean.FALSE)) {
                ALog.i("AppLogCacheManager", "handleDebugPendingInitAppLog() 为debug模式，需要pending初始化，且没有手动调用初始化");
                LIZIZ = false;
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleDebugPendingInitAppLog() 为debug模式，且开启debug工具; isSDKApiInited = ");
        LuckyDogSDKApiManager luckyDogSDKApiManager2 = LuckyDogSDKApiManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyDogSDKApiManager2, "LuckyDogSDKApiManager.getInstance()");
        sb.append(luckyDogSDKApiManager2.LJIILJJIL.get());
        sb.append(", isDebug() = ");
        sb.append(LuckyDogApiConfigManager.INSTANCE.isDebug());
        ALog.i("AppLogCacheManager", StringBuilderCache.release(sb));
    }

    public final synchronized void LJ() {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryHandleCacheEvent() called; isAppLogInit = ");
        sb.append(LIZIZ);
        sb.append(", getEventConfig() is null? ");
        LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
        luckyDogApiConfigManager.getClass();
        if (LuckyDogApiConfigManager.LJIIIIZZ == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ALog.i("AppLogCacheManager", StringBuilderCache.release(sb));
        if (!LIZJ()) {
            ALog.i("AppLogCacheManager", "tryHandleCacheEvent() 未启用缓存，return");
            return;
        }
        if (LIZJ) {
            ALog.i("AppLogCacheManager", "tryHandleCacheEvent() 已经处理过，return");
            return;
        }
        LIZIZ();
        if (LIZIZ) {
            LuckyDogSDKApiManager luckyDogSDKApiManager = LuckyDogSDKApiManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(luckyDogSDKApiManager, "LuckyDogSDKApiManager.getInstance()");
            if (luckyDogSDKApiManager.LJIILJJIL.get()) {
                LIZJ = true;
                if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                    luckyDogApiConfigManager.execute(new Runnable() { // from class: X.0gCy
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i = C1160960gCx.LIZ;
                            C1160960gCx.LIZ();
                        }
                    });
                } else {
                    LIZ();
                }
            }
        }
    }

    public static void LJFF(JSONObject jSONObject) {
        ALog.i("AppLogCacheManager", "updateAppSettings() called;");
        if (jSONObject != null) {
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("sdk_key_LuckyDog");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("app_log_init_cache", true);
                ALog.i("AppLogCacheManager", "updateAppSettings() enableCache = " + zOptBoolean);
                SharePrefHelper.getInstance().setPref("enable_event_init_cache", zOptBoolean);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.man.AppLogCacheManager", "updateAppSettings", "java/lang/Throwable", ProfileManager.VERSION);
                ALog.e("AppLogCacheManager", th.getLocalizedMessage());
            }
        }
    }

    public static boolean LIZLLL(String str, JSONObject jSONObject) {
        if (!LIZJ()) {
            ALog.i("AppLogCacheManager", "onAppLogInitIntercept() 未启用缓存，return");
            return false;
        }
        LIZIZ();
        if (str == null || LIZIZ) {
            return false;
        }
        LIZLLL.add(new C779500UbB(str, jSONObject));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("interceptEvent() event = ");
        sb.append(str);
        ALog.i("AppLogCacheManager", StringBuilderCache.release(sb));
        return true;
    }
}
