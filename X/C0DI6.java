package X;

import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0DI6, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DI6 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(PromotionProductStruct promotionProductStruct) {
        String logExtra;
        JSONObject jSONObjectOrNull;
        Intrinsics.checkNotNullParameter(promotionProductStruct, "<this>");
        PromotionProductExtraStruct extraInfo = promotionProductStruct.getExtraInfo();
        if (extraInfo != null && (logExtra = extraInfo.getLogExtra()) != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(logExtra)) != null) {
            return jSONObjectOrNull.optString("discount_activity_id");
        }
        return null;
    }

    public static String LIZIZ(PromotionProductStruct promotionProductStruct) {
        String logExtra;
        JSONObject jSONObjectOrNull;
        Intrinsics.checkNotNullParameter(promotionProductStruct, "<this>");
        PromotionProductExtraStruct extraInfo = promotionProductStruct.getExtraInfo();
        if (extraInfo != null && (logExtra = extraInfo.getLogExtra()) != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(logExtra)) != null) {
            return jSONObjectOrNull.optString("discount_activity_type");
        }
        return null;
    }
}
