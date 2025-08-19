package com.benchmark.strategy.nativePort;

import X.C1787380wVJ;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ByteBenchFeatureCenterPort {
    public static native void native_registerComponent(String str);

    public static native void native_registerFeaturePool(String str, String str2);

    public static native void native_setEventSource(String str);

    public static native void native_unregisterFeaturePool(String str, String str2);

    public static native void native_unregisterFeaturePoolAll(String str);

    public static native void native_updateNumberFeatureValue(String str, double d);

    public static native void native_updateStrFeatureValue(String str, String str2);

    static {
        new HashMap();
    }

    public static void LIZJ(double d) {
        if (!C1787380wVJ.LIZJ) {
            return;
        }
        native_updateNumberFeatureValue("upload_speed_probe", d);
    }

    public static void LIZ(String str, JSONObject jSONObject) {
        if (!C1787380wVJ.LIZJ) {
            return;
        }
        native_registerFeaturePool(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
    }

    public static void LIZLLL(String str, String str2) {
        if (!C1787380wVJ.LIZJ) {
            return;
        }
        native_updateStrFeatureValue(str, str2);
    }

    public static void LIZIZ(String str, List<String> list) {
        if (C1787380wVJ.LIZJ && !list.isEmpty()) {
            String strRelease = list.get(0);
            for (int i = 1; i < list.size(); i++) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                String strRelease2 = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease2);
                sb2.append(list.get(i));
                strRelease = StringBuilderCache.release(sb2);
            }
            native_unregisterFeaturePool(str, strRelease);
        }
    }
}
