package X;

import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18ca, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21365318ca {
    @JvmStatic
    public static C21364718cU LIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String title = jSONObject.optString(MiPushMessage.KEY_TITLE);
        String subTitle = jSONObject.optString("sub_title");
        int iOptInt = jSONObject.optInt("threshold");
        C21342218Xh c21342218XhLIZ = C21342218Xh.LIZ(jSONObject.optJSONObject("slide_guide_icon"));
        Intrinsics.checkNotNullExpressionValue(title, "title");
        Intrinsics.checkNotNullExpressionValue(subTitle, "subTitle");
        return new C21364718cU(title, subTitle, iOptInt, c21342218XhLIZ);
    }
}
