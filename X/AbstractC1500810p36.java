package X;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.XReadableType;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0p36, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1500810p36 extends XCoreBridgeMethod {
    public final String a = "x.showToast";
    public final XBridgeMethod.Access b = XBridgeMethod.Access.PROTECT;

    public abstract void LIZ(C1500820p37 c1500820p37, C1500840p39 c1500840p39, XBridgePlatformType xBridgePlatformType);

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
    public final XBridgeMethod.Access getAccess() {
        return this.b;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        String strOptString = XCollectionsKt.optString(params, "message", "");
        int iOptDouble = 1;
        if (strOptString.length() != 0) {
            String strOptString2 = XCollectionsKt.optString(params, "type", "");
            if (strOptString2.length() != 0) {
                if (params.hasKey("duration")) {
                    if (params.get("duration").getType() == XReadableType.Int) {
                        iOptDouble = XCollectionsKt.optInt(params, "duration", 1);
                    } else if (params.get("duration").getType() == XReadableType.Number) {
                        iOptDouble = (int) XCollectionsKt.optDouble(params, "duration", 1.0d);
                    }
                }
                C1500820p37 c1500820p37 = new C1500820p37(strOptString, strOptString2);
                c1500820p37.LIZIZ = Integer.valueOf(iOptDouble);
                LIZ(c1500820p37, new C1500840p39(this, callback), type);
                return;
            }
        }
        XCoreBridgeMethod.onFailure$default(this, callback, -3, null, null, 12, null);
    }
}
