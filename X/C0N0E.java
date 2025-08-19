package X;

import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N0E, reason: invalid class name */
/* loaded from: classes7.dex */
public abstract class C0N0E implements IDLXBridgeMethod {
    public final IDLXBridgeMethod.Access a = IDLXBridgeMethod.Access.PUBLIC;
    public final IDLXBridgeMethod.Compatibility b = IDLXBridgeMethod.Compatibility.Compatible;

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public boolean canRunInBackground() {
        return false;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final IDLXBridgeMethod.Access getAccess() {
        return this.a;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final IDLXBridgeMethod.Compatibility getCompatibility() {
        return this.b;
    }

    public static void LIZIZ(String str, Map result) {
        Intrinsics.checkNotNullParameter(result, "result");
        result.put("error_code", -100);
        result.put("error_info", String.valueOf(C589700Mxp.LJIIJJI(str)));
    }

    public final void LIZ(Map<String, ? extends Object> params, Map<String, ? extends Object> result) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(result, "result");
        Lazy lazy = ECMallLogUtil.LIZ;
        ECMallLogUtil.LJI(getName(), params, result);
    }
}
