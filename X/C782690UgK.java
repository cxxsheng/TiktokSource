package X;

import android.net.Uri;
import android.text.TextUtils;

/* renamed from: X.0UgK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C782690UgK {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str, String str2) {
        Uri uri;
        String str3 = "";
        if (!TextUtils.isEmpty(str2) && (uri = Uri.parse(str2)) != null) {
            String queryParameter = uri.getQueryParameter("sec_uid");
            if (queryParameter != null) {
                str3 = queryParameter;
            }
            if (!TextUtils.isEmpty(str3)) {
                C1271880j5r.LIZIZ().LJI(str, str3);
            }
        }
        return str3;
    }
}
