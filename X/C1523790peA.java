package X;

import com.bytedance.ies.argus.api.params.LoaderName;
import com.bytedance.ies.argus.bean.ArgusVerifyAction;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0peA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1523790peA extends AbstractC1523970peS<C1522580pcD> {
    public final String LIZIZ;
    public final Map<String, String> LIZJ;
    public final String LIZLLL;
    public final LoaderName LJ;

    @Override // com.bytedance.ies.argus.api.params.BaseAspectParams
    public final AbstractC1523690pe0 LJI() {
        return new C1522580pcD(MapsKt__MapsKt.emptyMap());
    }

    @Override // X.AbstractC1524090pee
    public final JSONObject LIZJ(ArgusVerifyAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        JSONObject jSONObject = new JSONObject();
        C03BY.LIZIZ("resource_url", this.LIZIZ, jSONObject);
        return jSONObject;
    }

    @Override // X.AbstractC1524090pee
    public final JSONObject LIZLLL(ArgusVerifyAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        JSONObject jSONObject = new JSONObject();
        C03BY.LIZIZ("resource_url", this.LIZIZ, jSONObject);
        C03BY.LIZIZ("loader_name", this.LJ, jSONObject);
        C03BY.LIZIZ("resource_type", this.LIZLLL, jSONObject);
        C03BY.LIZIZ("origin_headers", this.LIZJ.keySet().toString(), jSONObject);
        return jSONObject;
    }

    public C1523790peA(String url, Map<String, String> originHeaders, String resourceType, LoaderName loaderName) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(originHeaders, "originHeaders");
        Intrinsics.checkNotNullParameter(resourceType, "resourceType");
        Intrinsics.checkNotNullParameter(loaderName, "loaderName");
        this.LIZIZ = url;
        this.LIZJ = originHeaders;
        this.LIZLLL = resourceType;
        this.LJ = loaderName;
    }
}
