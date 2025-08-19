package X;

import android.net.Uri;
import android.text.TextUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.022E, reason: invalid class name */
/* loaded from: classes.dex */
public final class C022E {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZ(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        Uri uri = Uri.parse(str);
        Uri uri2 = Uri.parse(str2);
        if (!Intrinsics.areEqual(uri.getScheme(), uri2.getScheme()) || !Intrinsics.areEqual(uri.getHost(), uri2.getHost()) || !Intrinsics.areEqual(uri.getPath(), uri2.getPath())) {
            return false;
        }
        return true;
    }
}
