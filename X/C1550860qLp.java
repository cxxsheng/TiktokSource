package X;

import android.os.Build;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.params.XBaseParamModel;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qLp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1550860qLp extends XCoreBridgeMethod {
    public final String a = "x.getAppInfo";
    public final XBridgeMethod.Access b = XBridgeMethod.Access.PROTECT;

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
    public final XBridgeMethod.Access getAccess() {
        return this.b;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType xBridgePlatformType) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(params, "params");
        new XBaseParamModel() { // from class: X.0qLr
            public static final /* synthetic */ int LIZ = 0;
        };
        IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
        if (iHostContextDepend != null) {
            C1550870qLq c1550870qLq = new C1550870qLq();
            c1550870qLq.LIZ = String.valueOf(iHostContextDepend.getAppId());
            c1550870qLq.LIZJ = iHostContextDepend.getAppName();
            c1550870qLq.LIZLLL = iHostContextDepend.getVersionName();
            c1550870qLq.LJ = iHostContextDepend.getChannel();
            c1550870qLq.LJFF = iHostContextDepend.getLanguage();
            c1550870qLq.LJI = Boolean.valueOf(iHostContextDepend.isTeenMode());
            c1550870qLq.LJII = iHostContextDepend.getSkinName();
            c1550870qLq.LJIIIIZZ = Build.VERSION.RELEASE;
            c1550870qLq.LJIIIZ = Integer.valueOf(StatusBarUtils.getStatusBarHeight(iHostContextDepend.getApplicationContext()));
            c1550870qLq.LJIIJ = "android";
            c1550870qLq.LJIIJJI = Build.MODEL;
            c1550870qLq.LJIIL = NetworkUtils.getNetworkTypeFast(iHostContextDepend.getApplicationContext()).name();
            String currentTelcomCarrier = iHostContextDepend.getCurrentTelcomCarrier();
            if (currentTelcomCarrier == null) {
                currentTelcomCarrier = "";
            }
            c1550870qLq.LJIILIIL = currentTelcomCarrier;
            IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
            if (iAppLogDepend != null) {
                HashMap map = new HashMap();
                iAppLogDepend.putCommonParams(map, true);
                if (map.containsKey("iid")) {
                    c1550870qLq.LIZIZ = (String) map.get("iid");
                }
            }
            String str = c1550870qLq.LIZIZ;
            if (str == null) {
                str = "";
            }
            c1550870qLq.LIZIZ = str;
            if (c1550870qLq.LIZ != null && c1550870qLq.LIZIZ != null && c1550870qLq.LIZJ != null && c1550870qLq.LIZLLL != null && c1550870qLq.LJ != null && (bool = c1550870qLq.LJI) != null) {
                bool.booleanValue();
                if (c1550870qLq.LJIIIIZZ != null && c1550870qLq.LJIIJ != null && c1550870qLq.LJIIJJI != null && c1550870qLq.LJIIL != null && c1550870qLq.LJIILIIL != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    String str2 = c1550870qLq.LIZ;
                    if (str2 != null) {
                        linkedHashMap.put("appID", str2);
                    }
                    String str3 = c1550870qLq.LIZIZ;
                    if (str3 != null) {
                        linkedHashMap.put("installID", str3);
                    }
                    String str4 = c1550870qLq.LIZJ;
                    if (str4 != null) {
                        linkedHashMap.put("appName", str4);
                    }
                    String str5 = c1550870qLq.LIZLLL;
                    if (str5 != null) {
                        linkedHashMap.put("appVersion", str5);
                    }
                    String str6 = c1550870qLq.LJ;
                    if (str6 != null) {
                        linkedHashMap.put("channel", str6);
                    }
                    String str7 = c1550870qLq.LJFF;
                    if (str7 != null) {
                        linkedHashMap.put("language", str7);
                    }
                    Boolean bool2 = c1550870qLq.LJI;
                    if (bool2 != null) {
                        linkedHashMap.put("isTeenMode", Boolean.valueOf(bool2.booleanValue()));
                    }
                    String str8 = c1550870qLq.LJIIIIZZ;
                    if (str8 != null) {
                        linkedHashMap.put("osVersion", str8);
                    }
                    Integer num = c1550870qLq.LJIIIZ;
                    if (num != null) {
                        linkedHashMap.put("statusBarHeight", Integer.valueOf(num.intValue()));
                    }
                    String str9 = c1550870qLq.LJIIJ;
                    if (str9 != null) {
                        linkedHashMap.put("devicePlatform", str9);
                    }
                    String str10 = c1550870qLq.LJIIJJI;
                    if (str10 != null) {
                        linkedHashMap.put("deviceModel", str10);
                    }
                    String str11 = c1550870qLq.LJIIL;
                    if (str11 != null) {
                        linkedHashMap.put("netType", str11);
                    }
                    String str12 = c1550870qLq.LJIILIIL;
                    if (str12 != null) {
                        linkedHashMap.put("carrier", str12);
                    }
                    String str13 = c1550870qLq.LJII;
                    if (str13 != null) {
                        linkedHashMap.put("appTheme", str13);
                    }
                    linkedHashMap.put("deviceID", iHostContextDepend.getDeviceId());
                    onSuccess(callback, linkedHashMap, "");
                    return;
                }
            }
            XCoreBridgeMethod.onFailure$default(this, callback, -5, null, null, 12, null);
            return;
        }
        XCoreBridgeMethod.onFailure$default(this, callback, 0, "hostContextDepend depend is null", null, 8, null);
    }
}
