package X;

import com.GlobalProxyLancet;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.1Huw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2377231Huw {
    public static C2377031Huc LIZ(C2377101Huj c2377101Huj) {
        C2377031Huc c2377031HucLIZIZ = AbstractC2377081Huh.LIZIZ(AbstractC2377081Huh.LJII(c2377101Huj, "markup"), "markdown", new InterfaceC2377071Hug[0]);
        C2377001HuZ c2377001HuZLJIIIIZZ = C2377101Huj.LJIIIIZZ("bold", C2377101Huj.LJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(^|[^\\\\])(\\*\\*|__)(?:(?:\\r?\\n|\\r)(?!\\r?\\n|\\r)|.)+?\\2"), true, false, null, C2377101Huj.LIZ("inside", C2377101Huj.LJIIIIZZ("punctuation", C2377101Huj.LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^\\*\\*|^__|\\*\\*$|__$"))))));
        C2377001HuZ c2377001HuZLJIIIIZZ2 = C2377101Huj.LJIIIIZZ("italic", C2377101Huj.LJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(^|[^\\\\])([*_])(?:(?:\\r?\\n|\\r)(?!\\r?\\n|\\r)|.)+?\\2"), true, false, null, C2377101Huj.LIZ("inside", C2377101Huj.LJIIIIZZ("punctuation", C2377101Huj.LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^[*_]|[*_]$"))))));
        C2377001HuZ c2377001HuZLJIIIIZZ3 = C2377101Huj.LJIIIIZZ("url", C2377101Huj.LJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("!?\\[[^\\]]+\\](?:\\([^\\s)]+(?:[\\t ]+\"(?:\\\\.|[^\"\\\\])*\")?\\)| ?\\[[^\\]\\n]*\\])"), false, false, null, C2377101Huj.LIZ("inside", C2377101Huj.LJIIIIZZ("variable", C2377101Huj.LJII(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(!?\\[)[^\\]]+(?=\\]$)"))), C2377101Huj.LJIIIIZZ("string", C2377101Huj.LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\"(?:\\\\.|[^\"\\\\])*\"(?=\\)$)"))))));
        AbstractC2377081Huh.LJFF(c2377031HucLIZIZ, "prolog", C2377101Huj.LJIIIIZZ("blockquote", C2377101Huj.LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^>(?:[\\t ]*>)*", 8))), C2377101Huj.LJIIIIZZ("code", C2377101Huj.LJFF(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^(?: {4}|\\t).+", 8), false, false, "keyword"), C2377101Huj.LJFF(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("``.+?``|`[^`\\n]+`"), false, false, "keyword")), C2377101Huj.LJIIIIZZ(MiPushMessage.KEY_TITLE, C2377101Huj.LJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\w+.*(?:\\r?\\n|\\r)(?:==+|--+)"), false, false, "important", C2377101Huj.LIZ("inside", C2377101Huj.LJIIIIZZ("punctuation", C2377101Huj.LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("==+$|--+$"))))), C2377101Huj.LJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(^\\s*)#+.+", 8), true, false, "important", C2377101Huj.LIZ("inside", C2377101Huj.LJIIIIZZ("punctuation", C2377101Huj.LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^#+|#+$")))))), C2377101Huj.LJIIIIZZ("hr", C2377101Huj.LJFF(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(^\\s*)([*-])(?:[\\t ]*\\2){2,}(?=\\s*$)", 8), true, false, "punctuation")), C2377101Huj.LJIIIIZZ("list", C2377101Huj.LJFF(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(^\\s*)(?:[*+-]|\\d+\\.)(?=[\\t ].)", 8), true, false, "punctuation")), C2377101Huj.LJIIIIZZ("url-reference", C2377101Huj.LJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("!?\\[[^\\]]+\\]:[\\t ]+(?:\\S+|<(?:\\\\.|[^>\\\\])+>)(?:[\\t ]+(?:\"(?:\\\\.|[^\"\\\\])*\"|'(?:\\\\.|[^'\\\\])*'|\\((?:\\\\.|[^)\\\\])*\\)))?"), false, false, "url", C2377101Huj.LIZ("inside", C2377101Huj.LJIIIIZZ("variable", C2377101Huj.LJII(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^(!?\\[)[^\\]]+"))), C2377101Huj.LJIIIIZZ("string", C2377101Huj.LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(?:\"(?:\\\\.|[^\"\\\\])*\"|'(?:\\\\.|[^'\\\\])*'|\\((?:\\\\.|[^)\\\\])*\\))$"))), C2377101Huj.LJIIIIZZ("punctuation", C2377101Huj.LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^[\\[\\]!:]|[<>]")))))), c2377001HuZLJIIIIZZ, c2377001HuZLJIIIIZZ2, c2377001HuZLJIIIIZZ3);
        InterfaceC2377061Huf interfaceC2377061HufLIZJ = AbstractC2377081Huh.LIZJ(c2377001HuZLJIIIIZZ);
        if (interfaceC2377061HufLIZJ != null) {
            interfaceC2377061HufLIZJ.LIZ().add(c2377001HuZLJIIIIZZ3);
            interfaceC2377061HufLIZJ.LIZ().add(c2377001HuZLJIIIIZZ2);
        }
        InterfaceC2377061Huf interfaceC2377061HufLIZJ2 = AbstractC2377081Huh.LIZJ(c2377001HuZLJIIIIZZ2);
        if (interfaceC2377061HufLIZJ2 != null) {
            interfaceC2377061HufLIZJ2.LIZ().add(c2377001HuZLJIIIIZZ3);
            interfaceC2377061HufLIZJ2.LIZ().add(c2377001HuZLJIIIIZZ);
        }
        return c2377031HucLIZIZ;
    }
}
