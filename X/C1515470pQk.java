package X;

import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pQk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1515470pQk implements IBridgeMethod, StatefulMethod {
    public final /* synthetic */ String a;
    public final /* synthetic */ C1515460pQj b;

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final boolean getNeedCallback() {
        return false;
    }

    @Override // com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final IBridgeMethod.Access getAccess() {
        return IBridgeMethod.Access.PUBLIC;
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    public C1515470pQk(String str, C1515460pQj c1515460pQj) {
        this.a = str;
        this.b = c1515460pQj;
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
    public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JSONObject jSONObjectInvoke = this.b.LIZ.invoke(this.a, params);
        Intrinsics.checkNotNullExpressionValue(jSONObjectInvoke, "invoke(...)");
        callback.onComplete(jSONObjectInvoke);
    }
}
