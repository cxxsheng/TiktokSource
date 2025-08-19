package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.commonmark.node.Code;
import org.commonmark.node.HtmlInline;
import org.commonmark.node.Link;
import org.commonmark.node.Node;
import org.commonmark.node.SoftLineBreak;
import org.commonmark.node.Text;

/* renamed from: X.1Fy5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2328221Fy5 implements InterfaceC2328651Fym, InterfaceC2327901FxZ {
    public static final Pattern LJIIJJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^[!\"#\\$%&'\\(\\)\\*\\+,\\-\\./:;<=>\\?@\\[\\\\\\]\\^_`\\{\\|\\}~\\p{Pc}\\p{Pd}\\p{Pe}\\p{Pf}\\p{Pi}\\p{Po}\\p{Ps}]");
    public static final Pattern LJIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^ *(?:\n *)?");
    public static final Pattern LJIILIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^[\\p{Zs}\t\r\n\f]");
    public static final Pattern LJIILJJIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]");
    public static final Pattern LJIILL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\s+");
    public final InterfaceC2328451FyS LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final BitSet LIZLLL;
    public final Map<Character, List<AbstractC2328191Fy2>> LJ;
    public final Map<Character, InterfaceC2328361FyJ> LJFF;
    public Node LJI;
    public String LJII;
    public int LJIIIIZZ;
    public C2328291FyC LJIIIZ;
    public C2328331FyG LJIIJ;

    public final char LJ() {
        if (this.LJIIIIZZ < this.LJII.length()) {
            return this.LJII.charAt(this.LJIIIIZZ);
        }
        return (char) 0;
    }

    public static C2300011Etg LIZJ() {
        C2300011Etg c2300011Etg = new C2300011Etg();
        c2300011Etg.LIZJ = true;
        ((ArrayList) c2300011Etg.LIZ).addAll(Arrays.asList(new AbstractC2328191Fy2() { // from class: X.1Fxu
            public static final Pattern LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^<([a-zA-Z0-9.!#$%&'*+/=?^_`{|}~-]+@[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?(?:\\.[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?)*)>");
            public static final Pattern LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^<[a-zA-Z][a-zA-Z0-9.+-]{1,31}:[^<>\u0000- ]*>");

            @Override // X.AbstractC2328191Fy2
            public final char LIZLLL() {
                return '<';
            }

            @Override // X.AbstractC2328191Fy2
            public final Node LIZIZ() {
                String strLIZ = LIZ(LJ);
                if (strLIZ != null) {
                    String strSubstring = strLIZ.substring(1, strLIZ.length() - 1);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("mailto:");
                    sb.append(strSubstring);
                    Link link = new Link(StringBuilderCache.release(sb), null);
                    link.appendChild(new Text(strSubstring));
                    return link;
                }
                String strLIZ2 = LIZ(LJFF);
                if (strLIZ2 == null) {
                    return null;
                }
                String strSubstring2 = strLIZ2.substring(1, strLIZ2.length() - 1);
                Link link2 = new Link(strSubstring2, null);
                link2.appendChild(new Text(strSubstring2));
                return link2;
            }
        }, new C2328171Fy0(), new AbstractC2328191Fy2() { // from class: X.1FyA
            public static final Pattern LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("`+");
            public static final Pattern LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^`+");

            @Override // X.AbstractC2328191Fy2
            public final char LIZLLL() {
                return '`';
            }

            @Override // X.AbstractC2328191Fy2
            public final Node LIZIZ() {
                String strLIZ;
                String strLIZ2 = LIZ(LJFF);
                if (strLIZ2 == null) {
                    return null;
                }
                int i = this.LIZLLL;
                do {
                    strLIZ = LIZ(LJ);
                    if (strLIZ == null) {
                        this.LIZLLL = i;
                        return LJFF(strLIZ2);
                    }
                } while (!strLIZ.equals(strLIZ2));
                Code code = new Code();
                String strReplace = this.LIZJ.substring(i, this.LIZLLL - strLIZ2.length()).replace('\n', ' ');
                if (strReplace.length() >= 3 && strReplace.charAt(0) == ' ' && strReplace.charAt(strReplace.length() - 1) == ' ') {
                    int length = strReplace.length();
                    if (C2328491FyW.LIZIZ(' ', 0, length, strReplace) != length) {
                        strReplace = strReplace.substring(1, strReplace.length() - 1);
                    }
                }
                code.setLiteral(strReplace);
                return code;
            }
        }, new C2328161Fxz(), new AbstractC2328191Fy2() { // from class: X.1Fy7
            public static final Pattern LJ = C2328221Fy5.LJIILL;

            @Override // X.AbstractC2328191Fy2
            public final char LIZLLL() {
                return ']';
            }

            /* JADX WARN: Removed duplicated region for block: B:39:0x00ee  */
            /* JADX WARN: Removed duplicated region for block: B:54:0x013e  */
            /* JADX WARN: Removed duplicated region for block: B:56:0x0147  */
            /* JADX WARN: Removed duplicated region for block: B:61:0x0184  */
            @Override // X.AbstractC2328191Fy2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final org.commonmark.node.Node LIZIZ() {
                /*
                    Method dump skipped, instructions count: 496
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2328241Fy7.LIZIZ():org.commonmark.node.Node");
            }
        }, new AbstractC2328191Fy2() { // from class: X.1Fy3
            public static final Pattern LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);

            @Override // X.AbstractC2328191Fy2
            public final char LIZLLL() {
                return '&';
            }

            @Override // X.AbstractC2328191Fy2
            public final Node LIZIZ() {
                String strLIZ = LIZ(LJ);
                if (strLIZ != null) {
                    return LJFF(C0HR0.LIZ(strLIZ));
                }
                return null;
            }
        }, new AbstractC2328191Fy2() { // from class: X.1Fxa
            public static final Pattern LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^(?:<[A-Za-z][A-Za-z0-9-_]*(?:\\s+[a-zA-Z_:][a-zA-Z0-9:._-]*(?:\\s*=\\s*(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\"))?)*\\s*/?>|</[A-Za-z][A-Za-z0-9-_]*\\s*[>]|<!---->|<!--(?:-?[^>-])(?:-?[^-])*-->|[<][?].*?[?][>]|<![A-Z]+\\s+[^>]*>|<!\\[CDATA\\[[\\s\\S]*?\\]\\]>)", 2);

            @Override // X.AbstractC2328191Fy2
            public final char LIZLLL() {
                return '<';
            }

            @Override // X.AbstractC2328191Fy2
            public final Node LIZIZ() {
                String strLIZ = LIZ(LJ);
                if (strLIZ != null) {
                    HtmlInline htmlInline = new HtmlInline();
                    htmlInline.setLiteral(strLIZ);
                    return htmlInline;
                }
                return null;
            }
        }, new AbstractC2328191Fy2() { // from class: X.1Fy4
            public static final Pattern LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(" *$");

            @Override // X.AbstractC2328191Fy2
            public final char LIZLLL() {
                return '\n';
            }

            @Override // X.AbstractC2328191Fy2
            public final Node LIZIZ() {
                int iEnd;
                this.LIZLLL++;
                Node lastChild = this.LIZIZ.getLastChild();
                if (lastChild instanceof Text) {
                    Text text = (Text) lastChild;
                    if (text.LIZLLL.endsWith(" ")) {
                        String str = text.LIZLLL;
                        Matcher matcher = LJ.matcher(str);
                        if (matcher.find() && (iEnd = matcher.end() - matcher.start()) > 0) {
                            text.setLiteral(str.substring(0, str.length() - iEnd));
                            if (iEnd >= 2) {
                                return new C2328181Fy1();
                            }
                        }
                        return new SoftLineBreak();
                    }
                }
                return new SoftLineBreak();
            }
        }, new C2328151Fxy()));
        ((ArrayList) c2300011Etg.LIZIZ).addAll(Arrays.asList(new C2328401FyN(), new C2328411FyO()));
        return c2300011Etg;
    }

    public final void LJI(C2328291FyC c2328291FyC) {
        C2328291FyC c2328291FyC2 = c2328291FyC.LJ;
        if (c2328291FyC2 != null) {
            c2328291FyC2.LJFF = c2328291FyC.LJFF;
        }
        C2328291FyC c2328291FyC3 = c2328291FyC.LJFF;
        if (c2328291FyC3 == null) {
            this.LJIIIZ = c2328291FyC2;
        } else {
            c2328291FyC3.LJ = c2328291FyC2;
        }
    }

    public final String LIZLLL(Pattern pattern) {
        if (this.LJIIIIZZ >= this.LJII.length()) {
            return null;
        }
        Matcher matcher = pattern.matcher(this.LJII);
        matcher.region(this.LJIIIIZZ, this.LJII.length());
        if (!matcher.find()) {
            return null;
        }
        this.LJIIIIZZ = matcher.end();
        return matcher.group();
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00ce A[EDGE_INSN: B:56:0x00ce->B:68:? BREAK  A[LOOP:1: B:8:0x0011->B:57:0x0011], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0011 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(X.C2328291FyC r11) {
        /*
            r10 = this;
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            X.1FyC r2 = r10.LJIIIZ
        L7:
            if (r2 == 0) goto Lce
            X.1FyC r0 = r2.LJ
            if (r0 == r11) goto L11
            r2 = r0
            goto L7
        Lf:
            if (r2 == 0) goto Lce
        L11:
            char r5 = r2.LIZIZ
            java.util.Map<java.lang.Character, X.1FyJ> r1 = r10.LJFF
            java.lang.Character r0 = java.lang.Character.valueOf(r5)
            java.util.HashMap r1 = (java.util.HashMap) r1
            java.lang.Object r8 = r1.get(r0)
            X.1FyJ r8 = (X.InterfaceC2328361FyJ) r8
            boolean r0 = r2.LIZLLL
            if (r0 == 0) goto Lca
            if (r8 == 0) goto Lca
            char r4 = r8.LIZJ()
            X.1FyC r6 = r2.LJ
            r9 = 0
            r1 = 0
        L2f:
            if (r6 == 0) goto Lb4
            if (r6 == r11) goto Lb4
            java.lang.Character r0 = java.lang.Character.valueOf(r5)
            java.lang.Object r0 = r3.get(r0)
            if (r6 == r0) goto Lb4
            boolean r0 = r6.LIZJ
            if (r0 == 0) goto Lb0
            char r0 = r6.LIZIZ
            if (r0 != r4) goto Lb0
            int r7 = r8.LIZ(r6, r2)
            r1 = 1
            if (r7 <= 0) goto Lb0
            org.commonmark.node.Text r5 = r6.LIZ
            org.commonmark.node.Text r4 = r2.LIZ
            int r0 = r6.LJI
            int r0 = r0 - r7
            r6.LJI = r0
            int r0 = r2.LJI
            int r0 = r0 - r7
            r2.LJI = r0
            java.lang.String r1 = r5.LIZLLL
            int r0 = r1.length()
            int r0 = r0 - r7
            java.lang.String r0 = r1.substring(r9, r0)
            r5.setLiteral(r0)
            java.lang.String r1 = r4.LIZLLL
            int r0 = r1.length()
            int r0 = r0 - r7
            java.lang.String r0 = r1.substring(r9, r0)
            r4.setLiteral(r0)
            X.1FyC r1 = r2.LJ
        L78:
            if (r1 == 0) goto L83
            if (r1 == r6) goto L83
            X.1FyC r0 = r1.LJ
            r10.LJI(r1)
            r1 = r0
            goto L78
        L83:
            if (r5 == r4) goto L90
            org.commonmark.node.Node r1 = r5.LIZIZ
            if (r1 == r4) goto L90
            org.commonmark.node.Node r0 = r4.getPrevious()
            X.AbstractC2328321FyF.LIZIZ(r1, r0)
        L90:
            r8.LIZIZ(r5, r4, r7)
            int r0 = r6.LJI
            if (r0 != 0) goto L9f
            org.commonmark.node.Text r0 = r6.LIZ
            r0.LJFF()
            r10.LJI(r6)
        L9f:
            int r0 = r2.LJI
            if (r0 != 0) goto L11
            X.1FyC r1 = r2.LJFF
            org.commonmark.node.Text r0 = r2.LIZ
            r0.LJFF()
            r10.LJI(r2)
            r2 = r1
            goto Lf
        Lb0:
            X.1FyC r6 = r6.LJ
            goto L2f
        Lb4:
            if (r1 != 0) goto Lc6
            java.lang.Character r1 = java.lang.Character.valueOf(r5)
            X.1FyC r0 = r2.LJ
            r3.put(r1, r0)
            boolean r0 = r2.LIZJ
            if (r0 != 0) goto Lc6
            r10.LJI(r2)
        Lc6:
            X.1FyC r2 = r2.LJFF
            goto Lf
        Lca:
            X.1FyC r2 = r2.LJFF
            goto Lf
        Lce:
            X.1FyC r0 = r10.LJIIIZ
            if (r0 == 0) goto Ld8
            if (r0 == r11) goto Ld8
            r10.LJI(r0)
            goto Lce
        Ld8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2328221Fy5.LJFF(X.1FyC):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [org.commonmark.node.Node] */
    /* JADX WARN: Type inference failed for: r9v0, types: [org.commonmark.node.Text] */
    /* JADX WARN: Type inference failed for: r9v2, types: [org.commonmark.node.Text] */
    /* JADX WARN: Type inference failed for: r9v3, types: [org.commonmark.node.Text] */
    /* JADX WARN: Type inference failed for: r9v4, types: [org.commonmark.node.Node] */
    /* JADX WARN: Type inference failed for: r9v5, types: [org.commonmark.node.Node] */
    @Override // X.InterfaceC2328651Fym
    public final void LIZ(Node node, String str) {
        ?? text;
        String strSubstring;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        this.LJII = str.trim();
        this.LJIIIIZZ = 0;
        this.LJIIIZ = null;
        this.LJIIJ = null;
        this.LJI = node;
        while (true) {
            char cLJ = LJ();
            if (cLJ == 0) {
                break;
            }
            List<AbstractC2328191Fy2> list = (List) ((HashMap) this.LJ).get(Character.valueOf(cLJ));
            if (list != null) {
                int i = this.LJIIIIZZ;
                for (AbstractC2328191Fy2 abstractC2328191Fy2 : list) {
                    abstractC2328191Fy2.LIZ = this;
                    abstractC2328191Fy2.LIZIZ = this.LJI;
                    abstractC2328191Fy2.LIZJ = this.LJII;
                    abstractC2328191Fy2.LIZLLL = this.LJIIIIZZ;
                    text = abstractC2328191Fy2.LIZIZ();
                    this.LJIIIIZZ = abstractC2328191Fy2.LIZLLL;
                    if (text == 0) {
                        this.LJIIIIZZ = i;
                    }
                }
                this.LJIIIIZZ++;
                text = new Text(String.valueOf(cLJ));
            } else {
                InterfaceC2328361FyJ interfaceC2328361FyJ = (InterfaceC2328361FyJ) ((HashMap) this.LJFF).get(Character.valueOf(cLJ));
                if (interfaceC2328361FyJ != null) {
                    int i2 = this.LJIIIIZZ;
                    int i3 = 0;
                    while (LJ() == cLJ) {
                        i3++;
                        this.LJIIIIZZ++;
                    }
                    if (i3 < interfaceC2328361FyJ.LIZLLL()) {
                        this.LJIIIIZZ = i2;
                        this.LJIIIIZZ++;
                        text = new Text(String.valueOf(cLJ));
                    } else {
                        String strValueOf = "\n";
                        if (i2 == 0) {
                            strSubstring = "\n";
                        } else {
                            strSubstring = this.LJII.substring(i2 - 1, i2);
                        }
                        char cLJ2 = LJ();
                        if (cLJ2 != 0) {
                            strValueOf = String.valueOf(cLJ2);
                        }
                        Pattern pattern = LJIIJJI;
                        boolean zMatches = pattern.matcher(strSubstring).matches();
                        Pattern pattern2 = LJIILIIL;
                        boolean zMatches2 = pattern2.matcher(strSubstring).matches();
                        boolean zMatches3 = pattern.matcher(strValueOf).matches();
                        boolean zMatches4 = pattern2.matcher(strValueOf).matches();
                        if (!zMatches4 && (!zMatches3 || zMatches2 || zMatches)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!zMatches2 && (this.LIZJ || !zMatches || zMatches4 || zMatches3)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (cLJ == '_') {
                            if (z && (!z2 || zMatches)) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (z2 && (!z || zMatches3)) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                        } else {
                            if (z && cLJ == interfaceC2328361FyJ.LIZJ()) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (z2 && cLJ == interfaceC2328361FyJ.LJ()) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                        }
                        this.LJIIIIZZ = i2;
                        C2328371FyK c2328371FyK = new C2328371FyK(i3, z3, z4);
                        int i4 = c2328371FyK.LIZ;
                        int i5 = this.LJIIIIZZ;
                        int i6 = i5 + i4;
                        this.LJIIIIZZ = i6;
                        text = new Text(this.LJII.substring(i5, i6));
                        C2328291FyC c2328291FyC = new C2328291FyC(text, cLJ, c2328371FyK.LIZJ, c2328371FyK.LIZIZ, this.LJIIIZ);
                        this.LJIIIZ = c2328291FyC;
                        c2328291FyC.LJI = i4;
                        c2328291FyC.LJII = i4;
                        C2328291FyC c2328291FyC2 = c2328291FyC.LJ;
                        if (c2328291FyC2 != null) {
                            c2328291FyC2.LJFF = c2328291FyC;
                        }
                    }
                } else {
                    int i7 = this.LJIIIIZZ;
                    int length = this.LJII.length();
                    while (true) {
                        int i8 = this.LJIIIIZZ;
                        if (i8 == length || this.LIZLLL.get(this.LJII.charAt(i8))) {
                            break;
                        } else {
                            this.LJIIIIZZ++;
                        }
                    }
                    int i9 = this.LJIIIIZZ;
                    if (i7 != i9) {
                        text = new Text(this.LJII.substring(i7, i9));
                    } else {
                        this.LJIIIIZZ++;
                        text = new Text(String.valueOf(cLJ));
                    }
                }
            }
            node.appendChild(text);
        }
        LJFF(null);
        if (node.getFirstChild() != node.getLastChild()) {
            AbstractC2328321FyF.LIZIZ(node.getFirstChild(), node.getLastChild());
        }
    }

    public static void LIZIZ(char c, InterfaceC2328361FyJ interfaceC2328361FyJ, Map<Character, InterfaceC2328361FyJ> map) {
        if (((HashMap) map).put(Character.valueOf(c), interfaceC2328361FyJ) == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Delimiter processor conflict with delimiter char '");
        sb.append(c);
        sb.append("'");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [X.1Fy8] */
    public C2328221Fy5(C2328351FyI c2328351FyI, boolean z, boolean z2, List list, List list2) {
        C2328251Fy8 c2328251Fy8;
        this.LIZ = c2328351FyI;
        this.LIZIZ = z;
        this.LIZJ = z2;
        HashMap map = new HashMap(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC2328191Fy2 abstractC2328191Fy2 = (AbstractC2328191Fy2) it.next();
            char cLIZLLL = abstractC2328191Fy2.LIZLLL();
            List arrayList = (List) map.get(Character.valueOf(cLIZLLL));
            if (arrayList == null) {
                arrayList = new ArrayList(1);
                map.put(Character.valueOf(cLIZLLL), arrayList);
            }
            arrayList.add(abstractC2328191Fy2);
        }
        this.LJ = map;
        HashMap map2 = new HashMap();
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            InterfaceC2328361FyJ interfaceC2328361FyJ = (InterfaceC2328361FyJ) it2.next();
            final char cLIZJ = interfaceC2328361FyJ.LIZJ();
            char cLJ = interfaceC2328361FyJ.LJ();
            if (cLIZJ == cLJ) {
                InterfaceC2328361FyJ interfaceC2328361FyJ2 = (InterfaceC2328361FyJ) map2.get(Character.valueOf(cLIZJ));
                if (interfaceC2328361FyJ2 != null && interfaceC2328361FyJ2.LIZJ() == interfaceC2328361FyJ2.LJ()) {
                    if (interfaceC2328361FyJ2 instanceof C2328251Fy8) {
                        c2328251Fy8 = (C2328251Fy8) interfaceC2328361FyJ2;
                    } else {
                        ?? r0 = new InterfaceC2328361FyJ(cLIZJ) { // from class: X.1Fy8
                            public final char LIZ;
                            public int LIZIZ;
                            public final LinkedList<InterfaceC2328361FyJ> LIZJ = new LinkedList<>();

                            @Override // X.InterfaceC2328361FyJ
                            public final char LIZJ() {
                                return this.LIZ;
                            }

                            @Override // X.InterfaceC2328361FyJ
                            public final int LIZLLL() {
                                return this.LIZIZ;
                            }

                            @Override // X.InterfaceC2328361FyJ
                            public final char LJ() {
                                return this.LIZ;
                            }

                            {
                                this.LIZ = cLIZJ;
                            }

                            public final InterfaceC2328361FyJ LJI(int i) {
                                Iterator<InterfaceC2328361FyJ> it3 = this.LIZJ.iterator();
                                while (it3.hasNext()) {
                                    InterfaceC2328361FyJ next = it3.next();
                                    if (next.LIZLLL() <= i) {
                                        return next;
                                    }
                                }
                                return this.LIZJ.getFirst();
                            }

                            public final void LJFF(InterfaceC2328361FyJ interfaceC2328361FyJ3) {
                                int iLIZLLL = interfaceC2328361FyJ3.LIZLLL();
                                ListIterator<InterfaceC2328361FyJ> listIterator = this.LIZJ.listIterator();
                                while (listIterator.hasNext()) {
                                    int iLIZLLL2 = listIterator.next().LIZLLL();
                                    if (iLIZLLL > iLIZLLL2) {
                                        listIterator.previous();
                                        listIterator.add(interfaceC2328361FyJ3);
                                        return;
                                    } else if (iLIZLLL == iLIZLLL2) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("Cannot add two delimiter processors for char '");
                                        sb.append(this.LIZ);
                                        sb.append("' and minimum length ");
                                        sb.append(iLIZLLL);
                                        throw new IllegalArgumentException(StringBuilderCache.release(sb));
                                    }
                                }
                                this.LIZJ.add(interfaceC2328361FyJ3);
                                this.LIZIZ = iLIZLLL;
                            }

                            @Override // X.InterfaceC2328361FyJ
                            public final int LIZ(C2328291FyC c2328291FyC, C2328291FyC c2328291FyC2) {
                                return LJI(c2328291FyC.LJI).LIZ(c2328291FyC, c2328291FyC2);
                            }

                            @Override // X.InterfaceC2328361FyJ
                            public final void LIZIZ(Text text, Text text2, int i) {
                                LJI(i).LIZIZ(text, text2, i);
                            }
                        };
                        r0.LJFF(interfaceC2328361FyJ2);
                        c2328251Fy8 = r0;
                    }
                    c2328251Fy8.LJFF(interfaceC2328361FyJ);
                    map2.put(Character.valueOf(cLIZJ), c2328251Fy8);
                } else {
                    LIZIZ(cLIZJ, interfaceC2328361FyJ, map2);
                }
            } else {
                LIZIZ(cLIZJ, interfaceC2328361FyJ, map2);
                LIZIZ(cLJ, interfaceC2328361FyJ, map2);
            }
        }
        this.LJFF = map2;
        Set setKeySet = ((HashMap) this.LJ).keySet();
        Set setKeySet2 = map2.keySet();
        BitSet bitSet = new BitSet();
        Iterator it3 = setKeySet.iterator();
        while (it3.hasNext()) {
            bitSet.set(((Character) it3.next()).charValue());
        }
        Iterator it4 = setKeySet2.iterator();
        while (it4.hasNext()) {
            bitSet.set(((Character) it4.next()).charValue());
        }
        this.LIZLLL = bitSet;
    }
}
