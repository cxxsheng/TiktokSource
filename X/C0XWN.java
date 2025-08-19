package X;

import android.text.SpannableString;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0XWN, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XWN {
    public static SpannableString LIZ(SpannableString spannableString, int i, int i2) {
        int i3;
        boolean zMatches;
        String string = spannableString.subSequence(i - i2, i).toString();
        if (TextUtils.isEmpty(string)) {
            i3 = 0;
        } else {
            i3 = 0;
            for (char c : string.toCharArray()) {
                try {
                    zMatches = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[一-龥]").matcher(String.valueOf(c)).matches();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.cha86", "chcha7cn", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    zMatches = false;
                }
                if (zMatches) {
                    i3++;
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append((Object) spannableString.subSequence(0, i - ((i2 + i2) - i3)));
        sb.append("...");
        return new SpannableString(StringBuilderCache.release(sb));
    }
}
