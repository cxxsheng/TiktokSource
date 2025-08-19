package X;

import android.net.Uri;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0282, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0282 {
    public static String LIZ(String str, String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (str == null) {
            return "";
        }
        Uri uri = Uri.parse(str);
        Uri.Builder builderBuildUpon = Uri.parse(uri.getQueryParameter("url")).buildUpon();
        builderBuildUpon.appendQueryParameter(key, value);
        Uri uriBuild = builderBuildUpon.build();
        Intrinsics.checkNotNull(uri);
        String string = uriBuild.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str2 : queryParameterNames) {
            if (!Intrinsics.areEqual(str2, "url")) {
                builderClearQuery.appendQueryParameter(str2, uri.getQueryParameter(str2));
            }
        }
        builderClearQuery.appendQueryParameter("url", string);
        Uri uriBuild2 = builderClearQuery.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild2, "build(...)");
        String string2 = uriBuild2.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }
}
