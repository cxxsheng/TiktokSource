package X;

import com.GlobalProxyLancet;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.timon.network.api.model.TMContentDetectionItem;
import com.bytedance.timon.network.api.model.TMContentDetectionItemType;
import java.util.ArrayList;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0b4h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963640b4h {
    public static final Map<String, AbstractC1242470iKQ> LIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("/monitor_browser/collect/batch", new AbstractC1242470iKQ() { // from class: X.0iKP
        public final String LIZIZ = "/monitor_browser/collect/batch";

        @Override // X.AbstractC1242470iKQ
        public final String LIZ() {
            return this.LIZIZ;
        }

        @Override // X.AbstractC1242470iKQ
        public final ArrayList<TMContentDetectionItem> LIZIZ(C1242280iK7 c1242280iK7) throws JSONException {
            ArrayList<TMContentDetectionItem> arrayList = new ArrayList<>();
            Function0<String> function0 = c1242280iK7.LJII;
            if (function0 != null) {
                String strInvoke = function0.invoke();
                if (strInvoke != null && strInvoke.length() != 0) {
                    JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(new JSONObject(strInvoke), "list");
                    Intrinsics.checkExpressionValueIsNotNull(jSONArray, "bodyJS.getJSONArray(\"list\")");
                    C1242280iK7 c1242280iK72 = new C1242280iK7(c1242280iK7.LIZJ, c1242280iK7.LIZLLL, null, 16371);
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        Object obj = jSONArray.get(i);
                        if (obj != null) {
                            JSONObject jSONObject = (JSONObject) obj;
                            Object obj2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "common").get("bid");
                            if (obj2 != null) {
                                arrayList.add(new TMContentDetectionItem(c1242280iK72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("bid", obj2)), TMContentDetectionItemType.MONITORBROWSER));
                            } else {
                                throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                            }
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type org.json.JSONObject");
                        }
                    }
                    return arrayList;
                }
            }
            return arrayList;
        }
    }));
}
