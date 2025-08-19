package X;

import android.net.Uri;
import android.text.TextUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WWc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C828710WWc {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        Uri uri = Uri.parse(str);
        Intrinsics.checkExpressionValueIsNotNull(uri, "uri");
        return Intrinsics.stringPlus(uri.getHost(), uri.getPath());
    }

    @JvmStatic
    public static final String LIZIZ(String str) {
        String strLIZJ = LIZJ(str);
        if (TextUtils.isEmpty(strLIZJ)) {
            return "";
        }
        Uri uri = Uri.parse(strLIZJ);
        Intrinsics.checkExpressionValueIsNotNull(uri, "Uri.parse(url)");
        String path = uri.getPath();
        if (path == null) {
            return "";
        }
        return path;
    }

    @JvmStatic
    public static final String LIZJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        Uri uri = Uri.parse(str);
        String queryParameter = uri.getQueryParameter("surl");
        if (!TextUtils.isEmpty(queryParameter)) {
            return queryParameter;
        }
        return uri.getQueryParameter("url");
    }
}
