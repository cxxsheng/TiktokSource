package X;

import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentLogParams;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.15Rz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20564015Rz {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String paramKey, CommentParams commentParams) {
        CommentLogParams logParams;
        String entranceInfo;
        JSONObject jSONObjectOrNull;
        String strOptString;
        Intrinsics.checkNotNullParameter(paramKey, "paramKey");
        if (commentParams == null || (logParams = commentParams.getLogParams()) == null || (entranceInfo = logParams.getEntranceInfo()) == null || (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(entranceInfo)) == null || (strOptString = jSONObjectOrNull.optString(paramKey, "")) == null) {
            return "";
        }
        return strOptString;
    }
}
