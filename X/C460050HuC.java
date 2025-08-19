package X;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.regex.Matcher;

/* renamed from: X.0HuC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C460050HuC {
    public static SpannableString LIZ(int i, int i2, String str, String str2) {
        if (str2.contains(".")) {
            str2 = str2.replace(".", "\\.");
        }
        SpannableString spannableString = new SpannableString(str);
        try {
            try {
                Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(str2).matcher(spannableString);
                if (matcher.find()) {
                    int iStart = matcher.start();
                    int iEnd = matcher.end();
                    if (iStart >= i2) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(i), iStart, iEnd, 33);
                        return spannableString;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.uit1.hig1", "ghigligkwo", "java/lang/Exception", ProfileManager.VERSION);
            }
            return spannableString;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.rel.uit1.hig1", "ghigligkwo", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return spannableString;
        }
    }
}
