package X;

import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GZu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C421990GZu {
    public static final Uri LIZIZ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        if (TextUtils.isEmpty(uri.getScheme())) {
            Uri uriFromFile = Uri.fromFile(new File(uri.toString()));
            Intrinsics.checkNotNull(uriFromFile);
            return uriFromFile;
        }
        return uri;
    }

    public static final String LIZ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        if (!TextUtils.isEmpty(uri.getScheme()) && !Intrinsics.areEqual("file", uri.getScheme())) {
            String string = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        String path = uri.getPath();
        if (path == null) {
            String string2 = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            return string2;
        }
        return path;
    }
}
