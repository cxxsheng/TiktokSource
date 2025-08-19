package com.bytedance.android.ec.core.cps;

import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.security.Sword.Sword;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS343S0000000_45;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes41.dex */
public final class CyberProtectionConfig {
    public static final CyberProtectionConfig LIZ = new CyberProtectionConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS343S0000000_45.get$arr$(0));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((CyberProtectionConfig$ecDynamicEventEnable$2) new Function0<Integer>() { // from class: com.bytedance.android.ec.core.cps.CyberProtectionConfig$ecDynamicEventEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            Object value;
            Object value2;
            Object hostSettings = 0;
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_dynamic_event_enable_android", hostSettings, true)) == null) {
                    value2 = hostSettings;
                }
                hostSettings = OptSettingManager.getHostSettings("ec_dynamic_event_enable_android", value2, hostSettings);
            } else {
                IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_dynamic_event_enable_android", hostSettings, true)) != null) {
                    hostSettings = value;
                }
            }
            return (Integer) hostSettings;
        }
    });

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ConfigError {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ConfigError[] $VALUES;
        public static final ConfigError Decode;
        public static final ConfigError JSON;
        public static final ConfigError Lack;

        public static EnumEntries<ConfigError> getEntries() {
            return $ENTRIES;
        }

        public static ConfigError[] values() {
            return (ConfigError[]) $VALUES.clone();
        }

        static {
            ConfigError configError = new ConfigError("Decode", 0);
            Decode = configError;
            ConfigError configError2 = new ConfigError("Lack", 1);
            Lack = configError2;
            ConfigError configError3 = new ConfigError("JSON", 2);
            JSON = configError3;
            ConfigError[] configErrorArr = {configError, configError2, configError3};
            $VALUES = configErrorArr;
            $ENTRIES = EnumEntriesKt.enumEntries(configErrorArr);
        }

        public static ConfigError valueOf(String str) {
            return (ConfigError) Enum.valueOf(ConfigError.class, str);
        }

        public ConfigError(String str, int i) {
        }
    }

    public static Pair LIZ(Class cls, String str) {
        Pair pair;
        String strDecodeToString;
        try {
            byte[] bArrClientUnpackedBase64 = Sword.clientUnpackedBase64(str);
            if (bArrClientUnpackedBase64 == null || (strDecodeToString = StringsKt__StringsJVMKt.decodeToString(bArrClientUnpackedBase64)) == null || (pair = TuplesKt.to(strDecodeToString, null)) == null) {
                pair = TuplesKt.to(null, ConfigError.Decode);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.cps.cyb", "deccon", "java/lang/Throwable", ProfileManager.VERSION);
            pair = TuplesKt.to(null, ConfigError.Decode);
        }
        String str2 = (String) pair.getFirst();
        Object second = pair.getSecond();
        if (second != null) {
            return TuplesKt.to(null, second);
        }
        try {
            return TuplesKt.to(GsonHelper.get().fromJson(str2, cls), null);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.e.co.cps.cyb", "gstr5con", "java/lang/Throwable", ProfileManager.VERSION);
            return TuplesKt.to(null, ConfigError.JSON);
        }
    }
}
