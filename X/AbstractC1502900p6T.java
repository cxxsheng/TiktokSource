package X;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.results.XDefaultResultModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0p6T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1502900p6T extends XCoreBridgeMethod {
    public final String a = "x.removeCalendarEvent";
    public final XBridgeMethod.Access b = XBridgeMethod.Access.PRIVATE;

    public abstract void LIZ(C1502910p6U c1502910p6U, C1502890p6S c1502890p6S, XBridgePlatformType xBridgePlatformType);

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
    public final XBridgeMethod.Access getAccess() {
        return this.b;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
    public final Class<C1502910p6U> provideParamModel() {
        return C1502910p6U.class;
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
    public final Class<XDefaultResultModel> provideResultModel() {
        return XDefaultResultModel.class;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        String strOptString = XCollectionsKt.optString(params, "eventID", "");
        if (strOptString.length() == 0) {
            XCoreBridgeMethod.onFailure$default(this, callback, -3, "param model convert to null", null, 8, null);
            return;
        }
        C1502910p6U c1502910p6U = new C1502910p6U();
        c1502910p6U.LIZ = strOptString;
        LIZ(c1502910p6U, new C1502890p6S(this, callback), type);
    }
}
