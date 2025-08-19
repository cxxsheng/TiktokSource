package com.bytedance.android.ec.core.buynow;

import X.C1GVR;
import X.C1GVS;
import com.bytedance.android.ec.core.utils.ThreadUtilKt;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS136S1000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class BuyNowPrefetchPitayaJudger {
    public static final Map<String, C1GVR> LIZ = new LinkedHashMap();
    public static boolean LIZIZ;

    public static void LJ() {
        String appId = ECAppInfoService.INSTANCE.getAppId();
        if (appId != null) {
            ThreadUtilKt.LIZIZ(new ALambdaS136S1000000_48(appId, 0));
        }
    }

    public static C1GVR LIZ(String str) {
        Map<String, C1GVR> map = LIZ;
        C1GVR c1gvr = (C1GVR) ((LinkedHashMap) map).get(str);
        if (c1gvr == null) {
            C1GVR c1gvr2 = new C1GVR(0);
            map.put(str, c1gvr2);
            return c1gvr2;
        }
        return c1gvr;
    }

    public static boolean LIZJ(String str) {
        C1GVR c1gvrLIZ = LIZ(str);
        String str2 = c1gvrLIZ.LIZ;
        String str3 = c1gvrLIZ.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str3);
        sb.append('_');
        sb.append(str);
        return Intrinsics.areEqual(str2, StringBuilderCache.release(sb));
    }

    public static void LIZIZ(String str) {
        C1GVS c1gvs;
        Function0<Unit> function0;
        C1GVR c1gvrLIZ = LIZ(str);
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("BuyNowPrefetchPitayaJudger");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleHitForest ");
        sb.append(c1gvrLIZ.LIZ);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        WeakReference<C1GVS> weakReference = c1gvrLIZ.LIZIZ;
        if (weakReference != null && (c1gvs = weakReference.get()) != null && (function0 = c1gvs.LIZ) != null) {
            function0.invoke();
        }
    }

    public static void LIZLLL(String str, String sceneName, Function0 successCallback) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        if (str == null) {
            return;
        }
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("BuyNowPrefetchPitayaJudger");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("judgeToPrefetch productID: ");
        sb.append(str);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append('_');
        sb2.append(sceneName);
        String strRelease = StringBuilderCache.release(sb2);
        C1GVR c1gvrLIZ = LIZ(sceneName);
        c1gvrLIZ.LIZ = strRelease;
        c1gvrLIZ.LIZIZ = new WeakReference<>(new C1GVS(successCallback));
        if (LIZJ(sceneName)) {
            LIZIZ(sceneName);
            LIZ.put(sceneName, null);
        }
    }
}
