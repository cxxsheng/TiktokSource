package X;

import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n7J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1426540n7J extends BaseStatelessMethod<C1426550n7K, JsonObject> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final JsonObject invoke(C1426550n7K c1426550n7K, CallContext callContext) {
        C1426550n7K param = c1426550n7K;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(callContext, "callContext");
        RxBus.LIZJ().LIZ(new C2035207rP(param.LIZ()));
        return null;
    }
}
