package X;

import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.13Cw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public abstract class AbstractC20015113Cw<T> extends AbstractC20015013Cv {
    public abstract InterfaceC1796760wkR<T> LIZIZ();

    @Override // X.AbstractC20015013Cv, com.bytedance.pitaya.api.feature.PTYCustomSchemaFunction
    public final Object invoke(JSONObject jSONObject, JSONArray jSONArray, JSONObject jSONObject2) {
        String strOptString;
        String string;
        super.invoke(jSONObject, jSONArray, jSONObject2);
        if (jSONObject2 != null && (strOptString = jSONObject2.optString("group_by")) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (jSONArray != null) {
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject3 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                    Intrinsics.checkNotNullExpressionValue(jSONObject3, "getJSONObject(...)");
                    Object objOpt = jSONObject3.opt(strOptString);
                    if (objOpt == null || (string = objOpt.toString()) == null) {
                        string = "";
                    }
                    T tLIZ = LIZIZ().LIZ(jSONObject3, jSONObject2);
                    if (tLIZ != null) {
                        Object arrayList = linkedHashMap.get(string);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            linkedHashMap.put(string, arrayList);
                        }
                        ((List) arrayList).add(tLIZ);
                    }
                }
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap.size()));
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                linkedHashMap2.put(entry.getKey(), LIZIZ().LIZIZ((List) entry.getValue()));
            }
            return new JSONObject(linkedHashMap2);
        }
        ECLogService eCLogService = ECLogService.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ecom_feature_infra_");
        sb.append(LIZ());
        ILogger.DefaultImpls.e$default(eCLogService.tag(StringBuilderCache.release(sb)), "groupBy is null!!", null, 2, null);
        return null;
    }
}
