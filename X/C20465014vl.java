package X;

import O.O;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.callback.ILuckyCleanCacheService;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.model.AppExtraConfig;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.14vl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20465014vl {
    public static final ArrayList<String> LIZ;
    public static final C20465014vl LIZIZ = new C20465014vl();

    static {
        ArrayList<String> arrayList = new ArrayList<>();
        LIZ = arrayList;
        arrayList.add("com.bytedance.ug.sdk.luckydog.window.keep.LuckyDialogCleanCacheImpl");
        arrayList.add("com.bytedance.ug.sdk.luckydog.window.keep.LuckyNotificationCleanCacheImpl");
        arrayList.add("com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.impl.LuckyPollingSettingsCleanCacheImpl");
        arrayList.add("com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.impl.LuckyDynamicSettingsCleanCacheImpl");
        arrayList.add("com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.impl.LuckyStaticSettingsCleanCacheImpl");
    }

    public static void LIZIZ(ArrayList arrayList) {
        Object objNewInstance;
        if (arrayList != null && arrayList.size() > 0) {
            LuckyDogLogger.i("LuckyCleanCacheManager", "cleanCache() models不为空，执行清除model操作");
            Iterator<String> it = LIZ.iterator();
            while (it.hasNext()) {
                try {
                    Constructor constructor = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(it.next()).getConstructor(new Class[0]);
                    Intrinsics.checkExpressionValueIsNotNull(constructor, "clz.getConstructor()");
                    objNewInstance = constructor.newInstance(new Object[0]);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.man.LuckyCleanCacheManager", "clearModels", "java/lang/Throwable", ProfileManager.VERSION);
                    LuckyDogLogger.e("LuckyCleanCacheManager", th.getMessage());
                }
                if (objNewInstance != null) {
                    ILuckyCleanCacheService iLuckyCleanCacheService = (ILuckyCleanCacheService) objNewInstance;
                    if (arrayList.contains(iLuckyCleanCacheService.modelName())) {
                        new StringBuilder();
                        LuckyDogLogger.i("LuckyCleanCacheManager", O.C("cleanCache() 找到service,执行清除 name = ", iLuckyCleanCacheService.modelName()));
                        iLuckyCleanCacheService.onClean();
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.ug.sdk.luckydog.api.callback.ILuckyCleanCacheService");
                }
            }
        }
    }

    public static void LIZLLL(ArrayList arrayList) {
        if (arrayList != null && arrayList.size() > 0) {
            LuckyDogLogger.i("LuckyCleanCacheManager", "cleanCache() 执行清除SP操作");
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                LuckyDogLogger.i("LuckyCleanCacheManager", O.C("cleanCache() spName = ", str));
                Context appContext = LuckyDogApiConfigManager.INSTANCE.getAppContext();
                if (appContext != null && !TextUtils.isEmpty(str)) {
                    try {
                        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(appContext, str, 0);
                        if (sharedPreferences != null && sharedPreferences.edit() != null) {
                            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                            editorEdit.clear();
                            editorEdit.apply();
                            new StringBuilder();
                            LuckyDogLogger.i("LuckyCleanCacheManager", O.C("cleanCache() 清除成功： spName = ", str));
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.man.LuckyCleanCacheManager", "clearSpName", "java/lang/Throwable", ProfileManager.VERSION);
                        LuckyDogLogger.i("LuckyCleanCacheManager", O.C("清除sp异常了：", th.getLocalizedMessage()));
                    }
                }
            }
        }
    }

    public final void LIZ(C151S c151s) {
        try {
            LuckyDogLogger.i("LuckyCleanCacheManager", "cleanCache() called;");
            Object objLJIIIZ = c151s.LJIIIZ("data.common_info.extra");
            if (objLJIIIZ != null) {
                AppExtraConfig appExtraConfig = LuckyDogApiConfigManager.INSTANCE.getAppExtraConfig();
                if (appExtraConfig != null && appExtraConfig.isEnableMemoryOptimize() && (objLJIIIZ instanceof JSONObject)) {
                    LuckyDogLogger.d("xilh", "cleanCache() isEnableMemoryOptimize = true");
                    LJ((JSONObject) objLJIIIZ);
                } else {
                    String string = objLJIIIZ.toString();
                    if (!TextUtils.isEmpty(string)) {
                        LJ(new JSONObject(string));
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.man.LuckyCleanCacheManager", "cleanCache", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e("LuckyCleanCacheManager", th.getLocalizedMessage());
        }
    }

    public final void LJ(JSONObject jSONObject) {
        C083Y c083y;
        String strOptString = jSONObject.optString("clear_cache", "");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cleanCache() clearCache = ");
        sb.append(strOptString);
        LuckyDogLogger.i("LuckyCleanCacheManager", StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(strOptString) && (c083y = (C083Y) GsonProtectorUtils.fromJson(new Gson(), strOptString, C083Y.class)) != null) {
            synchronized (this) {
                LuckyDogLogger.i("LuckyCleanCacheManager", "doCleanCache() called; ");
                String pref = SharePrefHelper.getInstance().getPref("key_clean_cache_version", "");
                String strLIZ = c083y.LIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("cleanCache(): curCleanId = ");
                sb2.append(pref);
                sb2.append(", clearId = ");
                sb2.append(strLIZ);
                LuckyDogLogger.i("LuckyCleanCacheManager", StringBuilderCache.release(sb2));
                if (!TextUtils.isEmpty(strLIZ) && !pref.equals(strLIZ)) {
                    LIZIZ(c083y.LIZIZ());
                    LIZLLL(c083y.LIZJ());
                    LIZJ(c083y.LIZLLL());
                    SharePrefHelper.getInstance().setPref("key_clean_cache_version", strLIZ);
                    return;
                }
                LuckyDogLogger.i("LuckyCleanCacheManager", "清除id校验不通过，return");
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0094 A[Catch: all -> 0x0117, TryCatch #0 {all -> 0x0117, blocks: (B:25:0x0089, B:26:0x0091, B:27:0x0094, B:28:0x0099, B:29:0x00a3, B:31:0x00ab, B:32:0x00bb, B:34:0x00c3, B:35:0x00d3, B:37:0x00db, B:38:0x00eb, B:40:0x00f3, B:41:0x0103, B:43:0x010b), top: B:49:0x0089, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(java.util.ArrayList r11) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20465014vl.LIZJ(java.util.ArrayList):void");
    }
}
