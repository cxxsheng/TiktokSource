package X;

import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.android.base.runtime.depend.IUserDepend;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.tt.miniapp.change.DdlTimeType;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q7W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1541990q7W extends AbstractC1513900pOD {
    public final String b = "appInfo";

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.b;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(XReadableMap xReadableMap, XBridgeMethod.Callback callback, XBridgePlatformType xBridgePlatformType) {
        String skinType;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String skinName = null;
        Intrinsics.areEqual("PUBLIC", XCollectionsKt.optString(xReadableMap, "permissionGroup", ""));
        HashMap map = new HashMap();
        IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
        if (iHostContextDepend != null) {
            map.put("appVersion", iHostContextDepend.getVersionName());
            map.put("device_id", iHostContextDepend.getDeviceId());
            String networkAccessType = NetworkUtils.getNetworkAccessType(iHostContextDepend.getApplicationContext());
            Intrinsics.checkExpressionValueIsNotNull(networkAccessType, "NetworkUtils.getNetworkA….getApplicationContext())");
            map.put("netType", networkAccessType);
            map.put("appName", iHostContextDepend.getAppName());
            map.put("aid", String.valueOf(iHostContextDepend.getAppId()));
            map.put(DdlTimeType.versionCode, String.valueOf(iHostContextDepend.getVersionCode()));
            map.put("channel", iHostContextDepend.getChannel());
            String str = Build.VERSION.RELEASE;
            Intrinsics.checkExpressionValueIsNotNull(str, "Build.VERSION.RELEASE");
            map.put("os_version", str);
            map.put("device_platform", "android");
            map.put("ironManSupported", String.valueOf(iHostContextDepend.isMiniAppEnable()));
            map.put("prefetch_enable", ProfileManager.VERSION);
            String str2 = Build.MODEL;
            Intrinsics.checkExpressionValueIsNotNull(str2, "Build.MODEL");
            map.put("device_type", str2);
        }
        IUserDepend iUserDepend = C1544500qBZ.LJIIJ;
        if (iUserDepend != null) {
            String secUid = iUserDepend.getSecUid();
            if (secUid == null) {
                secUid = "";
            }
            map.put("user_id", secUid);
        }
        linkedHashMap.putAll(map);
        IHostContextDepend iHostContextDepend2 = C1544500qBZ.LIZLLL;
        if (iHostContextDepend2 != null && iHostContextDepend2.isDebuggable()) {
            C789330Ur2.LIZ(linkedHashMap, "useBOE", Boolean.valueOf(iHostContextDepend2.isBoeEnable()));
            C789330Ur2.LIZ(linkedHashMap, "boeChannel", iHostContextDepend2.getBoeChannel());
            C789330Ur2.LIZ(linkedHashMap, "usePPE", Boolean.valueOf(iHostContextDepend2.isPPEEnable()));
            C789330Ur2.LIZ(linkedHashMap, "ppeChannel", iHostContextDepend2.getPPEChannel());
        }
        C789330Ur2.LIZ(linkedHashMap, "code", 1);
        IHostContextDepend iHostContextDepend3 = C1544500qBZ.LIZLLL;
        if (iHostContextDepend3 != null) {
            skinType = iHostContextDepend3.getSkinType();
        } else {
            skinType = null;
        }
        C789330Ur2.LIZ(linkedHashMap, "app_skin", skinType);
        IHostContextDepend iHostContextDepend4 = C1544500qBZ.LIZLLL;
        if (iHostContextDepend4 != null) {
            skinName = iHostContextDepend4.getSkinName();
        }
        C789330Ur2.LIZ(linkedHashMap, "appTheme", skinName);
        AbstractC1149410fuK.LIZ(callback, linkedHashMap);
    }
}
