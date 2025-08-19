package com.bytedance.android.livesdk.gecko;

import X.C442650HHg;
import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LOCAL_TEST_USE_ONLINE_GECKO;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LiveGeckoConfig {
    public static final LiveGeckoConfig LIZ = new LiveGeckoConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(73));
    public static String LIZJ = "";

    @JvmStatic
    public static final Map<String, OptionCheckUpdateParams.CustomValue> getCustomParams() {
        HashMap map = new HashMap();
        if (ServiceManager.getService(IMiddleWareHostContext.class) != null) {
            map.put("business_version", new OptionCheckUpdateParams.CustomValue() { // from class: X.0q4x
                @Override // com.bytedance.geckox.OptionCheckUpdateParams.CustomValue
                public final Object getValue() {
                    return ((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).getVersionName();
                }
            });
        }
        return map;
    }

    public static String LIZ() {
        Application applicationLIZ = C442650HHg.LIZ();
        if (applicationLIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationLIZ).getAbsolutePath());
            sb.append("/offlineX");
            return StringBuilderCache.release(sb);
        }
        return null;
    }

    @JvmStatic
    public static final String getGeckoAccessKey() {
        if (LOCAL_TEST_USE_ONLINE_GECKO.INSTANCE.getValue().booleanValue() || !((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).isBoe()) {
            return "5fb33cde3ebff01c8433ddc22aac0816";
        }
        return "68f927652a5370ec9f4ae1dbaf56fd85";
    }

    @JvmStatic
    public static final String getGeckoSaveDir() {
        LIZ.getClass();
        Object value = LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (((Boolean) value).booleanValue()) {
            String str = LIZJ;
            if (str != null && str.length() > 0) {
                return str;
            }
            String strLIZ = LIZ();
            LIZJ = strLIZ;
            return strLIZ;
        }
        String strLIZ2 = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("geckox save path: ");
        sb.append(strLIZ2);
        ALogger.d("LiveGeckoConfig", StringBuilderCache.release(sb));
        return strLIZ2;
    }
}
