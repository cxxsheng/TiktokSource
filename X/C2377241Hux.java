package X;

import com.GlobalProxyLancet;

/* renamed from: X.1Hux, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2377241Hux {
    public static C2377031Huc LIZ(C2377101Huj c2377101Huj) {
        C2377031Huc c2377031HucLIZ = AbstractC2377081Huh.LIZ(AbstractC2377081Huh.LJII(c2377101Huj, "java"), "scala", new InterfaceC2377091Hui() { // from class: X.1Hv4
            @Override // X.InterfaceC2377091Hui
            public final boolean LIZ(InterfaceC2377071Hug interfaceC2377071Hug) {
                String strName = interfaceC2377071Hug.name();
                if (!"class-name".equals(strName) && !"function".equals(strName)) {
                    return true;
                }
                return false;
            }
        }, C2377101Huj.LJIIIIZZ("keyword", C2377101Huj.LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("<-|=>|\\b(?:abstract|case|catch|class|def|do|else|extends|final|finally|for|forSome|if|implicit|import|lazy|match|new|null|object|override|package|private|protected|return|sealed|self|super|this|throw|trait|try|type|val|var|while|with|yield)\\b"))), C2377101Huj.LJIIIIZZ("string", C2377101Huj.LJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\"\"\"[\\s\\S]*?\"\"\""), false), C2377101Huj.LJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(\"|')(?:\\\\.|(?!\\1)[^\\\\\\r\\n])*\\1"), false)), C2377101Huj.LJIIIIZZ("number", C2377101Huj.LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\b0x[\\da-f]*\\.?[\\da-f]+|(?:\\b\\d+\\.?\\d*|\\B\\.\\d+)(?:e\\d+)?[dfl]?", 2))));
        c2377031HucLIZ.LIZIZ.add(C2377101Huj.LJIIIIZZ("symbol", C2377101Huj.LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("'[^\\d\\s\\\\]\\w*"))));
        AbstractC2377081Huh.LJFF(c2377031HucLIZ, "number", C2377101Huj.LJIIIIZZ("builtin", C2377101Huj.LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\b(?:String|Int|Long|Short|Byte|Boolean|Double|Float|Char|Any|AnyRef|AnyVal|Unit|Nothing)\\b"))));
        return c2377031HucLIZ;
    }
}
