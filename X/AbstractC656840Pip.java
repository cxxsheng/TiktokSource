package X;

import com.GlobalProxyLancet;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pip, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC656840Pip {
    public static final Charset LIZ;
    public static final Pattern LIZIZ;
    public static final Pattern LIZJ;
    public static final Pattern LIZLLL;
    public static final Pattern LJ;

    public abstract C656850Piq LIZ(InputStream inputStream);

    static {
        Charset charsetForName = Charset.forName("utf-8");
        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
        LIZ = charsetForName;
        Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\[\\d+,\\d+\\]");
        Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, "compile(...)");
        LIZIZ = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile;
        Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\<\\d+,\\d+,\\d+\\>");
        Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile2, "compile(...)");
        LIZJ = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile2;
        Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(\\[\\d+:\\d+.\\d+\\])+");
        Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile3, "compile(...)");
        LIZLLL = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile3;
        Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\[\\d+:\\d+.\\d+\\]");
        Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile4, "compile(...)");
        LJ = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile4;
    }
}
