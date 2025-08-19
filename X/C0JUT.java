package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0JUT, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JUT extends C0JUS {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0JUT(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    public static void LIZ(HashMap map, JSONObject jSONObject) {
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "jsonObject.keys()");
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            Intrinsics.checkNotNullExpressionValue(key, "key");
            String strOptString = jSONObject.optString(key);
            Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(key)");
            map.put(key, strOptString);
        }
    }
}
