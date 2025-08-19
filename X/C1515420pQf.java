package X;

import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pQf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1515420pQf implements IBridgeMethod, StatefulMethod {
    public final /* synthetic */ String a;
    public final /* synthetic */ C1552670qOk b;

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

    public C1515420pQf(String str, C1552670qOk c1552670qOk) {
        this.a = str;
        this.b = c1552670qOk;
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
    public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JSONObject jSONObjectInvoke = this.b.d.invoke(this.a, params);
        Intrinsics.checkNotNullExpressionValue(jSONObjectInvoke, "invoke(...)");
        callback.onComplete(jSONObjectInvoke);
    }
}
