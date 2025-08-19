package X;

import com.bytedance.ies.argus.bean.ArgusContainerType;
import com.bytedance.ies.argus.bean.ArgusVerifyAction;
import com.bytedance.sdk.xbridge.cn.auth.bean.AuthBridgeAccess;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pc1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1522460pc1 extends AbstractC1523970peS<C1522470pc2> {
    public final String LIZIZ;
    public final AuthBridgeAccess LIZJ;
    public final String LIZLLL;
    public final ArgusContainerType LJ;
    public final Lazy LJFF;

    @Override // com.bytedance.ies.argus.api.params.BaseAspectParams
    public final AbstractC1523690pe0 LJI() {
        return new C1522470pc2(AuthBridgeAccess.UNKNOWN);
    }

    @Override // X.AbstractC1524090pee
    public final JSONObject LIZJ(ArgusVerifyAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return (JSONObject) this.LJFF.getValue();
    }

    @Override // X.AbstractC1524090pee
    public final JSONObject LIZLLL(ArgusVerifyAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return (JSONObject) this.LJFF.getValue();
    }

    public C1522460pc1(String methodName, AuthBridgeAccess methodAuthType, String str, ArgusContainerType containerType) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(methodAuthType, "methodAuthType");
        Intrinsics.checkNotNullParameter(containerType, "containerType");
        this.LIZIZ = methodName;
        this.LIZJ = methodAuthType;
        this.LIZLLL = str;
        this.LJ = containerType;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 159));
    }
}
