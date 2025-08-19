package X;

import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.lynx.utils.GZipEncodeUtils;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import java.nio.charset.Charset;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.0HOc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C444430HOc {
    public static final Pattern LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(\"video_model\":.*?(\",(?=\")))");
    public static final Pattern LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(\"template_data\":.*?(\",(?=\")))");

    public static String LIZIZ(String str) {
        String strLIZ = LIZ(str);
        if (strLIZ != null) {
            Charset charset = Charsets.UTF_8;
            byte[] bytes = strLIZ.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            byte[] bArrEncode = Base64.encode(GZipEncodeUtils.compress(bytes), 2);
            Intrinsics.checkNotNullExpressionValue(bArrEncode, "encode(GZipEncodeUtils.c…Array()), Base64.NO_WRAP)");
            return new String(bArrEncode, charset);
        }
        return null;
    }

    public static String LIZ(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return str;
        }
        try {
            Matcher matcher = LIZ.matcher(str);
            if (matcher.find()) {
                String strReplaceAll = matcher.replaceAll("\"video_model\":\"\",");
                Intrinsics.checkNotNullExpressionValue(strReplaceAll, "videoModelMatcher.replac…(\"\\\"video_model\\\":\\\"\\\",\")");
                str = strReplaceAll;
            }
            Matcher matcher2 = LIZIZ.matcher(str);
            if (matcher2.find()) {
                String strReplaceAll2 = matcher2.replaceAll("\"template_data\":\"\",");
                Intrinsics.checkNotNullExpressionValue(strReplaceAll2, "templateDataMatcher.repl…\\\"template_data\\\":\\\"\\\",\")");
                return strReplaceAll2;
            }
            return str;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.ut.AdJsonSlimUtils", "slimAdJson", "java/lang/Exception", ProfileManager.VERSION);
            RewardLogUtils.aLogError("slimAdJson error", e);
            return str;
        }
    }
}
