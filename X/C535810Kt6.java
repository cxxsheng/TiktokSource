package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import org.json.JSONObject;

/* renamed from: X.0Kt6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C535810Kt6 extends AbstractC1513900pOD {
    public final String b = "sendLogV3";

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.b;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(XReadableMap xReadableMap, XBridgeMethod.Callback callback, XBridgePlatformType xBridgePlatformType) {
        XReadableMap map;
        JSONObject jSONObject = null;
        String strOptString = XCollectionsKt.optString(xReadableMap, "event", "");
        if (strOptString != null && strOptString.length() != 0) {
            if (xReadableMap.hasKey("params") && (map = xReadableMap.getMap("params")) != null) {
                jSONObject = new JSONObject(map.toMap());
            }
            try {
                IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
                if (iAppLogDepend != null) {
                    iAppLogDepend.onEventV3Json(strOptString, jSONObject);
                }
                XCoreBridgeMethod.onSuccess$default(this, callback, new LinkedHashMap(), null, 4, null);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ad.rif.br.v2.sen39", "h", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                XCoreBridgeMethod.onFailure$default(this, callback, 0, message, null, 8, null);
                return;
            }
        }
        XCoreBridgeMethod.onFailure$default(this, callback, -3, "invalid event", null, 8, null);
    }
}
