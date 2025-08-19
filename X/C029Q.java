package X;

import android.net.Uri;
import android.text.TextUtils;

/* renamed from: X.029Q, reason: invalid class name */
/* loaded from: classes.dex */
public final class C029Q {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Uri.Builder builder, Uri uri, String str, String str2) {
        if (TextUtils.isEmpty(uri.getQueryParameter(str)) && !TextUtils.isEmpty(str2)) {
            builder.appendQueryParameter(str, str2);
        }
    }
}
