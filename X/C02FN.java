package X;

import android.net.Uri;
import android.text.TextUtils;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.02FN, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02FN {
    public static String LIZ(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkExpressionValueIsNotNull(itKeys, "it.keys()");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objOpt = jSONObject.opt(next);
                if (objOpt != null) {
                    builderBuildUpon.appendQueryParameter(next, objOpt.toString());
                }
            }
        }
        return builderBuildUpon.build().toString();
    }
}
