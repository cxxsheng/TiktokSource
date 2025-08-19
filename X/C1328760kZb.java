package X;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kZb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1328760kZb {
    public static String LIZ(String str) {
        if (str != null && str.length() != 0) {
            return Uri.parse(str).buildUpon().appendQueryParameter("bundle_webview_background", "ffffff").build().toString();
        }
        return str;
    }

    public static String LIZIZ(String str, String commerceEnterFrom, String str2) {
        Intrinsics.checkNotNullParameter(commerceEnterFrom, "commerceEnterFrom");
        if (str != null && str.length() != 0) {
            return Uri.parse(str).buildUpon().appendQueryParameter("commerce_enter_from", commerceEnterFrom).appendQueryParameter("challenge_id", str2).build().toString();
        }
        return str;
    }
}
