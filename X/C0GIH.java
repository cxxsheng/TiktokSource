package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.aigc.model.AigcResourceExtraType;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0GIH, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GIH {
    public static String LIZ(C0GII c0gii, AigcResourceExtraType resourceType, String str, String str2, int[] iArr) throws JSONException {
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(resourceType, "resourceType");
        if (iArr == null) {
            iArr = C540660L2f.LIZLLL(c0gii.getPath());
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("ResourceType", resourceType.getValue());
        if (resourceType == AigcResourceExtraType.OriginalImage) {
            str3 = "ResourceImageInfo";
        } else {
            str3 = "ReferenceImageInfo";
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("faceCount", c0gii.getFaceCount());
        jSONObject2.putOpt("pet_count", c0gii.getPetCount());
        jSONObject2.putOpt("face_count", c0gii.getFaceCount());
        jSONObject2.putOpt("age", c0gii.getAge());
        Integer gender = c0gii.getGender();
        if (gender != null && gender.intValue() == 1) {
            str4 = "male";
        } else {
            Integer gender2 = c0gii.getGender();
            if (gender2 != null && gender2.intValue() == 2) {
                str4 = "female";
            } else {
                str4 = null;
            }
        }
        jSONObject2.putOpt("gender", str4);
        jSONObject2.putOpt("vlmInfo", str2);
        if (iArr != null) {
            jSONObject2.put("width", iArr[0]);
            jSONObject2.put("height", iArr[1]);
        }
        jSONObject.put(str3, jSONObject2);
        jSONObject.put("Shrink", str);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }
}
