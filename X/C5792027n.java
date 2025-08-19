package X;

import android.net.Uri;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.027n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5792027n {
    public static final Uri LIZ(Uri uri, String key, String value) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        for (String str : queryParameterNames) {
            if (!Intrinsics.areEqual(str, key)) {
                builderClearQuery.appendQueryParameter(str, uri.getQueryParameter(str));
            }
        }
        Uri uriBuild = builderClearQuery.appendQueryParameter(key, value).build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }
}
