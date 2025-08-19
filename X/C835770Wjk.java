package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wjk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C835770Wjk {
    public static final boolean LIZ() {
        return !C0WPS.LIZ();
    }

    public static final String LIZIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (LIZ()) {
            String string = Uri.parse("sslocal://webcast_webview").buildUpon().appendQueryParameter("type", "fullscreen").appendQueryParameter("web_bg_color", "#FFFFFF").appendQueryParameter("url", str).build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        String string2 = Uri.parse("sslocal://webcast_webview").buildUpon().appendQueryParameter("type", "popup").appendQueryParameter("gravity", "right").appendQueryParameter("landscape_custom_width", ProfileManager.VERSION).appendQueryParameter("web_bg_color", "#FFFFFF").appendQueryParameter("url", str).build().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }
}
