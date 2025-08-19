package X;

import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.13Cx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public abstract class AbstractC20015213Cx<T> extends AbstractC20015013Cv {
    public abstract InterfaceC1796760wkR<T> LIZIZ();

    @Override // X.AbstractC20015013Cv, com.bytedance.pitaya.api.feature.PTYCustomSchemaFunction
    public final Object invoke(JSONObject jSONObject, JSONArray jSONArray, JSONObject jSONObject2) {
        super.invoke(jSONObject, jSONArray, jSONObject2);
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject3 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                Intrinsics.checkNotNullExpressionValue(jSONObject3, "getJSONObject(...)");
                T tLIZ = LIZIZ().LIZ(jSONObject3, jSONObject2);
                if (tLIZ != null) {
                    arrayList.add(tLIZ);
                }
            }
        }
        return LIZIZ().LIZIZ(arrayList);
    }
}
