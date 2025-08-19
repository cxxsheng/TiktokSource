package X;

import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ksU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1340470ksU {
    public static final boolean LIZ(Effect effect) {
        String strOptString;
        JSONObject jSONObjectLJJIIJZLJL;
        String strOptString2;
        if (effect == null) {
            return false;
        }
        JSONObject jSONObjectLJJIIJZLJL2 = CommonUtilsKt.LJJIIJZLJL(effect.getSdkExtra());
        String str = "";
        if (jSONObjectLJJIIJZLJL2 == null || (strOptString = jSONObjectLJJIIJZLJL2.optString("AIType")) == null) {
            strOptString = "";
        }
        if (!Intrinsics.areEqual(strOptString, "lora_ai") && !Intrinsics.areEqual(strOptString, "lora_ai_ugc")) {
            String extra = effect.getExtra();
            if (extra != null && (jSONObjectLJJIIJZLJL = CommonUtilsKt.LJJIIJZLJL(extra)) != null && (strOptString2 = jSONObjectLJJIIJZLJL.optString("aigc_type")) != null) {
                str = strOptString2;
            }
            if (!Intrinsics.areEqual(str, "lora_ai") && !Intrinsics.areEqual(str, "lora_ai_ugc")) {
                return false;
            }
        }
        return true;
    }
}
