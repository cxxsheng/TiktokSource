package X;

import com.bytedance.forest.model.ForestConfig;
import com.bytedance.forest.model.GeckoConfig;
import com.bytedance.forest.utils.LogUtils;
import com.bytedance.ies.bullet.service.base.BulletSettings;
import com.bytedance.ies.bullet.service.base.ISettingService;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.resourceloader.config.ResourceLoaderConfig;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.AFLambdaS488S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0pne, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1529670pne {
    public static final C1529670pne LIZ = new C1529670pne();
    public static final ForestConfig LIZIZ = new ForestConfig("", null, 0 == true ? 1 : 0, 6, 0 == true ? 1 : 0);
    public static final ConcurrentHashMap<String, GeckoConfig> LIZJ = new ConcurrentHashMap<>();

    public final synchronized void LIZ(String bid, ResourceLoaderConfig rlConfig) {
        boolean z;
        boolean z2;
        BulletSettings bulletSettingsProvideBulletSettings;
        int forestNormalPoolSize;
        long jLongValue;
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(rlConfig, "rlConfig");
        if (Intrinsics.areEqual(bid, "default_bid")) {
            ForestConfig forestConfig = LIZIZ;
            if (forestConfig.getGeckoConfig() != null) {
                LogUtils logUtils = LogUtils.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Default gecko config already exists! Config is ");
                sb.append(forestConfig.getGeckoConfig());
                String strRelease = StringBuilderCache.release(sb);
                logUtils.getClass();
                LogUtils.LIZ("ForestConfigHelper", strRelease, false, null, "", null);
            } else {
                forestConfig.setEnableNegotiation(true);
                ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
                if (iSettingService != null) {
                    bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings();
                } else {
                    bulletSettingsProvideBulletSettings = null;
                }
                int forestPreloadPoolSize = 5;
                if (bulletSettingsProvideBulletSettings == null) {
                    forestNormalPoolSize = 5;
                } else {
                    forestNormalPoolSize = bulletSettingsProvideBulletSettings.getForestNormalPoolSize();
                }
                forestConfig.LIZJ = forestNormalPoolSize * 1024 * 1024;
                if (bulletSettingsProvideBulletSettings != null) {
                    forestPreloadPoolSize = bulletSettingsProvideBulletSettings.getForestPreloadPoolSize();
                }
                forestConfig.LIZLLL = forestPreloadPoolSize * 1024 * 1024;
                forestConfig.LIZIZ = AFLambdaS488S0000000_31.get$arr$(2);
                GeckoConfig geckoConfigLIZ = C1529680pnf.LIZ(rlConfig.getDftGeckoCfg(), rlConfig.getAppId(), rlConfig.getAppVersion(), rlConfig.getDid(), rlConfig.getRegion());
                forestConfig.LJIIIIZZ = geckoConfigLIZ;
                LIZJ.put(bid, geckoConfigLIZ);
                LogUtils logUtils2 = LogUtils.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Register default gecko config=");
                sb2.append(forestConfig.getGeckoConfig());
                String strRelease2 = StringBuilderCache.release(sb2);
                logUtils2.getClass();
                LogUtils.LIZ("ForestConfigHelper", strRelease2, false, null, "", null);
            }
            for (String str : C1531420pqT.LIZ()) {
                Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(rlConfig.getAppId());
                if (longOrNull != null) {
                    jLongValue = longOrNull.longValue();
                } else {
                    jLongValue = 0;
                }
                GeckoConfig geckoConfig = new GeckoConfig(jLongValue, str, "offlineX", rlConfig.getAppVersion(), rlConfig.getDid(), rlConfig.getRegion(), true);
                ForestConfig forestConfig2 = LIZIZ;
                forestConfig2.LJIIIZ.put(str, geckoConfig);
                LogUtils logUtils3 = LogUtils.INSTANCE;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Register annie gecko config=");
                sb3.append(forestConfig2.LJIIIZ.get(str));
                sb3.append(" when register default bid");
                String strRelease3 = StringBuilderCache.release(sb3);
                logUtils3.getClass();
                LogUtils.LIZ("ForestConfigHelper", strRelease3, false, null, "", null);
            }
        } else {
            com.bytedance.ies.bullet.service.base.resourceloader.config.GeckoConfig dftGeckoCfg = rlConfig.getDftGeckoCfg();
            if (!Intrinsics.areEqual(bid, "webcast") && !Intrinsics.areEqual(bid, "live")) {
                z = false;
            } else {
                z = true;
            }
            LIZIZ(bid, dftGeckoCfg, rlConfig, z);
        }
        Iterator<T> it = rlConfig.getGeckoConfigs().entrySet().iterator();
        while (it.hasNext()) {
            com.bytedance.ies.bullet.service.base.resourceloader.config.GeckoConfig geckoConfig2 = (com.bytedance.ies.bullet.service.base.resourceloader.config.GeckoConfig) ((Map.Entry) it.next()).getValue();
            if (!Intrinsics.areEqual(bid, "webcast") && !Intrinsics.areEqual(bid, "live")) {
                z2 = false;
            } else {
                z2 = true;
            }
            LIZIZ(bid, geckoConfig2, rlConfig, z2);
        }
    }

    public static void LIZIZ(String str, com.bytedance.ies.bullet.service.base.resourceloader.config.GeckoConfig geckoConfig, ResourceLoaderConfig resourceLoaderConfig, boolean z) {
        String accessKey = geckoConfig.getAccessKey();
        ForestConfig forestConfig = LIZIZ;
        GeckoConfig geckoConfigLIZ = forestConfig.LJIIIZ.get(accessKey);
        if (!z && geckoConfigLIZ != null) {
            LogUtils logUtils = LogUtils.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Gecko config of ");
            sb.append(accessKey);
            sb.append(" already exists! Config is ");
            sb.append(forestConfig.LJIIIZ.get(accessKey));
            String strRelease = StringBuilderCache.release(sb);
            logUtils.getClass();
            LogUtils.LIZ("ForestConfigHelper", strRelease, false, null, "", null);
        } else {
            geckoConfigLIZ = C1529680pnf.LIZ(geckoConfig, resourceLoaderConfig.getAppId(), resourceLoaderConfig.getAppVersion(), resourceLoaderConfig.getDid(), resourceLoaderConfig.getRegion());
            forestConfig.LJIIIZ.put(accessKey, geckoConfigLIZ);
            LogUtils logUtils2 = LogUtils.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Register minor gecko config=");
            sb2.append(forestConfig.LJIIIZ.get(accessKey));
            sb2.append(" for ");
            sb2.append(accessKey);
            String strRelease2 = StringBuilderCache.release(sb2);
            logUtils2.getClass();
            LogUtils.LIZ("ForestConfigHelper", strRelease2, false, null, "", null);
        }
        if (LIZJ.putIfAbsent(str, geckoConfigLIZ) == null) {
            LogUtils logUtils3 = LogUtils.INSTANCE;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Register minor gecko config=");
            sb3.append(forestConfig.LJIIIZ.get(accessKey));
            sb3.append(" for ");
            sb3.append(str);
            String strRelease3 = StringBuilderCache.release(sb3);
            logUtils3.getClass();
            LogUtils.LIZ("ForestConfigHelper", strRelease3, false, null, "", null);
            return;
        }
        LogUtils logUtils4 = LogUtils.INSTANCE;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("Gecko config of ");
        sb4.append(str);
        sb4.append(" already exists! Config is ");
        sb4.append(forestConfig.LJIIIZ.get(accessKey));
        String strRelease4 = StringBuilderCache.release(sb4);
        logUtils4.getClass();
        LogUtils.LIZ("ForestConfigHelper", strRelease4, false, null, "", null);
    }
}
