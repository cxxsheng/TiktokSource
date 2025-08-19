package X;

import android.net.Uri;
import android.text.TextUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.027o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5793027o {
    public static final Uri LIZ(Uri uri, String str) {
        if (TextUtils.isEmpty(str) || uri.getQueryParameterNames().contains("blur_tag")) {
            return uri;
        }
        Uri uriBuild = uri.buildUpon().appendQueryParameter("blur_tag", str).build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }
}
