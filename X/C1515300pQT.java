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

/* renamed from: X.0pQT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1515300pQT extends AbstractC1513890pOC {
    public final String b = "ad.subscribeAppAd";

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
            c11wy.LIZJ(context, C1515360pQZ.LIZ(C1515360pQZ.LIZIZ(jSONObject)));
            XCoreBridgeMethod.onSuccess$default(this, callback, new LinkedHashMap(), null, 4, null);
            return;
        }
        XCoreBridgeMethod.onFailure$default(this, callback, 0, "context or mgr is null", null, 8, null);
    }
}
