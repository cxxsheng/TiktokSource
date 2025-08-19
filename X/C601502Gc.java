package X;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.02Gc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C601502Gc {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str) {
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            if (!StringsKt__StringsJVMKt.startsWith$default(str, "/", false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('/');
                sb.append(str);
                return StringBuilderCache.release(sb);
            }
            return str;
        }
        return "";
    }

    public static Uri LIZIZ(Uri uri, String queryParameterName, String queryParameterValue) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(queryParameterName, "queryParameterName");
        Intrinsics.checkNotNullParameter(queryParameterValue, "queryParameterValue");
        if (!uri.isHierarchical()) {
            return uri;
        }
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        Intrinsics.checkNotNullExpressionValue(builderClearQuery, "this.buildUpon().clearQuery()");
        for (String str : uri.getQueryParameterNames()) {
            if (!Intrinsics.areEqual(str, queryParameterName)) {
                Iterator<String> it = uri.getQueryParameters(str).iterator();
                while (it.hasNext()) {
                    builderClearQuery.appendQueryParameter(str, it.next());
                }
            } else {
                builderClearQuery.appendQueryParameter(queryParameterName, queryParameterValue);
            }
        }
        Uri uriBuild = builderClearQuery.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "builder.build()");
        return uriBuild;
    }
}
