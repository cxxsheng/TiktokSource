package X;

import android.content.Context;
import com.bytedance.android.ad.rifle.bridge.params.PlatformDataTransformerFactory;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import java.util.LinkedHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pQR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1515280pQR extends AbstractC1513890pOC {
    public final String b = "download_app_ad";

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.b;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(XReadableMap xReadableMap, XBridgeMethod.Callback callback, XBridgePlatformType xBridgePlatformType) throws JSONException, NumberFormatException {
        Context context = (Context) provideContext(Context.class);
        C11WY c11wy = (C11WY) provideContext(C11WY.class);
        if (context != null && c11wy != null) {
            PlatformDataTransformerFactory.LIZLLL.getClass();
            JSONObject jSONObject = PlatformDataTransformerFactory.LIZ(xBridgePlatformType).readableMap2Json(xReadableMap);
            C1515360pQZ.LIZ.getClass();
            c11wy.LIZIZ(context, C1515360pQZ.LIZ(jSONObject));
            XCoreBridgeMethod.onSuccess$default(this, callback, new LinkedHashMap(), null, 4, null);
            return;
        }
        XCoreBridgeMethod.onFailure$default(this, callback, 0, "context or download mgr missing", null, 8, null);
    }
}
