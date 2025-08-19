package X;

import android.net.Uri;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0284, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0284 {
    public static final Uri LIZ(Uri uri, String value) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str : queryParameterNames) {
            if (!Intrinsics.areEqual(str, "url")) {
                builderClearQuery.appendQueryParameter(str, uri.getQueryParameter(str));
            }
        }
        builderClearQuery.appendQueryParameter("url", value);
        Uri uriBuild = builderClearQuery.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }
}
