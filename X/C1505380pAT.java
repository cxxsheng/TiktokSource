package X;

import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pAT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1505380pAT extends BridgeMethod implements StatefulMethod {
    public final ContextProviderFactory a;
    public final String b;

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1505380pAT(ContextProviderFactory providerFactory) {
        super(providerFactory);
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        this.a = providerFactory;
        this.b = "getBridgeList";
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
    public final void handle(JSONObject params, IBridgeMethod.ICallback callback) throws JSONException {
        Map<String, IGenericBridgeMethod> mapU1;
        Set<Map.Entry<String, IGenericBridgeMethod>> setEntrySet;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BulletContext bulletContext = (BulletContext) this.a.provideInstance(BulletContext.class);
        if (bulletContext != null) {
            JSONArray jSONArray = new JSONArray();
            InterfaceC1506120pBf bridgeRegistry = bulletContext.getBridgeRegistry();
            if (bridgeRegistry != null && (mapU1 = bridgeRegistry.u1()) != null && (setEntrySet = mapU1.entrySet()) != null) {
                Iterator<T> it = setEntrySet.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("name", entry.getKey());
                    jSONObject.put("impl", entry.getValue().getClass().getName());
                    jSONArray.put(jSONObject);
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("list", jSONArray);
            callback.onComplete(jSONObject2);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        callback.onError(0, "bullet context empty");
    }
}
