package X;

import android.os.Build;
import android.text.Html;
import android.text.SpannableString;
import android.text.Spanned;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05PS, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05PS {
    public static SpannableString LIZ(String str) {
        boolean z;
        Spanned spannedFromHtml;
        try {
            if (str.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                if (Build.VERSION.SDK_INT >= 24) {
                    spannedFromHtml = Html.fromHtml(str, 0);
                } else {
                    spannedFromHtml = Html.fromHtml(str);
                }
                Intrinsics.checkNotNull(spannedFromHtml);
                return new SpannableString(spannedFromHtml);
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pus.per3.ut.RichTextUtils$Companion", "getRichTextFromRawText", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
