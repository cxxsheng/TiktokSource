package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0HtR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C459580HtR {
    public static final Keva LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("plugin_info_keva_repo_name", 1);
    public static Boolean LIZIZ = null;

    public static boolean LIZIZ() {
        if (LIZIZ == null) {
            Keva keva = LIZ;
            Boolean boolValueOf = Boolean.valueOf(keva.getBoolean("EVER_ENV_IS_TEST", false));
            LIZIZ = boolValueOf;
            if (!boolValueOf.booleanValue()) {
                Boolean bool = Boolean.FALSE;
                LIZIZ = bool;
                keva.storeBoolean("EVER_ENV_IS_TEST", bool.booleanValue());
            }
        }
        return LIZIZ.booleanValue();
    }

    public static boolean LIZJ(String str) {
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PREVIOUS_HOST_VERSION_");
        sb.append(str);
        long j = keva.getLong(StringBuilderCache.release(sb), 0L);
        long updateVersionCode = AppContextManager.INSTANCE.getUpdateVersionCode();
        if (j != updateVersionCode) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("PREVIOUS_HOST_VERSION_");
            sb2.append(str);
            keva.storeLong(StringBuilderCache.release(sb2), updateVersionCode);
            return true;
        }
        return false;
    }

    public static boolean LIZ(Object obj, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PRE_DOWNLOAD_DOWNLOAD_");
        sb.append(str);
        sb.append("_");
        sb.append(obj);
        return LIZ.getBoolean(StringBuilderCache.release(sb), false);
    }
}
