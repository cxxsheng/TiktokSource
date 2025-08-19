package X;

import android.net.Uri;
import com.bytedance.android.ec.common.api.abilities.PDPRequired;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0D0e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C336290D0e {
    public static final PDPRequired LIZIZ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String queryParameter = uri.getQueryParameter("promotion_id");
        String str = "";
        if (queryParameter == null) {
            queryParameter = "";
        }
        JSONObject jSONObjectLJIJI = C337620D5h.LJIJI(uri.getQueryParameter("request_additions"));
        String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(uri.getQueryParameter("source_page"));
        if (strTakeIfNotEmpty != null || (jSONObjectLJIJI != null && (strTakeIfNotEmpty = jSONObjectLJIJI.optString("enter_from")) != null)) {
            str = strTakeIfNotEmpty;
        }
        return new PDPRequired(queryParameter, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x033d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.bytedance.android.ec.common.api.abilities.PDPOptional LIZ(android.net.Uri r74, boolean r75, boolean r76) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 839
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C336290D0e.LIZ(android.net.Uri, boolean, boolean):com.bytedance.android.ec.common.api.abilities.PDPOptional");
    }
}
