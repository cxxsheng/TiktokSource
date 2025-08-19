package X;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;

/* renamed from: X.0gDQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1161250gDQ extends C1161230gDO {
    public final String d = "LuckyDogGetSettingsDecodedMethod";

    @Override // X.C1161230gDO, com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return "luckyCatGetSettingsInfoDecoded";
    }

    @Override // X.C1161230gDO
    public final String LIZIZ() {
        return this.d;
    }

    @Override // X.C1161230gDO, com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(XReadableMap xReadableMap, XBridgeMethod.Callback callback, XBridgePlatformType xBridgePlatformType) {
        LIZJ(xReadableMap, callback, true);
    }
}
