package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.order.IBuyNowQuery;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0DhR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C350220DhR implements IBuyNowQuery {
    public final Map<String, String> a;
    public final JSONObject b;
    public String c = null;
    public C350400Dhj d;

    @Override // com.bytedance.android.ec.model.order.IBuyNowQuery
    public final Map<String, String> getAllQueryParams() {
        return this.a;
    }

    @Override // com.bytedance.android.ec.model.order.IBuyNowQuery
    public final InterfaceC337280D3z getCacheKey() {
        return this.d;
    }

    @Override // com.bytedance.android.ec.model.order.IBuyNowQuery
    public final String getMegaObjectJsonString() {
        JSONObject jSONObject = this.b;
        if (jSONObject != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        return null;
    }

    public final void removeParam(String str) {
        Map<String, String> map = this.a;
        if (map != null) {
            map.remove("pass_through");
        }
    }

    @Override // com.bytedance.android.ec.model.order.IBuyNowQuery
    public final String getQueryParam(String queryName) {
        Intrinsics.checkNotNullParameter(queryName, "queryName");
        Map<String, String> map = this.a;
        if (map != null) {
            return map.get(queryName);
        }
        return null;
    }

    public C350220DhR(Map map, JSONObject jSONObject) {
        this.a = map;
        this.b = jSONObject;
    }

    @Override // com.bytedance.android.ec.model.order.IBuyNowQuery
    public final void replaceOrAppendParam(String str, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Map<String, String> map = this.a;
        if (map != null) {
            map.put("pass_through", value);
        }
    }
}
