package X;

import com.GlobalProxyLancet;
import java.util.regex.Pattern;
import org.commonmark.node.HtmlBlock;

/* renamed from: X.1FzC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2328911FzC extends AbstractC2328741Fyv {
    public static final Pattern[][] LJ = {new Pattern[]{null, null}, new Pattern[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^<(?:script|pre|style)(?:\\s|>|$)", 2), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("</(?:script|pre|style)>", 2)}, new Pattern[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^<!--"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("-->")}, new Pattern[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^<[?]"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\?>")}, new Pattern[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^<![A-Z]"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(">")}, new Pattern[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^<!\\[CDATA\\["), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\]\\]>")}, new Pattern[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^</?(?:address|article|aside|base|basefont|blockquote|body|caption|center|col|colgroup|dd|details|dialog|dir|div|dl|dt|fieldset|figcaption|figure|footer|form|frame|frameset|h1|h2|h3|h4|h5|h6|head|header|hr|html|iframe|legend|li|link|main|menu|menuitem|nav|noframes|ol|optgroup|option|p|param|section|source|summary|table|tbody|td|tfoot|th|thead|title|tr|track|ul)(?:\\s|[/]?[>]|$)", 2), null}, new Pattern[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^(?:<[A-Za-z][A-Za-z0-9-_]*(?:\\s+[a-zA-Z_:][a-zA-Z0-9:._-]*(?:\\s*=\\s*(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\"))?)*\\s*/?>|</[A-Za-z][A-Za-z0-9-_]*\\s*[>])\\s*$", 2), null}};
    public final Pattern LIZIZ;
    public final HtmlBlock LIZ = new HtmlBlock();
    public boolean LIZJ = false;
    public C2329201Fzf LIZLLL = new C2329201Fzf();

    @Override // X.InterfaceC2329071FzS
    public final AbstractC2328551Fyc LJ() {
        return this.LIZ;
    }

    @Override // X.AbstractC2328741Fyv, X.InterfaceC2329071FzS
    public final void LJI() {
        this.LIZ.setLiteral(this.LIZLLL.LIZ.toString());
        this.LIZLLL = null;
    }

    public C2328911FzC(Pattern pattern) {
        this.LIZIZ = pattern;
    }

    @Override // X.InterfaceC2329071FzS
    public final C2329171Fzc LIZ(InterfaceC2328661Fyn interfaceC2328661Fyn) {
        if (this.LIZJ) {
            return null;
        }
        C2328811Fz2 c2328811Fz2 = (C2328811Fz2) interfaceC2328661Fyn;
        if (c2328811Fz2.LJII && this.LIZIZ == null) {
            return null;
        }
        return C2329171Fzc.LIZ(c2328811Fz2.LIZIZ);
    }

    @Override // X.AbstractC2328741Fyv, X.InterfaceC2329071FzS
    public final void LJFF(CharSequence charSequence) {
        C2329201Fzf c2329201Fzf = this.LIZLLL;
        if (c2329201Fzf.LIZIZ != 0) {
            c2329201Fzf.LIZ.append('\n');
        }
        c2329201Fzf.LIZ.append(charSequence);
        c2329201Fzf.LIZIZ++;
        Pattern pattern = this.LIZIZ;
        if (pattern != null && pattern.matcher(charSequence).find()) {
            this.LIZJ = true;
        }
    }
}
