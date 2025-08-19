package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.nearby.ImpressionData;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0bbm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C984150bbm {
    public static final C984160bbn LIZ(ImpressionData impressionData, int i) {
        Intrinsics.checkNotNullParameter(impressionData, "impressionData");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("upload_message_type", i);
        JSONObject jSONObject2 = new JSONObject();
        String lowerCase = impressionData.LIZ.name().toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        jSONObject2.put("impression_type", lowerCase);
        jSONObject2.put("object_type", impressionData.LIZIZ);
        jSONObject2.put("object_index", impressionData.LIZJ);
        jSONObject2.put("object_svr_data", impressionData.LIZLLL);
        jSONObject.put("data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        return new C984160bbn(jSONObject);
    }
}
