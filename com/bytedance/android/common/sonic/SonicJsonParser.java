package com.bytedance.android.common.sonic;

import X.C1290770jaK;
import com.GlobalProxyLancet;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;

/* loaded from: classes21.dex */
public class SonicJsonParser {
    public static native boolean isNeonSupported();

    public static native Object[] processTokens(String str);

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("sonicjson");
    }

    public static <T> T parseJson(String str, Class<T> cls) {
        if (str == null) {
            return null;
        }
        return (T) GsonProtectorUtils.fromJson(new Gson(), new C1290770jaK(str), cls);
    }

    public static <T> T parseJson(Gson gson, String str, Class<T> cls) {
        if (str == null) {
            return null;
        }
        return (T) GsonProtectorUtils.fromJson(gson, new C1290770jaK(str), cls);
    }
}
