package X;

import android.net.Uri;

/* renamed from: X.11vP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19698411vP {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Uri.Builder builder, String str, String str2) {
        if (str2 != null && str2.length() > 0) {
            builder.appendQueryParameter(str, str2);
        }
    }
}
