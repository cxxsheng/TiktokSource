package X;

import com.GlobalProxyLancet;
import java.util.ArrayList;

/* renamed from: X.1Hut, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2377201Hut {
    public static C2377031Huc LIZ(C2377101Huj c2377101Huj) {
        C2377031Huc c2377031HucLIZ = AbstractC2377081Huh.LIZ(AbstractC2377081Huh.LJII(c2377101Huj, "clike"), "kotlin", new InterfaceC2377091Hui() { // from class: X.1Hv6
            @Override // X.InterfaceC2377091Hui
            public final boolean LIZ(InterfaceC2377071Hug interfaceC2377071Hug) {
                return !"class-name".equals(interfaceC2377071Hug.name());
            }
        }, C2377101Huj.LJIIIIZZ("keyword", C2377101Huj.LJII(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(^|[^.])\\b(?:abstract|actual|annotation|as|break|by|catch|class|companion|const|constructor|continue|crossinline|data|do|dynamic|else|enum|expect|external|final|finally|for|fun|get|if|import|in|infix|init|inline|inner|interface|internal|is|lateinit|noinline|null|object|open|operator|out|override|package|private|protected|public|reified|return|sealed|set|super|suspend|tailrec|this|throw|to|try|typealias|val|var|vararg|when|where|while)\\b"))), C2377101Huj.LJIIIIZZ("function", C2377101Huj.LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\w+(?=\\s*\\()")), C2377101Huj.LJII(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(\\.)\\w+(?=\\s*\\{)"))), C2377101Huj.LJIIIIZZ("number", C2377101Huj.LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\b(?:0[xX][\\da-fA-F]+(?:_[\\da-fA-F]+)*|0[bB][01]+(?:_[01]+)*|\\d+(?:_\\d+)*(?:\\.\\d+(?:_\\d+)*)?(?:[eE][+-]?\\d+(?:_\\d+)*)?[fFL]?)\\b"))), C2377101Huj.LJIIIIZZ("operator", C2377101Huj.LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\+[+=]?|-[-=>]?|==?=?|!(?:!|==?)?|[\\/*%<>]=?|[?:]:?|\\.\\.|&&|\\|\\||\\b(?:and|inv|or|shl|shr|ushr|xor)\\b"))));
        AbstractC2377081Huh.LJFF(c2377031HucLIZ, "string", C2377101Huj.LJIIIIZZ("raw-string", C2377101Huj.LJFF(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(\"\"\"|''')[\\s\\S]*?\\1"), false, false, "string")));
        AbstractC2377081Huh.LJFF(c2377031HucLIZ, "keyword", C2377101Huj.LJIIIIZZ("annotation", C2377101Huj.LJFF(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\B@(?:\\w+:)?(?:[A-Z]\\w*|\\[[^\\]]+\\])"), false, false, "builtin")));
        AbstractC2377081Huh.LJFF(c2377031HucLIZ, "function", C2377101Huj.LJIIIIZZ("label", C2377101Huj.LJFF(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\w+@|@\\w+"), false, false, "symbol")));
        ArrayList arrayList = new ArrayList(c2377031HucLIZ.LIZIZ.size() + 1);
        arrayList.add(C2377101Huj.LJIIIIZZ("delimiter", C2377101Huj.LJFF(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^\\$\\{|\\}$"), false, false, "variable")));
        arrayList.addAll(c2377031HucLIZ.LIZIZ);
        C2377031Huc c2377031HucLIZ2 = C2377101Huj.LIZ("inside", C2377101Huj.LJIIIIZZ("interpolation", C2377101Huj.LJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\$\\{[^}]+\\}"), false, false, null, new C2377031Huc("inside", arrayList)), C2377101Huj.LJFF(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\$\\w+"), false, false, "variable")));
        InterfaceC2377071Hug interfaceC2377071HugLIZLLL = AbstractC2377081Huh.LIZLLL(c2377031HucLIZ, "string");
        InterfaceC2377071Hug interfaceC2377071HugLIZLLL2 = AbstractC2377081Huh.LIZLLL(c2377031HucLIZ, "raw-string");
        if (interfaceC2377071HugLIZLLL != null && interfaceC2377071HugLIZLLL2 != null) {
            InterfaceC2377051Hue interfaceC2377051Hue = interfaceC2377071HugLIZLLL.LIZ().get(0);
            InterfaceC2377051Hue interfaceC2377051Hue2 = interfaceC2377071HugLIZLLL2.LIZ().get(0);
            interfaceC2377071HugLIZLLL.LIZ().add(C2377101Huj.LJI(interfaceC2377051Hue.LIZIZ(), interfaceC2377051Hue.LIZJ(), interfaceC2377051Hue.LIZ(), interfaceC2377051Hue.alias(), c2377031HucLIZ2));
            interfaceC2377071HugLIZLLL2.LIZ().add(C2377101Huj.LJI(interfaceC2377051Hue2.LIZIZ(), interfaceC2377051Hue2.LIZJ(), interfaceC2377051Hue2.LIZ(), interfaceC2377051Hue2.alias(), c2377031HucLIZ2));
            interfaceC2377071HugLIZLLL.LIZ().remove(0);
            interfaceC2377071HugLIZLLL2.LIZ().remove(0);
            return c2377031HucLIZ;
        }
        throw new RuntimeException("Unexpected state, cannot find `string` and/or `raw-string` tokens inside kotlin grammar");
    }
}
