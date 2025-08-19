package X;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pNJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1513340pNJ extends XCoreBridgeMethod {
    public final String a = "x.open";
    public final XBridgeMethod.Access b = XBridgeMethod.Access.PROTECT;

    public abstract void LIZ(C1513350pNK c1513350pNK, C1513360pNL c1513360pNL, XBridgePlatformType xBridgePlatformType);

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
    public final XBridgeMethod.Access getAccess() {
        return this.b;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
    public final Class<C1513350pNK> provideParamModel() {
        return C1513350pNK.class;
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
    public final Class<C1513370pNM> provideResultModel() {
        return C1513370pNM.class;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        String strOptString = XCollectionsKt.optString(params, "schema", "");
        if (strOptString.length() == 0) {
            XCoreBridgeMethod.onFailure$default(this, callback, -3, null, null, 12, null);
            return;
        }
        C1513350pNK c1513350pNK = new C1513350pNK();
        c1513350pNK.LIZ = strOptString;
        c1513350pNK.LIZIZ = XCollectionsKt.optBoolean(params, "replace", false);
        c1513350pNK.LIZJ = XCollectionsKt.optBoolean(params, "useSysBrowser", false);
        LIZ(c1513350pNK, new C1513360pNL(this, callback), type);
    }
}
