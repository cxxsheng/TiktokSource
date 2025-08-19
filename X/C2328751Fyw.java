package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.commonmark.node.Document;
import org.commonmark.node.Node;
import org.commonmark.node.Text;

/* renamed from: X.1Fyw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2328751Fyw {
    public final List<InterfaceC2329181Fzd> LIZ;
    public final List<InterfaceC2328361FyJ> LIZIZ;
    public final InterfaceC2328421FyP LIZJ;
    public final List<InterfaceC2328771Fyy> LIZLLL;
    public final InterfaceC2328781Fyz LJ;

    public C2328751Fyw(C2300031Eti c2300031Eti) {
        List<InterfaceC2329181Fzd> list = c2300031Eti.LIZ;
        Set<Class<? extends AbstractC2328551Fyc>> set = c2300031Eti.LIZLLL;
        Set<Class<? extends AbstractC2328551Fyc>> set2 = C2328811Fz2.LJIILLIIL;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        Iterator<Class<? extends AbstractC2328551Fyc>> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(C2328811Fz2.LJIIZILJ.get(it.next()));
        }
        this.LIZ = arrayList;
        InterfaceC2328421FyP interfaceC2328421FyP = c2300031Eti.LJ;
        interfaceC2328421FyP = interfaceC2328421FyP == null ? new InterfaceC2328421FyP() { // from class: X.1FyM
            @Override // X.InterfaceC2328421FyP
            public final InterfaceC2328651Fym LIZ(C2328351FyI c2328351FyI) {
                return new InterfaceC2328651Fym(c2328351FyI) { // from class: X.1Fy6
                    public static final Pattern LJIIIIZZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^[!\"#\\$%&'\\(\\)\\*\\+,\\-\\./:;<=>\\?@\\[\\\\\\]\\^_`\\{\\|\\}~\\p{Pc}\\p{Pd}\\p{Pe}\\p{Pf}\\p{Pi}\\p{Po}\\p{Ps}]");
                    public static final Pattern LJIIIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^(?:<[A-Za-z][A-Za-z0-9-_]*(?:\\s+[a-zA-Z_:][a-zA-Z0-9:._-]*(?:\\s*=\\s*(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\"))?)*\\s*/?>|</[A-Za-z][A-Za-z0-9-_]*\\s*[>]|<!---->|<!--(?:-?[^>-])(?:-?[^-])*-->|[<][?].*?[?][>]|<![A-Z]+\\s+[^>]*>|<!\\[CDATA\\[[\\s\\S]*?\\]\\]>)", 2);
                    public static final Pattern LJIIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]");
                    public static final Pattern LJIIJJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);
                    public static final Pattern LJIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("`+");
                    public static final Pattern LJIILIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^`+");
                    public static final Pattern LJIILJJIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^<([a-zA-Z0-9.!#$%&'*+/=?^_`{|}~-]+@[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?(?:\\.[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?)*)>");
                    public static final Pattern LJIILL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^<[a-zA-Z][a-zA-Z0-9.+-]{1,31}:[^<>\u0000- ]*>");
                    public static final Pattern LJIILLIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^ *(?:\n *)?");
                    public static final Pattern LJIIZILJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^[\\p{Zs}\t\r\n\f]");
                    public static final Pattern LJIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\s+");
                    public static final Pattern LJIJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(" *$");
                    public final BitSet LIZ;
                    public final BitSet LIZIZ;
                    public final Map<Character, InterfaceC2328361FyJ> LIZJ;
                    public final InterfaceC2328451FyS LIZLLL;
                    public String LJ;
                    public int LJFF;
                    public C2328291FyC LJI;
                    public C2328331FyG LJII;

                    public final char LJI() {
                        if (this.LJFF < this.LJ.length()) {
                            return this.LJ.charAt(this.LJFF);
                        }
                        return (char) 0;
                    }

                    public final void LJIIIIZZ(C2328291FyC c2328291FyC) {
                        C2328291FyC c2328291FyC2 = c2328291FyC.LJ;
                        if (c2328291FyC2 != null) {
                            c2328291FyC2.LJFF = c2328291FyC.LJFF;
                        }
                        C2328291FyC c2328291FyC3 = c2328291FyC.LJFF;
                        if (c2328291FyC3 == null) {
                            this.LJI = c2328291FyC2;
                        } else {
                            c2328291FyC3.LJ = c2328291FyC2;
                        }
                    }

                    public final String LIZLLL(Pattern pattern) {
                        if (this.LJFF >= this.LJ.length()) {
                            return null;
                        }
                        Matcher matcher = pattern.matcher(this.LJ);
                        matcher.region(this.LJFF, this.LJ.length());
                        if (!matcher.find()) {
                            return null;
                        }
                        this.LJFF = matcher.end();
                        return matcher.group();
                    }

                    {
                        List<InterfaceC2328361FyJ> list2 = c2328351FyI.LIZ;
                        HashMap map = new HashMap();
                        LIZJ(Arrays.asList(new C2328401FyN(), new C2328411FyO()), map);
                        LIZJ(list2, map);
                        this.LIZJ = map;
                        Set setKeySet = map.keySet();
                        BitSet bitSet = new BitSet();
                        Iterator it2 = setKeySet.iterator();
                        while (it2.hasNext()) {
                            bitSet.set(((Character) it2.next()).charValue());
                        }
                        this.LIZIZ = bitSet;
                        BitSet bitSet2 = new BitSet();
                        bitSet2.or(bitSet);
                        bitSet2.set(10);
                        bitSet2.set(96);
                        bitSet2.set(91);
                        bitSet2.set(93);
                        bitSet2.set(92);
                        bitSet2.set(33);
                        bitSet2.set(60);
                        bitSet2.set(38);
                        this.LIZ = bitSet2;
                        this.LIZLLL = c2328351FyI;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:56:0x00ce A[EDGE_INSN: B:56:0x00ce->B:68:? BREAK  A[LOOP:1: B:8:0x0011->B:57:0x0011], SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:59:0x0011 A[SYNTHETIC] */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LJII(X.C2328291FyC r11) {
                        /*
                            r10 = this;
                            java.util.HashMap r3 = new java.util.HashMap
                            r3.<init>()
                            X.1FyC r2 = r10.LJI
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
                            java.util.Map<java.lang.Character, X.1FyJ> r1 = r10.LIZJ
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
                            r10.LJIIIIZZ(r1)
                            r1 = r0
                            goto L78
                        L83:
                            if (r5 == r4) goto L90
                            org.commonmark.node.Node r1 = r5.LIZIZ
                            if (r1 == r4) goto L90
                            org.commonmark.node.Node r0 = r4.getPrevious()
                            LJFF(r1, r0)
                        L90:
                            r8.LIZIZ(r5, r4, r7)
                            int r0 = r6.LJI
                            if (r0 != 0) goto L9f
                            org.commonmark.node.Text r0 = r6.LIZ
                            r0.LJFF()
                            r10.LJIIIIZZ(r6)
                        L9f:
                            int r0 = r2.LJI
                            if (r0 != 0) goto L11
                            X.1FyC r1 = r2.LJFF
                            org.commonmark.node.Text r0 = r2.LIZ
                            r0.LJFF()
                            r10.LJIIIIZZ(r2)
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
                            r10.LJIIIIZZ(r2)
                        Lc6:
                            X.1FyC r2 = r2.LJFF
                            goto Lf
                        Lca:
                            X.1FyC r2 = r2.LJFF
                            goto Lf
                        Lce:
                            X.1FyC r0 = r10.LJI
                            if (r0 == 0) goto Ld8
                            if (r0 == r11) goto Ld8
                            r10.LJIIIIZZ(r0)
                            goto Lce
                        Ld8:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C2328231Fy6.LJII(X.1FyC):void");
                    }

                    public static void LJFF(Node node, Node node2) {
                        Text text = null;
                        Text text2 = null;
                        int length = 0;
                        while (node != null) {
                            if (node instanceof Text) {
                                text2 = (Text) node;
                                if (text == null) {
                                    text = text2;
                                }
                                length += text2.LIZLLL.length();
                            } else {
                                LJ(text, text2, length);
                                text = null;
                                text2 = null;
                                length = 0;
                            }
                            if (node == node2) {
                                break;
                            } else {
                                node = node.LIZIZ;
                            }
                        }
                        LJ(text, text2, length);
                    }

                    /* JADX WARN: Type inference failed for: r0v5, types: [X.1Fy9] */
                    public static void LIZJ(Iterable<InterfaceC2328361FyJ> iterable, Map<Character, InterfaceC2328361FyJ> map) {
                        C2328261Fy9 c2328261Fy9;
                        for (InterfaceC2328361FyJ interfaceC2328361FyJ : iterable) {
                            final char cLIZJ = interfaceC2328361FyJ.LIZJ();
                            char cLJ = interfaceC2328361FyJ.LJ();
                            if (cLIZJ == cLJ) {
                                HashMap map2 = (HashMap) map;
                                InterfaceC2328361FyJ interfaceC2328361FyJ2 = (InterfaceC2328361FyJ) map2.get(Character.valueOf(cLIZJ));
                                if (interfaceC2328361FyJ2 != null && interfaceC2328361FyJ2.LIZJ() == interfaceC2328361FyJ2.LJ()) {
                                    if (interfaceC2328361FyJ2 instanceof C2328261Fy9) {
                                        c2328261Fy9 = (C2328261Fy9) interfaceC2328361FyJ2;
                                    } else {
                                        ?? r0 = new InterfaceC2328361FyJ(cLIZJ) { // from class: X.1Fy9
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
                                                Iterator<InterfaceC2328361FyJ> it2 = this.LIZJ.iterator();
                                                while (it2.hasNext()) {
                                                    InterfaceC2328361FyJ next = it2.next();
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
                                        c2328261Fy9 = r0;
                                    }
                                    c2328261Fy9.LJFF(interfaceC2328361FyJ);
                                    map2.put(Character.valueOf(cLIZJ), c2328261Fy9);
                                } else {
                                    LIZIZ(cLIZJ, interfaceC2328361FyJ, map);
                                }
                            } else {
                                LIZIZ(cLIZJ, interfaceC2328361FyJ, map);
                                LIZIZ(cLJ, interfaceC2328361FyJ, map);
                            }
                        }
                    }

                    /* JADX WARN: Failed to find 'out' block for switch in B:15:0x0032. Please report as an issue. */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:171:0x03cc  */
                    /* JADX WARN: Removed duplicated region for block: B:174:0x03d7 A[LOOP:3: B:173:0x03d5->B:174:0x03d7, LOOP_END] */
                    /* JADX WARN: Removed duplicated region for block: B:175:0x03de  */
                    /* JADX WARN: Removed duplicated region for block: B:205:0x049d  */
                    /* JADX WARN: Removed duplicated region for block: B:208:0x04b7 A[ADDED_TO_REGION, LOOP:4: B:208:0x04b7->B:212:0x04c0, LOOP_START, PHI: r3
                      0x04b7: PHI (r3v33 X.1FyG) = (r3v32 X.1FyG), (r3v34 X.1FyG) binds: [B:207:0x04b5, B:212:0x04c0] A[DONT_GENERATE, DONT_INLINE]] */
                    /* JADX WARN: Type inference failed for: r17v0, types: [org.commonmark.node.Node] */
                    /* JADX WARN: Type inference failed for: r8v10, types: [org.commonmark.node.Text] */
                    /* JADX WARN: Type inference failed for: r8v11, types: [org.commonmark.node.Text] */
                    /* JADX WARN: Type inference failed for: r8v12, types: [org.commonmark.node.Text] */
                    /* JADX WARN: Type inference failed for: r8v13, types: [org.commonmark.node.HtmlInline] */
                    /* JADX WARN: Type inference failed for: r8v14, types: [org.commonmark.node.Link, org.commonmark.node.Node] */
                    /* JADX WARN: Type inference failed for: r8v15, types: [org.commonmark.node.Link, org.commonmark.node.Node] */
                    /* JADX WARN: Type inference failed for: r8v16, types: [org.commonmark.node.Text] */
                    /* JADX WARN: Type inference failed for: r8v17, types: [org.commonmark.node.Code] */
                    /* JADX WARN: Type inference failed for: r8v18, types: [org.commonmark.node.Text] */
                    /* JADX WARN: Type inference failed for: r8v2, types: [org.commonmark.node.SoftLineBreak] */
                    /* JADX WARN: Type inference failed for: r8v21, types: [org.commonmark.node.Node] */
                    /* JADX WARN: Type inference failed for: r8v23, types: [org.commonmark.node.Text] */
                    /* JADX WARN: Type inference failed for: r8v24, types: [org.commonmark.node.Text] */
                    /* JADX WARN: Type inference failed for: r8v25, types: [org.commonmark.node.Text] */
                    /* JADX WARN: Type inference failed for: r8v26, types: [org.commonmark.node.Text] */
                    /* JADX WARN: Type inference failed for: r8v27, types: [X.1Fy1] */
                    /* JADX WARN: Type inference failed for: r8v28, types: [org.commonmark.node.Text] */
                    /* JADX WARN: Type inference failed for: r8v29, types: [org.commonmark.node.Text] */
                    /* JADX WARN: Type inference failed for: r8v32, types: [org.commonmark.node.Text] */
                    /* JADX WARN: Type inference failed for: r8v34 */
                    /* JADX WARN: Type inference failed for: r8v35 */
                    /* JADX WARN: Type inference failed for: r8v4, types: [org.commonmark.node.SoftLineBreak] */
                    /* JADX WARN: Type inference failed for: r8v5, types: [X.1Fy1] */
                    /* JADX WARN: Type inference failed for: r8v6 */
                    /* JADX WARN: Type inference failed for: r8v7, types: [org.commonmark.node.Node] */
                    /* JADX WARN: Type inference failed for: r8v9, types: [org.commonmark.node.Text] */
                    @Override // X.InterfaceC2328651Fym
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZ(org.commonmark.node.Node r17, java.lang.String r18) {
                        /*
                            Method dump skipped, instructions count: 1270
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C2328231Fy6.LIZ(org.commonmark.node.Node, java.lang.String):void");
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

                    public static void LJ(Text text, Text text2, int i) {
                        if (text != null && text2 != null && text != text2) {
                            StringBuilder sb = new StringBuilder(i);
                            sb.append(text.LIZLLL);
                            Node node = text.LIZIZ;
                            Node node2 = text2.LIZIZ;
                            while (node != node2) {
                                sb.append(((Text) node).LIZLLL);
                                Node node3 = node.LIZIZ;
                                node.LJFF();
                                node = node3;
                            }
                            text.setLiteral(sb.toString());
                        }
                    }
                };
            }
        } : interfaceC2328421FyP;
        this.LIZJ = interfaceC2328421FyP;
        this.LIZLLL = c2300031Eti.LIZJ;
        List<InterfaceC2328361FyJ> list2 = c2300031Eti.LIZIZ;
        this.LIZIZ = list2;
        this.LJ = c2300031Eti.LJFF;
        interfaceC2328421FyP.LIZ(new C2328351FyI(list2, Collections.emptyMap()));
    }

    public final Node LIZ(String str) {
        if (str != null) {
            C2328811Fz2 c2328811Fz2 = new C2328811Fz2(this.LIZ, this.LIZJ, this.LIZIZ, this.LJ);
            int i = 0;
            loop0: while (true) {
                int length = str.length();
                for (int i2 = i; i2 < length; i2++) {
                    char cCharAt = str.charAt(i2);
                    if (cCharAt == '\n' || cCharAt == '\r') {
                        if (i2 == -1) {
                            break;
                        }
                        c2328811Fz2.LJIIIIZZ(str.substring(i, i2));
                        i = i2 + 1;
                        if (i < str.length() && str.charAt(i2) == '\r' && str.charAt(i) == '\n') {
                            i = i2 + 2;
                        }
                    }
                }
                break loop0;
            }
            if (str.length() > 0 && (i == 0 || i < str.length())) {
                c2328811Fz2.LJIIIIZZ(str.substring(i));
            }
            c2328811Fz2.LJFF(c2328811Fz2.LJIILJJIL);
            InterfaceC2328651Fym interfaceC2328651FymLIZ = c2328811Fz2.LJIIIZ.LIZ(new C2328351FyI(c2328811Fz2.LJIIJ, c2328811Fz2.LJIIL));
            Iterator<InterfaceC2329071FzS> it = c2328811Fz2.LJIILL.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ(interfaceC2328651FymLIZ);
            }
            Document document = c2328811Fz2.LJIIJJI.LIZ;
            Iterator it2 = ((ArrayList) this.LIZLLL).iterator();
            while (it2.hasNext()) {
                ((InterfaceC2328771Fyy) it2.next()).LIZ(document);
            }
            return document;
        }
        throw new NullPointerException("input must not be null");
    }
}
