package X;

import com.ss.android.ecom.pigeon.conv.dto.LinkInfo;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ee1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1100860ee1 {
    public static LinkInfo LIZ(JSONObject jSONObject) {
        String token = jSONObject.optString("token");
        boolean zOptBoolean = jSONObject.optBoolean("isFusionUser", false);
        boolean zOptBoolean2 = jSONObject.optBoolean("isImChainUser", false);
        String pigeonSign = jSONObject.optString("pigeon_sign", "");
        Intrinsics.checkNotNullExpressionValue(token, "token");
        Boolean boolValueOf = Boolean.valueOf(zOptBoolean);
        Boolean boolValueOf2 = Boolean.valueOf(zOptBoolean2);
        Intrinsics.checkNotNullExpressionValue(pigeonSign, "pigeonSign");
        return new LinkInfo(token, boolValueOf, boolValueOf2, pigeonSign);
    }
}
