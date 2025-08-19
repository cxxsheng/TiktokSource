package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory;
import com.ss.android.mannor_data.model.AdData;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18yi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21502518yi extends AbstractC21494718xS {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "mannor.sendMannorEvent";
    }

    @Override // X.AbstractC21494718xS, X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) throws JSONException {
        C21505818zF c21505818zF;
        Object creativeId;
        AdData adData;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        MannorContextProviderFactory mannorContextProviderFactory = this.LIZ;
        if (mannorContextProviderFactory == null) {
            c21505818zF = null;
        } else {
            c21505818zF = (C21505818zF) mannorContextProviderFactory.LIZIZ(C21505818zF.class);
        }
        String strLJ = C21502818yl.LJ(component, c21505818zF);
        String viewTag = params.optString("eventAreaKey");
        String life = params.optString("eventNameKey");
        JSONObject jSONObjectOptJSONObject = params.optJSONObject("extraData");
        if (strLJ != null && strLJ.length() != 0 && viewTag != null && viewTag.length() != 0 && life != null && life.length() != 0) {
            C21504918z6.LIZLLL("Spider_Mannor_SDK_Info", Intrinsics.stringPlus("mannor.sendMannorEvent, ", params));
            Intrinsics.checkNotNullExpressionValue(viewTag, "viewTag");
            Intrinsics.checkNotNullExpressionValue(life, "life");
            C21502818yl.LJI(c21505818zF, MapsKt__MapsKt.mapOf(TuplesKt.to("key_type", strLJ), TuplesKt.to("key_view", viewTag), TuplesKt.to("key_life", life), TuplesKt.to("key_extra", jSONObjectOptJSONObject)));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", 1);
            iReturn.onSuccess(jSONObject);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Get config error, type=");
        sb.append((Object) strLJ);
        sb.append(", viewtag=");
        sb.append((Object) viewTag);
        sb.append(", lifecycle=");
        sb.append((Object) life);
        sb.append(", cid=");
        if (c21505818zF == null || (adData = c21505818zF.LIZIZ) == null || (creativeId = adData.getCreativeId()) == null) {
            creativeId = "";
        }
        sb.append(creativeId);
        sb.append(", error=\"params empty\"");
        String strRelease = StringBuilderCache.release(sb);
        C21504918z6.LIZIZ("Spider_Mannor_SDK_JSB_Send", strRelease);
        iReturn.onFailed(0, strRelease);
    }
}
