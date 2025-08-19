package X;

import com.bytedance.ies.argus.base.ArgusEnv;
import com.bytedance.ies.argus.repository.BaseConfigProvider;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

/* renamed from: X.0pf9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1524400pf9 extends BaseConfigProvider<C1524160pel> {
    public C1524160pel LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1524400pf9(CoroutineScope scope) {
        super(scope);
        Intrinsics.checkNotNullParameter(scope, "scope");
    }

    @Override // com.bytedance.ies.argus.repository.BaseConfigProvider
    public final C1524160pel LIZ(JSONObject data, C1524410pfA info) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(info, "info");
        Lazy<ArgusEnv> lazy = ArgusEnv.LIZLLL;
        C1523800peB.LIZ().getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JSONObject jSONObjectOptJSONObject = data.optJSONObject("conf");
        if (jSONObjectOptJSONObject != null) {
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("host");
            C1524390pf8 c1524390pf8LIZ = C435310GvO.LIZ("host", jSONObjectOptJSONObject2, null);
            if (c1524390pf8LIZ != null) {
                linkedHashMap.put("host", c1524390pf8LIZ);
            }
            Iterator<String> cIdKeys = jSONObjectOptJSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(cIdKeys, "cIdKeys");
            while (cIdKeys.hasNext()) {
                String cId = cIdKeys.next();
                if (!Intrinsics.areEqual(cId, "host")) {
                    Intrinsics.checkNotNullExpressionValue(cId, "cId");
                    C1524390pf8 c1524390pf8LIZ2 = C435310GvO.LIZ(cId, jSONObjectOptJSONObject.optJSONObject(cId), jSONObjectOptJSONObject2);
                    if (c1524390pf8LIZ2 != null) {
                        linkedHashMap.put(cId, c1524390pf8LIZ2);
                    }
                }
            }
            this.LIZLLL = new C1524160pel(MapsKt__MapsKt.toMap(linkedHashMap), info.LIZLLL, info.LJ);
        }
        return this.LIZLLL;
    }
}
