package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.028H, reason: invalid class name */
/* loaded from: classes.dex */
public final class C028H {
    public static String LIZ(String schema, boolean z) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Uri uri = Uri.parse(schema);
        String queryParameter = uri.getQueryParameter("url");
        if (queryParameter == null) {
            queryParameter = "";
        }
        if (TextUtils.isEmpty(queryParameter)) {
            return "";
        }
        Uri uri2 = Uri.parse(queryParameter);
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(uri.buildUpon().clearQuery());
            sb.append('-');
            sb.append(uri2.buildUpon().clearQuery());
            return StringBuilderCache.release(sb);
        }
        String string = uri2.buildUpon().clearQuery().toString();
        Intrinsics.checkNotNull(string);
        return string;
    }
}
