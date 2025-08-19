package X;

import com.bytedance.geckox.GeckoGlobalConfig;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.annotation.GeckoRegister;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.settings.IGeckoRegister;
import com.bytedance.geckox.settings.model.GlobalConfigSettings;
import com.bytedance.iesgurd.core.ReportNode;
import com.bytedance.iesgurd.core.ReqType;
import com.bytedance.iesgurd.settings.GlobalSettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qas, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1560190qas {
    public static final Set<String> LIZ = new CopyOnWriteArraySet();
    public static final Map<String, ConcurrentHashMap<String, String>> LIZIZ = new ConcurrentHashMap();
    public static final List<IGeckoRegister> LIZJ = new CopyOnWriteArrayList();

    public static void LIZLLL(String str) {
        Object obj;
        if (!C1560200qat.LIZ.get()) {
            return;
        }
        if (C1559830qaI.LIZIZ.get()) {
            C1559830qaI.LIZ(ReqType.REGISTER_LATE, str);
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ((ConcurrentHashMap) LIZIZ).get(str);
        if (concurrentHashMap != null) {
            obj = concurrentHashMap.get("business_version");
        } else {
            obj = null;
        }
        if (!Intrinsics.areEqual(obj, C1560200qat.LJ.getAppVersion())) {
            GlobalConfigSettings globalConfigSettings = GlobalSettingsManager.LIZ;
            ReqType reqType = ReqType.REGISTER_LATE;
            GlobalSettingsManager.LJII = null;
            GlobalSettingsManager.LIZLLL(reqType, false);
        }
    }

    public static void LIZ(String str, Map map) {
        if (map != null && !map.isEmpty()) {
            GeckoLogger geckoLogger = GeckoLogger.LIZJ;
            ReportNode reportNode = ReportNode.GECKO_REGISTER_CUSTOM_PARAMS;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("register custom params: ");
            sb.append(str);
            sb.append(", ");
            sb.append(map);
            String strRelease = StringBuilderCache.release(sb);
            geckoLogger.getClass();
            GeckoLogger.LIZJ(reportNode, strRelease);
            Map<String, ConcurrentHashMap<String, String>> map2 = LIZIZ;
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) map2;
            if (concurrentHashMap.get(str) == null) {
                synchronized (map2) {
                    if (((ConcurrentHashMap) map2).get(str) == null) {
                        ((ConcurrentHashMap) map2).put(str, new ConcurrentHashMap());
                    }
                }
            }
            Object obj = concurrentHashMap.get(str);
            if (obj == null) {
                Intrinsics.throwNpe();
            }
            ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) obj;
            for (Map.Entry entry : map.entrySet()) {
                Object value = ((OptionCheckUpdateParams.CustomValue) entry.getValue()).getValue();
                if (value != null) {
                    concurrentHashMap2.put(entry.getKey(), value.toString());
                }
            }
        }
    }

    public static void LIZIZ(IGeckoRegister iGeckoRegister, boolean z) {
        int i;
        GeckoGlobalManager geckoGlobalManagerInst = GeckoGlobalManager.inst();
        Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst, "GeckoGlobalManager.inst()");
        GeckoGlobalConfig config = geckoGlobalManagerInst.getGlobalConfig();
        Intrinsics.checkExpressionValueIsNotNull(config, "config");
        GeckoGlobalConfig.ENVType env = config.getEnv();
        String className = iGeckoRegister.getClass().getName();
        GeckoLogger geckoLogger = GeckoLogger.LIZJ;
        ReportNode reportNode = ReportNode.GECKO_REGISTER_BY_IREGISTER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register gecko by IGeckoRegister, env: ");
        sb.append(env);
        sb.append(", class: ");
        sb.append(className);
        String strRelease = StringBuilderCache.release(sb);
        geckoLogger.getClass();
        GeckoLogger.LIZJ(reportNode, strRelease);
        GeckoRegister geckoRegister = (GeckoRegister) iGeckoRegister.getClass().getAnnotation(GeckoRegister.class);
        if (geckoRegister == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("GeckoRegister is invalid, class is ");
            sb2.append(className);
            GeckoLogger.LJFF(StringBuilderCache.release(sb2));
            return;
        }
        CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) LIZ;
        if (copyOnWriteArraySet.contains(className)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("GeckoRegister already register, class is ");
            sb3.append(className);
            GeckoLogger.LJFF(StringBuilderCache.release(sb3));
            return;
        }
        Intrinsics.checkExpressionValueIsNotNull(className, "className");
        copyOnWriteArraySet.add(className);
        String strTestAccessKey = geckoRegister.testAccessKey();
        String strBoeAccessKey = geckoRegister.boeAccessKey();
        String strProdAccessKey = geckoRegister.prodAccessKey();
        if (env != null && (i = C1560180qar.LIZ[env.ordinal()]) != 1) {
            if (i != 2) {
                if (i == 3) {
                    strTestAccessKey = strBoeAccessKey;
                }
            } else {
                strTestAccessKey = strProdAccessKey;
            }
        }
        if (strTestAccessKey.length() == 0) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("GeckoRegister access key is empty, class is ");
            sb4.append(className);
            GeckoLogger.LJFF(StringBuilderCache.release(sb4));
            return;
        }
        LIZ(strTestAccessKey, iGeckoRegister.registerCustomParams());
        String strRegisterRootDir = iGeckoRegister.registerRootDir(config.getContext());
        if (strRegisterRootDir != null && strRegisterRootDir.length() != 0) {
            GeckoGlobalManager.inst().registerAccessKey2Dir(strTestAccessKey, strRegisterRootDir);
        } else {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("GeckoRegister root dir is empty, class is ");
            sb5.append(className);
            GeckoLogger.LJFF(StringBuilderCache.release(sb5));
        }
        if (z) {
            LIZLLL(strTestAccessKey);
        }
    }

    public static void LIZJ(String str, String str2, Map map) {
        if (str.length() == 0) {
            GeckoLogger.LIZ("gecko register failed: accessKey is empty");
            return;
        }
        if (str2 != null && str2.length() != 0) {
            GeckoGlobalManager.inst().registerAccessKey2Dir(str, str2);
        }
        LIZ(str, map);
        LIZLLL(str);
    }
}
