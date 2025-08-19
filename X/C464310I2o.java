package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.safemode.SmartProtected.utils.logger.LLog;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.Gson;
import org.json.JSONException;

/* renamed from: X.0I2o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C464310I2o {
    public static Boolean LIZ;
    public static Boolean LIZIZ;
    public static Boolean LIZJ;
    public static Keva LIZLLL;

    public static Keva LIZIZ() {
        if (LIZLLL == null) {
            LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("fastboot_config", 1);
        }
        return LIZLLL;
    }

    public static int LIZ() {
        int i = LIZIZ().getInt("crash_count_threhold", 5);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCrashCountThrehold is ");
        sb.append(i);
        LLog.LIZ("FastBootSettings", StringBuilderCache.release(sb), new Object[0]);
        return i;
    }

    public static void LIZJ() throws JSONException {
        C464320I2p c464320I2p = (C464320I2p) SettingsManager.getInstance().getValueSafely("fast_boot_config", C464320I2p.class, null);
        if (LIZIZ() != null && c464320I2p != null) {
            LIZIZ().storeBoolean("fastboot_setting_enabled", c464320I2p.LIZ);
            LIZIZ().storeBoolean("fastboot_setting_enabled_debug", c464320I2p.LIZIZ);
            LIZIZ().storeBoolean("fastboot_setting_enabled_clear", c464320I2p.LIZJ);
            LIZIZ().storeInt("crash_count_threhold", c464320I2p.LIZLLL);
            Keva kevaLIZIZ = LIZIZ();
            Gson gson = C464350I2s.LIZ;
            kevaLIZIZ.storeString("clear_cache_files_white_list", C464350I2s.LIZ(c464320I2p.LJ));
            LLog lLog = LLog.LIZ;
            String strLIZ = C464350I2s.LIZ(c464320I2p);
            lLog.getClass();
            LLog.LIZLLL("FastBootSettings", strLIZ, "更新FastBoot配置:");
        }
    }
}
