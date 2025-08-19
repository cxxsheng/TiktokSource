package X;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;

/* renamed from: X.0qJQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1549370qJQ {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Uri uri, Bundle bundle) {
        if (uri != null && uri.isHierarchical() && uri.getQueryParameter("webview_progress_bar") != null) {
            return TextUtils.equals(uri.getQueryParameter("webview_progress_bar"), ProfileManager.VERSION);
        }
        if (bundle == null) {
            return false;
        }
        return bundle.getBoolean("webview_progress_bar", false);
    }
}
