package X;

import com.bytedance.android.ec.host.api.core.api.IECImageXService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.imagepipeline.common.Priority;
import com.ss.android.ugc.aweme.commerce.sdk.setting.prefetch.ECPrefetchSetting;
import com.ss.android.ugc.aweme.commerce.service.models.MallTabIconConfig;
import com.ss.android.ugc.aweme.commerce.service.models.PreloadBGImageConfig;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0NGl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C595320NGl {
    public static HashMap LIZ() {
        String str;
        String str2;
        HashMap map = new HashMap();
        ECPrefetchSetting.LIZ.getClass();
        C0NFN c0nfnLIZ = ECPrefetchSetting.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        boolean zLIZLLL = c0nfnLIZ.LIZLLL();
        String str3 = ProfileManager.VERSION;
        if (!zLIZLLL) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        if (!c0nfnLIZ.LJ()) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        sb2.append(str2);
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease2);
        sb3.append(c0nfnLIZ.LJII());
        String strRelease3 = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strRelease3);
        if (!c0nfnLIZ.LIZIZ()) {
            str3 = "0";
        }
        sb4.append(str3);
        map.put("ec_na_mall_preload_image_opt", StringBuilderCache.release(sb4));
        return map;
    }

    public static void LIZIZ() {
        List<PreloadBGImageConfig> preloadBGImage;
        ECPrefetchSetting.LIZ.getClass();
        if (!ECPrefetchSetting.LIZ().LIZIZ()) {
            return;
        }
        C1921120zz1.LIZ.getClass();
        MallTabIconConfig mallTabIconConfig = C1921120zz1.LIZIZ;
        if (mallTabIconConfig != null && (preloadBGImage = mallTabIconConfig.getPreloadBGImage()) != null) {
            for (PreloadBGImageConfig preloadBGImageConfig : preloadBGImage) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Long startTime = preloadBGImageConfig.getStartTime();
                if (startTime != null && jCurrentTimeMillis < startTime.longValue()) {
                    return;
                }
                Long endTime = preloadBGImageConfig.getEndTime();
                if (endTime != null && jCurrentTimeMillis > endTime.longValue()) {
                    return;
                }
                Map<String, List<String>> imageUrls = preloadBGImageConfig.getImageUrls();
                if (imageUrls != null) {
                    if (TiktokSkinHelper.isNightMode()) {
                        List<String> list = imageUrls.get("dark");
                        if (list != null) {
                            for (String str : list) {
                                IECImageXService iECImageXService = (IECImageXService) ECSdk.INSTANCE.getService(IECImageXService.class);
                                if (iECImageXService != null) {
                                    Priority priority = Priority.IMMEDIATE;
                                    String bizTag = preloadBGImageConfig.getBizTag();
                                    if (bizTag == null) {
                                        bizTag = "";
                                    }
                                    String sceneTag = preloadBGImageConfig.getSceneTag();
                                    if (sceneTag == null) {
                                        sceneTag = "";
                                    }
                                    iECImageXService.preloadImage(str, priority, bizTag, sceneTag, LIZ(), true, null, null, null, null);
                                }
                            }
                        }
                    } else {
                        List<String> list2 = imageUrls.get("light");
                        if (list2 != null) {
                            for (String str2 : list2) {
                                IECImageXService iECImageXService2 = (IECImageXService) ECSdk.INSTANCE.getService(IECImageXService.class);
                                if (iECImageXService2 != null) {
                                    Priority priority2 = Priority.IMMEDIATE;
                                    String bizTag2 = preloadBGImageConfig.getBizTag();
                                    if (bizTag2 == null) {
                                        bizTag2 = "";
                                    }
                                    String sceneTag2 = preloadBGImageConfig.getSceneTag();
                                    if (sceneTag2 == null) {
                                        sceneTag2 = "";
                                    }
                                    iECImageXService2.preloadImage(str2, priority2, bizTag2, sceneTag2, LIZ(), true, null, null, null, null);
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
