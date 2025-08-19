package X;

import android.net.Uri;

/* renamed from: X.0DA5, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DA5 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str, String str2) {
        if (str == null) {
            return null;
        }
        if (str2 == null) {
            return str;
        }
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        builderBuildUpon.appendQueryParameter("source_btm_token", str2);
        return builderBuildUpon.toString();
    }
}
