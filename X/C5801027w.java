package X;

import android.net.Uri;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.027w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5801027w {
    public static final void LIZ(Uri.Builder builder, String key, String value) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Uri uriBuild = builder.build();
        builder.clearQuery();
        for (String str : uriBuild.getQueryParameterNames()) {
            if (!Intrinsics.areEqual(key, str)) {
                Iterator<String> it = uriBuild.getQueryParameters(str).iterator();
                while (it.hasNext()) {
                    builder.appendQueryParameter(str, it.next());
                }
            }
        }
        builder.appendQueryParameter(key, value);
    }
}
