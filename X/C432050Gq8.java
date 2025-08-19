package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0Gq8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C432050Gq8 {
    public static final boolean LIZJ(String str) {
        if (str != null && str.length() > 0) {
            return true;
        }
        return false;
    }

    public static final boolean LIZIZ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        return Intrinsics.areEqual(uri.getQueryParameter("is_duet_sing"), ProfileManager.VERSION);
    }

    public static final boolean LIZ(Uri uri, String key, boolean z) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        String queryParameter = uri.getQueryParameter(key);
        if (queryParameter != null) {
            if (StringsKt__StringsJVMKt.equals("true", queryParameter, true) || Intrinsics.areEqual(ProfileManager.VERSION, queryParameter)) {
                return true;
            }
            return false;
        }
        return z;
    }
}
