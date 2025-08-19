package X;

import android.net.Uri;
import com.bytedance.android.annie.api.AnnieHelper;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0BIo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C290110BIo {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final Uri LIZ(String str, String str2) {
        if (str == null) {
            return null;
        }
        Uri.Builder builderBuildUpon = AnnieHelper.createLynxSchemeByUrl(str).buildUpon();
        if (str2 == null) {
            str2 = "";
        }
        return builderBuildUpon.appendQueryParameter("fallback_url", str2).build();
    }
}
