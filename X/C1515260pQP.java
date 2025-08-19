package X;

import com.bytedance.android.ad.rifle.bridge.params.PlatformDataTransformerFactory;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import java.util.LinkedHashMap;
import org.json.JSONObject;

/* renamed from: X.0pQP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1515260pQP extends AbstractC1513900pOD {
    public final String b = "ad.sendLog";

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.b;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(XReadableMap xReadableMap, XBridgeMethod.Callback callback, XBridgePlatformType xBridgePlatformType) {
        String strOptString = XCollectionsKt.optString(xReadableMap, "eventName", "");
        if (strOptString.length() == 0) {
            XCoreBridgeMethod.onFailure$default(this, callback, -3, C1523130pd6.LIZ(-3), null, 8, null);
            return;
        }
        XCollectionsKt.optString(xReadableMap, "version", "");
        PlatformDataTransformerFactory.LIZLLL.getClass();
        JSONObject jSONObject = PlatformDataTransformerFactory.LIZ(xBridgePlatformType).readableMap2Json(xReadableMap.getMap("params"));
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            iAppLogDepend.onEventV3Json(strOptString, jSONObject);
        }
        XCoreBridgeMethod.onSuccess$default(this, callback, new LinkedHashMap(), null, 4, null);
    }
}
