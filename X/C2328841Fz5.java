package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import org.commonmark.node.HtmlBlock;

/* renamed from: X.1Fz5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2328841Fz5 extends AbstractC2329211Fzg {
    public final Set<String> LIZ = new LinkedHashSet();

    @Override // X.InterfaceC2329181Fzd
    public final AbstractC2329221Fzh LIZ(InterfaceC2328661Fyn interfaceC2328661Fyn, InterfaceC2329231Fzi interfaceC2329231Fzi) {
        C2328811Fz2 c2328811Fz2 = (C2328811Fz2) interfaceC2328661Fyn;
        int i = c2328811Fz2.LJ;
        CharSequence charSequence = c2328811Fz2.LIZ;
        if (c2328811Fz2.LJI < 4 && charSequence.charAt(i) == '<') {
            for (String str : this.LIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("^<(?:");
                sb.append(str);
                sb.append(")(?:\\s|>|$)");
                Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(StringBuilderCache.release(sb), 2);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("</(?:");
                sb2.append(str);
                sb2.append(")>");
                final Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(StringBuilderCache.release(sb2), 2);
                if (patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile.matcher(charSequence.subSequence(i, charSequence.length())).find()) {
                    C2329111FzW c2329111FzW = new C2329111FzW(new AbstractC2328741Fyv(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile2) { // from class: X.1FzG
                        public boolean LIZIZ;
                        public final Pattern LIZLLL;
                        public final HtmlBlock LIZ = new HtmlBlock();
                        public final C2329191Fze LIZJ = new C2329191Fze();

                        @Override // X.InterfaceC2329071FzS
                        public final AbstractC2328551Fyc LJ() {
                            return this.LIZ;
                        }

                        @Override // X.AbstractC2328741Fyv, X.InterfaceC2329071FzS
                        public final void LJI() {
                            HtmlBlock htmlBlock = this.LIZ;
                            String string = this.LIZJ.LIZ.toString();
                            Intrinsics.checkExpressionValueIsNotNull(string, "sb.toString()");
                            htmlBlock.setLiteral(string);
                        }

                        {
                            this.LIZLLL = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile2;
                        }

                        @Override // X.InterfaceC2329071FzS
                        public final C2329171Fzc LIZ(InterfaceC2328661Fyn interfaceC2328661Fyn2) {
                            if (this.LIZIZ) {
                                return null;
                            }
                            C2328811Fz2 c2328811Fz22 = (C2328811Fz2) interfaceC2328661Fyn2;
                            if (c2328811Fz22.LJII && this.LIZLLL == null) {
                                return null;
                            }
                            return C2329171Fzc.LIZ(c2328811Fz22.LIZIZ);
                        }

                        @Override // X.AbstractC2328741Fyv, X.InterfaceC2329071FzS
                        public final void LJFF(CharSequence charSequence2) {
                            C2329191Fze c2329191Fze = this.LIZJ;
                            if (c2329191Fze.LIZIZ != 0) {
                                c2329191Fze.LIZ.append('\n');
                            }
                            c2329191Fze.LIZ.append(charSequence2);
                            c2329191Fze.LIZIZ++;
                            Pattern pattern = this.LIZLLL;
                            if (pattern != null && pattern.matcher(charSequence2).find()) {
                                this.LIZIZ = true;
                            }
                        }
                    });
                    c2329111FzW.LIZIZ = c2328811Fz2.LIZIZ;
                    return c2329111FzW;
                }
            }
            return null;
        }
        return null;
    }
}
