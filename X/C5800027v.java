package X;

import android.net.Uri;
import android.text.TextUtils;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.027v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5800027v {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String url, String str, String str2) {
        Intrinsics.checkNotNullParameter(url, "url");
        Uri uri = Uri.parse(url);
        Intrinsics.checkNotNull(uri);
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (str2 != null) {
            Uri.Builder builderBuildUpon = uri.buildUpon();
            if (TextUtils.isEmpty(uri.getQueryParameter(str))) {
                builderBuildUpon.appendQueryParameter(str, str2);
            } else {
                builderBuildUpon.clearQuery();
                for (String str3 : uri.getQueryParameterNames()) {
                    if (!Intrinsics.areEqual(str3, str)) {
                        Iterator<String> it = uri.getQueryParameters(str3).iterator();
                        while (it.hasNext()) {
                            builderBuildUpon.appendQueryParameter(str3, it.next());
                        }
                    } else {
                        builderBuildUpon.appendQueryParameter(str3, str2);
                    }
                }
            }
            uri = builderBuildUpon.build();
        }
        return String.valueOf(uri);
    }
}
