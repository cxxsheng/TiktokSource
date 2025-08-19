package X;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18JU, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18JU {
    public static final Uri LIZ(Uri uri) {
        Uri uriBuild = uri.buildUpon().appendQueryParameter("caller_is_syncadapter", "true").appendQueryParameter("account_name", "com.bytedance").appendQueryParameter("account_type", "LOCAL").build();
        Intrinsics.checkExpressionValueIsNotNull(uriBuild, "buildUpon().appendQueryP…YPE, accountType).build()");
        return uriBuild;
    }
}
