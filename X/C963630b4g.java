package X;

import com.GlobalProxyLancet;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.timon.network.api.model.TMContentDetectionItemType;
import com.bytedance.timon.network.trans.detect.v2.detect.TransDetectInputItems;
import java.util.ArrayList;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0b4g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963630b4g {
    public static final Map<String, AbstractC1242490iKS> LIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("/monitor_browser/collect/batch", new AbstractC1242490iKS() { // from class: X.0iKR
        public final String LIZIZ = "/monitor_browser/collect/batch";

        @Override // X.AbstractC1242490iKS
        public final String LIZ() {
            return this.LIZIZ;
        }

        @Override // X.AbstractC1242490iKS
        public final ArrayList<TransDetectInputItems> LIZIZ(TransDetectInputItems transDetectInputItems) throws JSONException {
            ArrayList<TransDetectInputItems> arrayList = new ArrayList<>();
            String str = transDetectInputItems.LJFF;
            if (str != null && str.length() != 0) {
                JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(new JSONObject(str), "list");
                Intrinsics.checkExpressionValueIsNotNull(jSONArray, "bodyJS.getJSONArray(\"list\")");
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    Object obj = jSONArray.get(i);
                    if (obj != null) {
                        JSONObject jSONObject = (JSONObject) obj;
                        Object obj2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "common").get("bid");
                        if (obj2 != null) {
                            arrayList.add(new TransDetectInputItems(transDetectInputItems.LIZ, transDetectInputItems.LIZIZ, TMContentDetectionItemType.MONITORBROWSER, null, null, null, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("bid", obj2)), 56));
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                        }
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type org.json.JSONObject");
                    }
                }
                return arrayList;
            }
            return arrayList;
        }
    }));
}
