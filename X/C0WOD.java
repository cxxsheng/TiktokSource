package X;

import android.net.Uri;
import android.text.TextUtils;
import kotlin.jvm.JvmStatic;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0WOD, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WOD {
    @JvmStatic
    public static String LIZ(String str) {
        if (!C1155470g46.LJIIIZ(str)) {
            if (!TextUtils.isEmpty(str)) {
                Uri uri = Uri.parse(str);
                String queryParameter = uri.getQueryParameter("url");
                if (queryParameter == null || StringsKt__StringsKt.isBlank(queryParameter) || !C1155470g46.LJIIIZ(queryParameter)) {
                    return uri.getQueryParameter("surl");
                }
                return queryParameter;
            }
            return null;
        }
        return str;
    }
}
