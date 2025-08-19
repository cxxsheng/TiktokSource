package X;

import com.GlobalProxyLancet;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13JP, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13JP {
    public static final Pattern LIZJ;
    public final String LIZ;
    public final Set<String> LIZIZ;

    static {
        Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\{\\{(.+?)\\}\\}");
        Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, "compile(...)");
        LIZJ = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile;
    }

    public C13JP(String template) {
        Intrinsics.checkNotNullParameter(template, "template");
        this.LIZ = template;
        HashSet hashSet = new HashSet();
        Matcher matcher = LIZJ.matcher(template);
        Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            if (strGroup != null) {
                hashSet.add(strGroup);
            }
        }
        this.LIZIZ = hashSet;
    }
}
