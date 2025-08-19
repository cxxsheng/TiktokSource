package X;

import android.net.Uri;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.card.util.ECLynxBuildUtilKt;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Myz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C590420Myz {
    public static Boolean LIZIZ;
    public static final C590420Myz LIZ = new C590420Myz();
    public static final HashMap<String, Object> LIZJ = new HashMap<>();

    public static boolean LIZ() {
        Boolean boolValueOf;
        InterfaceC589760Mxv iHybridHostAppInfo;
        if (LIZIZ == null) {
            IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
            if (iHybridHostServiceObtainECHostService != null && (iHybridHostAppInfo = iHybridHostServiceObtainECHostService.getIHybridHostAppInfo()) != null) {
                boolValueOf = Boolean.valueOf(iHybridHostAppInfo.isNightMode());
            } else {
                boolValueOf = null;
            }
            LIZIZ = boolValueOf;
        }
        Boolean bool = LIZIZ;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static Map LIZIZ(String schema, Map map, Map map2) {
        boolean z;
        InterfaceC589760Mxv iHybridHostAppInfo;
        String str;
        Intrinsics.checkNotNullParameter(schema, "schema");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ.getClass();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        boolean z2 = false;
        if (StringsKt__StringsKt.isBlank(schema)) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            try {
                Uri uri = Uri.parse(schema);
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
                for (String str2 : queryParameterNames) {
                    String queryParameter = uri.getQueryParameter(str2);
                    if (queryParameter != null) {
                        linkedHashMap2.put(str2, queryParameter);
                    }
                }
                Result.m1866constructorimpl(uri);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.hy.car.uti.ecg5", "gqit", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        linkedHashMap.put("queryItems", linkedHashMap2);
        LIZ.getClass();
        HashMap<String, Object> map3 = LIZJ;
        if (map3.isEmpty()) {
            IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
            if (iHybridHostServiceObtainECHostService != null) {
                iHybridHostAppInfo = iHybridHostServiceObtainECHostService.getIHybridHostAppInfo();
            } else {
                iHybridHostAppInfo = null;
            }
            if (iHybridHostAppInfo != null) {
                String appId = iHybridHostAppInfo.getAppId();
                if (appId != null) {
                    map3.put("appID", appId);
                }
                String appId2 = iHybridHostAppInfo.getAppId();
                if (appId2 != null) {
                    map3.put("aid", appId2);
                }
                String appName = iHybridHostAppInfo.getAppName();
                if (appName != null) {
                    map3.put("appName", appName);
                }
                String appVersionName = iHybridHostAppInfo.getAppVersionName();
                if (appVersionName != null) {
                    map3.put("appVersion", appVersionName);
                }
                String channel = iHybridHostAppInfo.getChannel();
                if (channel != null) {
                    map3.put("channel", channel);
                }
                String serverDeviceId = iHybridHostAppInfo.getServerDeviceId();
                if (serverDeviceId != null) {
                    map3.put("deviceID", serverDeviceId);
                }
                String updateVersionCode = iHybridHostAppInfo.getUpdateVersionCode();
                if (updateVersionCode != null) {
                    map3.put("updateVersionCode", updateVersionCode);
                }
                if (iHybridHostAppInfo.isNightMode()) {
                    str = "dark";
                } else {
                    str = "light";
                }
                map3.put("appTheme", str);
                map3.put("os", "android");
            }
        }
        linkedHashMap.putAll(map3);
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        if (map2 != null) {
            Map mutableMap = MapsKt__MapsKt.toMutableMap(map2);
            C592360N5b c592360N5bLIZIZ = ECLynxBuildUtilKt.LIZIZ();
            if (c592360N5bLIZIZ != null && c592360N5bLIZIZ.LIZIZ()) {
                z2 = true;
            }
            if (z2) {
                mutableMap.put("enableWhiteBoard", Boolean.TRUE);
            }
            linkedHashMap.put("ec_extra", mutableMap);
        }
        return linkedHashMap;
    }
}
