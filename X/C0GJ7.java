package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageCheckResult;
import com.ss.android.ugc.aweme.aigc.model.AigcResourceExtraType;
import com.ss.android.vesdk.algorithm.VECommAlgoInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0GJ7, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GJ7 {
    public static final Object LIZ(VECommAlgoInfo vECommAlgoInfo) {
        Intrinsics.checkNotNullParameter(vECommAlgoInfo, "<this>");
        if (vECommAlgoInfo.infoType == VECommAlgoInfo.VECommonAlgoInfoType.COMM_INFO_TYPE_BOOL.ordinal()) {
            return Long.valueOf(vECommAlgoInfo.unionValue2.int64Value);
        }
        if (vECommAlgoInfo.infoType == VECommAlgoInfo.VECommonAlgoInfoType.COMM_INFO_TYPE_INT.ordinal()) {
            return Long.valueOf(vECommAlgoInfo.unionValue2.int64Value);
        }
        if (vECommAlgoInfo.infoType == VECommAlgoInfo.VECommonAlgoInfoType.COMM_INFO_TYPE_DOUBLE.ordinal()) {
            return Double.valueOf(vECommAlgoInfo.unionValue2.doubleValue);
        }
        if (vECommAlgoInfo.infoType == VECommAlgoInfo.VECommonAlgoInfoType.COMM_INFO_TYPE_STRING.ordinal()) {
            return vECommAlgoInfo.jsonString;
        }
        return null;
    }

    public static final String LIZIZ(AICreationLoraImageCheckResult aICreationLoraImageCheckResult, List<String> list, AICreationLoraImageCheckResult aICreationLoraImageCheckResult2) throws JSONException {
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Intrinsics.checkNotNullParameter(aICreationLoraImageCheckResult, "<this>");
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        AICreationLoraImageCheckResult.BBox bBox = aICreationLoraImageCheckResult.h;
        Integer numValueOf4 = null;
        if (bBox != null) {
            numValueOf = Integer.valueOf(bBox.a);
        } else {
            numValueOf = null;
        }
        jSONArray.put(numValueOf);
        AICreationLoraImageCheckResult.BBox bBox2 = aICreationLoraImageCheckResult.h;
        if (bBox2 != null) {
            numValueOf2 = Integer.valueOf(bBox2.b);
        } else {
            numValueOf2 = null;
        }
        jSONArray.put(numValueOf2);
        AICreationLoraImageCheckResult.BBox bBox3 = aICreationLoraImageCheckResult.h;
        if (bBox3 != null) {
            numValueOf3 = Integer.valueOf(bBox3.c);
        } else {
            numValueOf3 = null;
        }
        jSONArray.put(numValueOf3);
        AICreationLoraImageCheckResult.BBox bBox4 = aICreationLoraImageCheckResult.h;
        if (bBox4 != null) {
            numValueOf4 = Integer.valueOf(bBox4.d);
        }
        jSONArray.put(numValueOf4);
        jSONObject.put("bbox", jSONArray);
        boolean z = true;
        if (Intrinsics.areEqual(aICreationLoraImageCheckResult, aICreationLoraImageCheckResult2)) {
            jSONObject.put("is_main", true);
        }
        if (list == null || !list.contains(aICreationLoraImageCheckResult.d)) {
            z = false;
        }
        jSONObject.put("from_camera", z);
        jSONObject.put("gender", aICreationLoraImageCheckResult.e);
        jSONObject.put("predict_year_level", aICreationLoraImageCheckResult.f);
        jSONObject.put("ResourceType", AigcResourceExtraType.OriginalImage);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }
}
