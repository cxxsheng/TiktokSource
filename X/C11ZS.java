package X;

import android.net.Uri;
import android.text.TextUtils;

/* renamed from: X.11ZS, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11ZS {
    public static boolean LIZ(Uri uri) {
        if (uri == null) {
            return false;
        }
        C11PA c11pa = (C11PA) C19565611Zz.LIZ(C11PA.class);
        String scheme = uri.getScheme();
        if (TextUtils.isEmpty(scheme)) {
            return false;
        }
        if (c11pa != null && c11pa.getTTDownloaderAdSettings().optInt("market_url_opt", 1) == 0) {
            return "market".equals(scheme);
        }
        if (!"market".equalsIgnoreCase(scheme) && !"appmarket".equalsIgnoreCase(scheme) && !"oppomarket".equalsIgnoreCase(scheme) && !"opos".equalsIgnoreCase(scheme) && !"mimarket".equalsIgnoreCase(scheme) && !"vivomarket".equalsIgnoreCase(scheme) && !"gomarket".equalsIgnoreCase(scheme) && !"mstore".equalsIgnoreCase(scheme) && !"samsungapps".equalsIgnoreCase(scheme) && !"honormarket".equalsIgnoreCase(scheme)) {
            return false;
        }
        return true;
    }
}
