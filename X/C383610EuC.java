package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EuC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C383610EuC {
    public static final C383610EuC LIZ = new C383610EuC();

    public static String LIZ(String str, FeedFontMode feedFontMode) {
        String string = Uri.parse(str).buildUpon().appendQueryParameter("enable_font_scale", ProfileManager.VERSION).appendQueryParameter("font_scale", String.valueOf(FeedFontMode.SCALE_115.getValue())).appendQueryParameter("native_font_scale", String.valueOf(feedFontMode.getValue())).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
