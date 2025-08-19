package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0gIW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1164410gIW {
    public static final String LIZ(C1166810gMO c1166810gMO, String str) {
        String str2;
        String strOptString;
        if (c1166810gMO != null) {
            str2 = c1166810gMO.LJIJ;
        } else {
            str2 = null;
        }
        if (Intrinsics.areEqual(str2, "from_lynx_update")) {
            JSONObject jSONObject = c1166810gMO.LJIJI;
            if (jSONObject == null || (strOptString = jSONObject.optString("trending_words_from")) == null) {
                strOptString = "";
            }
            if (StringExtKt.isNotNullOrEmpty(strOptString)) {
                return strOptString;
            }
        } else if (Intrinsics.areEqual(str2, "from_native_update") && StringExtKt.isNotNullOrEmpty(str) && TextUtils.equals(str, c1166810gMO.LIZ)) {
            return "search_bar_outer";
        }
        return "";
    }
}
