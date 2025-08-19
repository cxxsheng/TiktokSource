package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.ab.ABServiceManager;
import com.bytedance.ug.sdk.luckydog.api.ab.IABService;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.api.ILuckyDogSettingsService;
import com.bytedance.ug.sdk.luckydog.service.model.InjectDataRule;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0g6r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1157180g6r {
    public static final C1157190g6s LIZ() throws JSONException {
        IABService iABService = ABServiceManager.get(ILuckyDogSettingsService.class);
        if (iABService instanceof ILuckyDogSettingsService) {
            C1157190g6s c1157190g6s = (C1157190g6s) ((ILuckyDogCommonSettingsService) iABService).getSettingsByKey(ILuckyDogCommonSettingsService.Channel.STATIC, "data.common_info.fe_rules", C1157190g6s.class);
            if (c1157190g6s == null) {
                c1157190g6s = new C1157190g6s();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fusion settings replace mark: getFeRules ");
            sb.append(c1157190g6s);
            LuckyDogLogger.d("DogSettingsInjector", StringBuilderCache.release(sb));
            return c1157190g6s;
        }
        LuckyDogLogger.d("DogSettingsInjector", "fusion settings replace mark: getFeRules service is null");
        return new C1157190g6s();
    }

    public static final JSONObject LIZIZ(ILuckyDogCommonSettingsService.Channel channel, List<InjectDataRule> list) {
        Object settingsByKey;
        JSONObject jSONObject = new JSONObject();
        try {
            IABService iABService = ABServiceManager.get(ILuckyDogSettingsService.class);
            if (!(iABService instanceof ILuckyDogSettingsService)) {
                iABService = null;
            }
            ILuckyDogSettingsService iLuckyDogSettingsService = (ILuckyDogSettingsService) iABService;
            for (InjectDataRule injectDataRule : list) {
                if (iLuckyDogSettingsService == null) {
                    settingsByKey = null;
                } else {
                    try {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("data.");
                        sb.append(injectDataRule.getKey());
                        settingsByKey = iLuckyDogSettingsService.getSettingsByKey(channel, StringBuilderCache.release(sb));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.se.DogSettingsInjectorKt", "getInjectSettingsData", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                if (injectDataRule.isDecode() && (settingsByKey instanceof String)) {
                    try {
                        jSONObject.put(injectDataRule.getKey(), new JSONObject((String) settingsByKey));
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.ug.sd.luc.api.se.DogSettingsInjectorKt", "getInjectSettingsData", "java/lang/Exception", ProfileManager.VERSION);
                        jSONObject.put(injectDataRule.getKey(), settingsByKey);
                        LuckyDogLogger.e("DogSettingsInjector", e2.toString());
                    }
                } else if (settingsByKey != null) {
                    jSONObject.put(injectDataRule.getKey(), settingsByKey);
                } else {
                    jSONObject.put(injectDataRule.getKey(), "");
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getSettingsDataForInject, item key is  ");
                sb2.append(injectDataRule.getKey());
                sb2.append(", item value is ");
                sb2.append(settingsByKey);
                LuckyDogLogger.i("DogSettingsInjector", StringBuilderCache.release(sb2));
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("getItemRuleByPageUrl, itemRule is ");
            sb3.append(list);
            sb3.append(", value = ");
            sb3.append(jSONObject);
            LuckyDogLogger.i("DogSettingsInjector", StringBuilderCache.release(sb3));
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.se.DogSettingsInjectorKt", "getInjectSettingsData", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return jSONObject;
        }
    }
}
