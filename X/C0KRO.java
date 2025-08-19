package X;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.network.model.XRequestMethodParamModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KRO, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KRO implements C0KR4 {
    public final /* synthetic */ C0KRP LIZ;
    public final /* synthetic */ XRequestMethodParamModel LIZIZ;
    public final /* synthetic */ XBridgePlatformType LIZJ;
    public final /* synthetic */ XBridgeMethod.Callback LIZLLL;

    @Override // X.C0KR4
    public final void LIZ(C0KR6 result, String msg) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Map<String, Object> mapLIZ = C0KR5.LIZ(result);
        if (mapLIZ == null) {
            this.LIZ.LIZIZ(this.LIZIZ.LIZ(), -5, this.LIZIZ.getUrl(), "Invalid results", this.LIZJ.name(), -1);
            XCoreBridgeMethod.onFailure$default(this.LIZ, this.LIZLLL, -5, null, null, 12, null);
        } else {
            this.LIZ.onSuccess(this.LIZLLL, mapLIZ, msg);
        }
    }

    @Override // X.C0KR4
    public final void LIZIZ(int i, String msg, C0KR6 c0kr6) {
        Map<String, Object> linkedHashMap;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (c0kr6 != null) {
            linkedHashMap = C0KR5.LIZ(c0kr6);
            if (linkedHashMap == null) {
                XCoreBridgeMethod.onFailure$default(this.LIZ, this.LIZLLL, i, msg, null, 8, null);
                return;
            }
        } else {
            linkedHashMap = new LinkedHashMap<>();
        }
        this.LIZ.onFailure(this.LIZLLL, i, msg, linkedHashMap);
    }

    public C0KRO(C0KRP c0krp, XRequestMethodParamModel xRequestMethodParamModel, XBridgePlatformType xBridgePlatformType, XBridgeMethod.Callback callback) {
        this.LIZ = c0krp;
        this.LIZIZ = xRequestMethodParamModel;
        this.LIZJ = xBridgePlatformType;
        this.LIZLLL = callback;
    }
}
