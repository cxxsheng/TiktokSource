package X;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18JR, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18JR {
    public static final Uri LIZ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Uri uriBuild = uri.buildUpon().appendQueryParameter("caller_is_syncadapter", "true").appendQueryParameter("account_name", "com.bytedance").appendQueryParameter("account_type", "LOCAL").build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "buildUpon().appendQueryP…YPE, accountType).build()");
        return uriBuild;
    }
}
