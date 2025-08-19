package X;

import android.hardware.SensorManager;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.ab.ABServiceManager;
import com.bytedance.ug.sdk.luckydog.api.callback.IShakeListener;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogShakeSensorConfig;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.api.ILuckyDogSettingsService;
import com.bytedance.ug.sdk.luckydog.base.manager.LuckyDogSDKConfigManager;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0g1H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1153720g1H {
    public SensorManager LIZ;
    public final Map<String, C1153960g1f> LIZIZ = new ConcurrentHashMap();

    public static C1153760g1L LIZIZ() {
        ILuckyDogCommonSettingsService iLuckyDogCommonSettingsService = (ILuckyDogCommonSettingsService) ABServiceManager.get(ILuckyDogSettingsService.class);
        if (iLuckyDogCommonSettingsService != null) {
            return (C1153760g1L) iLuckyDogCommonSettingsService.getSettingsByKey(ILuckyDogCommonSettingsService.Channel.STATIC, "data.common_info.shake_data", C1153760g1L.class);
        }
        return null;
    }

    public final synchronized void LIZJ(String str) {
        C1153960g1f c1153960g1f;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        LuckyDogSDKConfigManager luckyDogSDKConfigManager = C1146870fqE.LIZ;
        if (luckyDogSDKConfigManager.LIZJ != null) {
            LuckyDogLogger.i("LuckyDogShakeManager", "addShakeListener() 处理抖音，使用宿主注入的摇一摇监听能力, 移除");
            ILuckyDogShakeSensorConfig iLuckyDogShakeSensorConfig = luckyDogSDKConfigManager.LIZJ;
            if (iLuckyDogShakeSensorConfig != null) {
                iLuckyDogShakeSensorConfig.removeShakeListener(str);
            }
        }
        if (((ConcurrentHashMap) this.LIZIZ).containsKey(str) && (c1153960g1f = (C1153960g1f) ((ConcurrentHashMap) this.LIZIZ).get(str)) != null) {
            c1153960g1f.LIZJ();
            ((ConcurrentHashMap) this.LIZIZ).remove(str);
        }
    }

    public final synchronized boolean LIZ(String str, int i, IShakeListener iShakeListener) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addShakeListener() on call; businessName = ");
        sb.append(str);
        sb.append(", type = ");
        sb.append(i);
        LuckyDogLogger.i("LuckyDogShakeManager", StringBuilderCache.release(sb));
        boolean zAddShakeListener = false;
        if (iShakeListener != null && !TextUtils.isEmpty(str)) {
            C1153760g1L c1153760g1LLIZIZ = LIZIZ();
            if (c1153760g1LLIZIZ != null && c1153760g1LLIZIZ.LJ() != 0) {
                LuckyDogSDKConfigManager luckyDogSDKConfigManager = C1146870fqE.LIZ;
                if (luckyDogSDKConfigManager.LIZJ != null) {
                    LuckyDogLogger.i("LuckyDogShakeManager", "addShakeListener() 处理抖音，使用宿主注入的摇一摇监听能力");
                    ILuckyDogShakeSensorConfig iLuckyDogShakeSensorConfig = luckyDogSDKConfigManager.LIZJ;
                    if (iLuckyDogShakeSensorConfig != null) {
                        zAddShakeListener = iLuckyDogShakeSensorConfig.addShakeListener(str, i, iShakeListener);
                    }
                    return zAddShakeListener;
                }
                if (((ConcurrentHashMap) this.LIZIZ).containsKey(str)) {
                    LuckyDogLogger.i("LuckyDogShakeManager", "addShakeListener() 已经包含这个businessId，先进行移除");
                    LIZJ(str);
                }
                C1153960g1f c1153960g1fLIZ = C1153900g1Z.LIZ(str, i, iShakeListener);
                if (this.LIZ == null) {
                    this.LIZ = (SensorManager) LuckyDogApiConfigManager.INSTANCE.getApplication().getSystemService("sensor");
                }
                boolean zLIZIZ = c1153960g1fLIZ.LIZIZ(this.LIZ);
                if (zLIZIZ) {
                    ((ConcurrentHashMap) this.LIZIZ).put(str, c1153960g1fLIZ);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("addShakeListener() return  isSuccess = ");
                sb2.append(zLIZIZ);
                LuckyDogLogger.i("LuckyDogShakeManager", StringBuilderCache.release(sb2));
                return zLIZIZ;
            }
            LuckyDogLogger.i("LuckyDogShakeManager", "addShakeListener() 摇一摇总开关没开 ,return false;");
            return false;
        }
        LuckyDogLogger.i("LuckyDogShakeManager", "addShakeListener() listener is null or businessName is null,return false;");
        return false;
    }
}
