package X;

import com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qlw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1567050qlw extends AbstractC21494718xS {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "mannor.sendThirdTrack";
    }

    @Override // X.AbstractC21494718xS, X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) throws JSONException {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        super.LIZIZ(component, params, iReturn);
        String creativeId = params.optString("creative_id");
        String strOptString = params.optString("ad_id");
        String strOptString2 = params.optString("log_extra");
        String strOptString3 = params.optString("group_id");
        int i = 0;
        if (creativeId != null && creativeId.length() != 0) {
            if (strOptString2 != null && strOptString2.length() != 0) {
                JSONArray jSONArrayOptJSONArray = params.optJSONArray("track_url_list");
                InterfaceC1567060qlx interfaceC1567060qlx = null;
                if (jSONArrayOptJSONArray == null) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList();
                    int length = jSONArrayOptJSONArray.length();
                    while (i < length) {
                        int i2 = i + 1;
                        if (jSONArrayOptJSONArray.get(i) instanceof String) {
                            Object obj = jSONArrayOptJSONArray.get(i);
                            if (obj != null) {
                                arrayList.add(obj);
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                            }
                        }
                        i = i2;
                    }
                }
                String trackLabel = params.optString("track_label");
                MannorContextProviderFactory mannorContextProviderFactory = this.LIZ;
                if (mannorContextProviderFactory != null) {
                    interfaceC1567060qlx = (InterfaceC1567060qlx) mannorContextProviderFactory.LIZIZ(InterfaceC1567060qlx.class);
                }
                if (interfaceC1567060qlx != null) {
                    Intrinsics.checkNotNullExpressionValue(trackLabel, "trackLabel");
                    Intrinsics.checkNotNullExpressionValue(creativeId, "creativeId");
                    interfaceC1567060qlx.LIZ(trackLabel, arrayList, StringsKt__StringNumberConversionsKt.toLongOrNull(creativeId), strOptString2, iReturn);
                    return;
                } else {
                    Intrinsics.checkNotNullExpressionValue(trackLabel, "trackLabel");
                    Intrinsics.checkNotNullExpressionValue(creativeId, "creativeId");
                    C21502618yj.LIZJ(trackLabel, arrayList, StringsKt__StringNumberConversionsKt.toLongOrNull(creativeId), strOptString2, strOptString3, strOptString);
                    return;
                }
            }
            iReturn.onFailed(0, "log_extra is null");
            return;
        }
        iReturn.onFailed(0, "creative_id is null");
    }
}
