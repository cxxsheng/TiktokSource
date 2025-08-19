package X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import org.commonmark.internal.LinkReferenceDefinitionParser;
import org.commonmark.node.BlockQuote;
import org.commonmark.node.FencedCodeBlock;
import org.commonmark.node.Heading;
import org.commonmark.node.HtmlBlock;
import org.commonmark.node.Node;
import org.commonmark.node.Paragraph;
import org.commonmark.node.ThematicBreak;

/* renamed from: X.1Fz2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2328811Fz2 implements InterfaceC2328661Fyn {
    public static final Set<Class<? extends AbstractC2328551Fyc>> LJIILLIIL = new LinkedHashSet(Arrays.asList(BlockQuote.class, Heading.class, FencedCodeBlock.class, HtmlBlock.class, ThematicBreak.class, AbstractC2328601Fyh.class, C2328561Fyd.class));
    public static final Map<Class<? extends AbstractC2328551Fyc>, InterfaceC2329181Fzd> LJIIZILJ;
    public CharSequence LIZ;
    public int LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public boolean LJII;
    public final List<InterfaceC2329181Fzd> LJIIIIZZ;
    public final InterfaceC2328421FyP LJIIIZ;
    public final List<InterfaceC2328361FyJ> LJIIJ;
    public final C2328671Fyo LJIIJJI;
    public final Map<String, C2328541Fyb> LJIIL = new LinkedHashMap();
    public final InterfaceC2328781Fyz LJIILIIL;
    public final List<InterfaceC2329071FzS> LJIILJJIL;
    public final Set<InterfaceC2329071FzS> LJIILL;

    public final InterfaceC2329071FzS LJII() {
        return (InterfaceC2329071FzS) ((ArrayList) this.LJIILJJIL).get(((ArrayList) r1).size() - 1);
    }

    public final void LIZLLL() {
        if (this.LIZ.charAt(this.LIZIZ) == '\t') {
            this.LIZIZ++;
            int i = this.LIZJ;
            this.LIZJ = i + (4 - (i % 4));
        } else {
            this.LIZIZ++;
            this.LIZJ++;
        }
    }

    public final void LJI() {
        int i = this.LIZIZ;
        int i2 = this.LIZJ;
        this.LJII = true;
        int length = this.LIZ.length();
        while (true) {
            if (i >= length) {
                break;
            }
            char cCharAt = this.LIZ.charAt(i);
            if (cCharAt != '\t') {
                if (cCharAt != ' ') {
                    this.LJII = false;
                    break;
                } else {
                    i++;
                    i2++;
                }
            } else {
                i++;
                i2 += 4 - (i2 % 4);
            }
        }
        this.LJ = i;
        this.LJFF = i2;
        this.LJI = i2 - this.LIZJ;
    }

    public final void LIZJ() {
        CharSequence charSequenceSubSequence;
        if (this.LIZLLL) {
            int i = this.LIZIZ + 1;
            CharSequence charSequence = this.LIZ;
            CharSequence charSequenceSubSequence2 = charSequence.subSequence(i, charSequence.length());
            int i2 = 4 - (this.LIZJ % 4);
            StringBuilder sb = new StringBuilder(charSequenceSubSequence2.length() + i2);
            for (int i3 = 0; i3 < i2; i3++) {
                sb.append(' ');
            }
            sb.append(charSequenceSubSequence2);
            charSequenceSubSequence = sb.toString();
        } else {
            CharSequence charSequence2 = this.LIZ;
            charSequenceSubSequence = charSequence2.subSequence(this.LIZIZ, charSequence2.length());
        }
        LJII().LJFF(charSequenceSubSequence);
    }

    static {
        HashMap map = new HashMap();
        map.put(BlockQuote.class, new AbstractC2329211Fzg() { // from class: X.1FzN
            @Override // X.InterfaceC2329181Fzd
            public final AbstractC2329221Fzh LIZ(InterfaceC2328661Fyn interfaceC2328661Fyn, InterfaceC2329231Fzi interfaceC2329231Fzi) {
                char cCharAt;
                int i = ((C2328811Fz2) interfaceC2328661Fyn).LJ;
                if (C2329031FzO.LJII(interfaceC2328661Fyn, i)) {
                    C2328811Fz2 c2328811Fz2 = (C2328811Fz2) interfaceC2328661Fyn;
                    int i2 = c2328811Fz2.LIZJ + c2328811Fz2.LJI + 1;
                    CharSequence charSequence = c2328811Fz2.LIZ;
                    int i3 = i + 1;
                    if (i3 < charSequence.length() && ((cCharAt = charSequence.charAt(i3)) == '\t' || cCharAt == ' ')) {
                        i2++;
                    }
                    C2329111FzW c2329111FzW = new C2329111FzW(new AbstractC2328741Fyv() { // from class: X.1FzO
                        public final BlockQuote LIZ = new BlockQuote();

                        @Override // X.InterfaceC2329071FzS
                        public final AbstractC2328551Fyc LJ() {
                            return this.LIZ;
                        }

                        @Override // X.InterfaceC2329071FzS
                        public final C2329171Fzc LIZ(InterfaceC2328661Fyn interfaceC2328661Fyn2) {
                            char cCharAt2;
                            int i4 = ((C2328811Fz2) interfaceC2328661Fyn2).LJ;
                            if (LJII(interfaceC2328661Fyn2, i4)) {
                                C2328811Fz2 c2328811Fz22 = (C2328811Fz2) interfaceC2328661Fyn2;
                                int i5 = c2328811Fz22.LIZJ + c2328811Fz22.LJI + 1;
                                CharSequence charSequence2 = c2328811Fz22.LIZ;
                                int i6 = i4 + 1;
                                if (i6 < charSequence2.length() && ((cCharAt2 = charSequence2.charAt(i6)) == '\t' || cCharAt2 == ' ')) {
                                    i5++;
                                }
                                return new C2329161Fzb(-1, i5, false);
                            }
                            return null;
                        }

                        public static boolean LJII(InterfaceC2328661Fyn interfaceC2328661Fyn2, int i4) {
                            CharSequence charSequence2 = ((C2328811Fz2) interfaceC2328661Fyn2).LIZ;
                            if (((C2328811Fz2) interfaceC2328661Fyn2).LJI < 4 && i4 < charSequence2.length() && charSequence2.charAt(i4) == '>') {
                                return true;
                            }
                            return false;
                        }
                    });
                    c2329111FzW.LIZJ = i2;
                    return c2329111FzW;
                }
                return null;
            }
        });
        map.put(Heading.class, new C2328891FzA());
        map.put(FencedCodeBlock.class, new AbstractC2329211Fzg() { // from class: X.1FzI
            /* JADX WARN: Code restructure failed: missing block: B:22:0x003f, code lost:
            
                if (r3 != (-1)) goto L23;
             */
            @Override // X.InterfaceC2329181Fzd
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.AbstractC2329221Fzh LIZ(X.InterfaceC2328661Fyn r13, X.InterfaceC2329231Fzi r14) {
                /*
                    r12 = this;
                    X.1Fz2 r13 = (X.C2328811Fz2) r13
                    int r8 = r13.LJI
                    r0 = 4
                    r6 = 0
                    if (r8 < r0) goto L9
                    return r6
                L9:
                    int r5 = r13.LJ
                    java.lang.CharSequence r10 = r13.LIZ
                    int r11 = r10.length()
                    r9 = 0
                    r1 = r5
                    r7 = 0
                    r3 = 0
                L15:
                    r4 = 96
                    r2 = 126(0x7e, float:1.77E-43)
                    if (r1 >= r11) goto L2b
                    char r0 = r10.charAt(r1)
                    if (r0 == r4) goto L28
                    if (r0 != r2) goto L2b
                    int r3 = r3 + 1
                L25:
                    int r1 = r1 + 1
                    goto L15
                L28:
                    int r7 = r7 + 1
                    goto L25
                L2b:
                    r0 = 3
                    if (r7 < r0) goto L45
                    if (r3 != 0) goto L45
                    int r3 = r5 + r7
                    int r2 = r10.length()
                L36:
                    r1 = -1
                    if (r3 >= r2) goto L4f
                    char r0 = r10.charAt(r3)
                    if (r0 != r4) goto L42
                    if (r3 == r1) goto L4f
                L41:
                    return r6
                L42:
                    int r3 = r3 + 1
                    goto L36
                L45:
                    if (r3 < r0) goto L41
                    if (r7 != 0) goto L41
                    X.1Fyp r1 = new X.1Fyp
                    r1.<init>(r2, r3, r8)
                    goto L54
                L4f:
                    X.1Fyp r1 = new X.1Fyp
                    r1.<init>(r4, r7, r8)
                L54:
                    r0 = 1
                    X.1FzS[] r0 = new X.InterfaceC2329071FzS[r0]
                    r0[r9] = r1
                    X.1FzW r6 = new X.1FzW
                    r6.<init>(r0)
                    org.commonmark.node.FencedCodeBlock r0 = r1.LIZ
                    int r0 = r0.LJ
                    int r5 = r5 + r0
                    r6.LIZIZ = r5
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2328971FzI.LIZ(X.1Fyn, X.1Fzi):X.1Fzh");
            }
        });
        map.put(HtmlBlock.class, new AbstractC2329211Fzg() { // from class: X.1FzB
            @Override // X.InterfaceC2329181Fzd
            public final AbstractC2329221Fzh LIZ(InterfaceC2328661Fyn interfaceC2328661Fyn, InterfaceC2329231Fzi interfaceC2329231Fzi) {
                C2328811Fz2 c2328811Fz2 = (C2328811Fz2) interfaceC2328661Fyn;
                int i = c2328811Fz2.LJ;
                CharSequence charSequence = c2328811Fz2.LIZ;
                if (c2328811Fz2.LJI < 4 && charSequence.charAt(i) == '<') {
                    int i2 = 1;
                    while (true) {
                        Pattern[] patternArr = C2328911FzC.LJ[i2];
                        Pattern pattern = patternArr[0];
                        Pattern pattern2 = patternArr[1];
                        if (pattern.matcher(charSequence.subSequence(i, charSequence.length())).find()) {
                            C2329111FzW c2329111FzW = new C2329111FzW(new C2328911FzC(pattern2));
                            c2329111FzW.LIZIZ = c2328811Fz2.LIZIZ;
                            return c2329111FzW;
                        }
                        i2++;
                        if (i2 <= 7) {
                            if (i2 == 7 && (((C2329091FzU) interfaceC2329231Fzi).LIZ.LJ() instanceof Paragraph)) {
                                return null;
                            }
                        } else {
                            return null;
                        }
                    }
                } else {
                    return null;
                }
            }
        });
        map.put(ThematicBreak.class, new AbstractC2329211Fzg() { // from class: X.1FzM
            /* JADX WARN: Code restructure failed: missing block: B:28:0x0049, code lost:
            
                if (r3 == 0) goto L29;
             */
            @Override // X.InterfaceC2329181Fzd
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.AbstractC2329221Fzh LIZ(X.InterfaceC2328661Fyn r11, X.InterfaceC2329231Fzi r12) {
                /*
                    r10 = this;
                    r0 = r11
                    X.1Fz2 r0 = (X.C2328811Fz2) r0
                    int r1 = r0.LJI
                    r0 = 4
                    r9 = 0
                    if (r1 < r0) goto La
                    return r9
                La:
                    X.1Fz2 r11 = (X.C2328811Fz2) r11
                    int r8 = r11.LJ
                    java.lang.CharSequence r6 = r11.LIZ
                    int r7 = r6.length()
                    r5 = 0
                    r4 = 0
                    r3 = 0
                    r2 = 0
                L18:
                    r1 = 1
                    if (r8 >= r7) goto L3e
                    char r1 = r6.charAt(r8)
                    r0 = 9
                    if (r1 == r0) goto L35
                    r0 = 32
                    if (r1 == r0) goto L35
                    r0 = 42
                    if (r1 == r0) goto L3b
                    r0 = 45
                    if (r1 == r0) goto L38
                    r0 = 95
                    if (r1 != r0) goto L67
                    int r3 = r3 + 1
                L35:
                    int r8 = r8 + 1
                    goto L18
                L38:
                    int r4 = r4 + 1
                    goto L35
                L3b:
                    int r2 = r2 + 1
                    goto L35
                L3e:
                    r0 = 3
                    if (r4 < r0) goto L60
                    if (r3 != 0) goto L60
                    if (r2 == 0) goto L4b
                L45:
                    if (r2 < r0) goto L67
                    if (r4 != 0) goto L67
                    if (r3 != 0) goto L67
                L4b:
                    X.1FzS[] r2 = new X.InterfaceC2329071FzS[r1]
                    X.1Fz1 r0 = new X.1Fz1
                    r0.<init>()
                    r2[r5] = r0
                    X.1FzW r1 = new X.1FzW
                    r1.<init>(r2)
                    int r0 = r6.length()
                    r1.LIZIZ = r0
                    return r1
                L60:
                    if (r3 < r0) goto L45
                    if (r4 != 0) goto L45
                    if (r2 == 0) goto L4b
                    goto L45
                L67:
                    return r9
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2329011FzM.LIZ(X.1Fyn, X.1Fzi):X.1Fzh");
            }
        });
        map.put(AbstractC2328601Fyh.class, new AbstractC2329211Fzg() { // from class: X.1Fz6
            /* JADX WARN: Code restructure failed: missing block: B:71:0x011d, code lost:
            
                if (r0 == null) goto L72;
             */
            /* JADX WARN: Code restructure failed: missing block: B:72:0x011f, code lost:
            
                r0 = new X.C2329111FzW(r4);
                r0.LIZJ = r3;
             */
            /* JADX WARN: Code restructure failed: missing block: B:73:0x012b, code lost:
            
                return r0;
             */
            /* JADX WARN: Code restructure failed: missing block: B:80:0x0146, code lost:
            
                if (r0 == null) goto L72;
             */
            /* JADX WARN: Code restructure failed: missing block: B:84:0x0152, code lost:
            
                if (r0 != false) goto L72;
             */
            /* JADX WARN: Removed duplicated region for block: B:62:0x00e5  */
            /* JADX WARN: Removed duplicated region for block: B:65:0x00fb  */
            @Override // X.InterfaceC2329181Fzd
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.AbstractC2329221Fzh LIZ(X.InterfaceC2328661Fyn r17, X.InterfaceC2329231Fzi r18) {
                /*
                    Method dump skipped, instructions count: 390
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2328851Fz6.LIZ(X.1Fyn, X.1Fzi):X.1Fzh");
            }
        });
        map.put(C2328561Fyd.class, new AbstractC2329211Fzg() { // from class: X.1FzL
            @Override // X.InterfaceC2329181Fzd
            public final AbstractC2329221Fzh LIZ(InterfaceC2328661Fyn interfaceC2328661Fyn, InterfaceC2329231Fzi interfaceC2329231Fzi) {
                if (((C2328811Fz2) interfaceC2328661Fyn).LJI >= 4) {
                    C2328811Fz2 c2328811Fz2 = (C2328811Fz2) interfaceC2328661Fyn;
                    if (!c2328811Fz2.LJII && !(c2328811Fz2.LJII().LJ() instanceof Paragraph)) {
                        C2329111FzW c2329111FzW = new C2329111FzW(new AbstractC2328741Fyv() { // from class: X.1FzD
                            public final C2328561Fyd LIZ = new C2328561Fyd();
                            public final List<CharSequence> LIZIZ = new ArrayList();

                            @Override // X.InterfaceC2329071FzS
                            public final AbstractC2328551Fyc LJ() {
                                return this.LIZ;
                            }

                            @Override // X.AbstractC2328741Fyv, X.InterfaceC2329071FzS
                            public final void LJI() {
                                int i;
                                int size = ((ArrayList) this.LIZIZ).size() - 1;
                                while (true) {
                                    if (size >= 0) {
                                        CharSequence charSequence = (CharSequence) ((ArrayList) this.LIZIZ).get(size);
                                        int length = charSequence.length();
                                        int i2 = 0;
                                        while (true) {
                                            if (i2 >= length) {
                                                break;
                                            }
                                            char cCharAt = charSequence.charAt(i2);
                                            if (cCharAt != ' ') {
                                                switch (cCharAt) {
                                                    case '\t':
                                                    case '\n':
                                                    case 11:
                                                    case '\f':
                                                    case '\r':
                                                        break;
                                                    default:
                                                        if (i2 == -1) {
                                                            break;
                                                        } else {
                                                            break;
                                                        }
                                                }
                                            }
                                            i2++;
                                        }
                                        size--;
                                    }
                                }
                                StringBuilder sb = new StringBuilder();
                                for (i = 0; i < size + 1; i++) {
                                    sb.append((CharSequence) ((ArrayList) this.LIZIZ).get(i));
                                    sb.append('\n');
                                }
                                this.LIZ.LIZLLL = sb.toString();
                            }

                            @Override // X.AbstractC2328741Fyv, X.InterfaceC2329071FzS
                            public final void LJFF(CharSequence charSequence) {
                                ((ArrayList) this.LIZIZ).add(charSequence);
                            }

                            @Override // X.InterfaceC2329071FzS
                            public final C2329171Fzc LIZ(InterfaceC2328661Fyn interfaceC2328661Fyn2) {
                                C2328811Fz2 c2328811Fz22 = (C2328811Fz2) interfaceC2328661Fyn2;
                                if (c2328811Fz22.LJI >= 4) {
                                    return new C2329161Fzb(-1, c2328811Fz22.LIZJ + 4, false);
                                }
                                if (c2328811Fz22.LJII) {
                                    return C2329171Fzc.LIZ(c2328811Fz22.LJ);
                                }
                                return null;
                            }
                        });
                        c2329111FzW.LIZJ = c2328811Fz2.LIZJ + 4;
                        return c2329111FzW;
                    }
                    return null;
                }
                return null;
            }
        });
        LJIIZILJ = Collections.unmodifiableMap(map);
    }

    public final void LJFF(List<InterfaceC2329071FzS> list) {
        ArrayList arrayList = (ArrayList) list;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size >= 0) {
                LJ((InterfaceC2329071FzS) arrayList.get(size));
            } else {
                return;
            }
        }
    }

    public final void LJIIJ(int i) {
        int i2 = this.LJ;
        if (i >= i2) {
            this.LIZIZ = i2;
            this.LIZJ = this.LJFF;
        }
        int length = this.LIZ.length();
        while (true) {
            int i3 = this.LIZIZ;
            if (i3 >= i || i3 == length) {
                break;
            } else {
                LIZLLL();
            }
        }
        this.LIZLLL = false;
    }

    public final void LIZ(InterfaceC2329071FzS interfaceC2329071FzS) {
        while (!LJII().LIZLLL(interfaceC2329071FzS.LJ())) {
            LJ(LJII());
        }
        LJII().LJ().appendChild(interfaceC2329071FzS.LJ());
        ((ArrayList) this.LJIILJJIL).add(interfaceC2329071FzS);
        this.LJIILL.add(interfaceC2329071FzS);
    }

    public final void LJ(InterfaceC2329071FzS interfaceC2329071FzS) {
        if (LJII() == interfaceC2329071FzS) {
            ((ArrayList) this.LJIILJJIL).remove(r1.size() - 1);
        }
        if (interfaceC2329071FzS instanceof C2328821Fz3) {
            LIZIZ((C2328821Fz3) interfaceC2329071FzS);
        }
        interfaceC2329071FzS.LJI();
    }

    public final void LJIIIZ(int i) {
        int i2;
        int i3 = this.LJFF;
        if (i >= i3) {
            this.LIZIZ = this.LJ;
            this.LIZJ = i3;
        }
        int length = this.LIZ.length();
        while (true) {
            i2 = this.LIZJ;
            if (i2 >= i || this.LIZIZ == length) {
                break;
            } else {
                LIZLLL();
            }
        }
        if (i2 > i) {
            this.LIZIZ--;
            this.LIZJ = i;
            this.LIZLLL = true;
            return;
        }
        this.LIZLLL = false;
    }

    public final void LIZIZ(C2328821Fz3 c2328821Fz3) {
        LinkReferenceDefinitionParser linkReferenceDefinitionParser = c2328821Fz3.LIZIZ;
        linkReferenceDefinitionParser.LIZ();
        Iterator it = ((ArrayList) linkReferenceDefinitionParser.LIZJ).iterator();
        while (it.hasNext()) {
            C2328541Fyb c2328541Fyb = (C2328541Fyb) it.next();
            Paragraph paragraph = c2328821Fz3.LIZ;
            paragraph.getClass();
            c2328541Fyb.LJFF();
            Node node = paragraph.prev;
            c2328541Fyb.prev = node;
            if (node != null) {
                node.LIZIZ = c2328541Fyb;
            }
            c2328541Fyb.LIZIZ = paragraph;
            paragraph.prev = c2328541Fyb;
            Node node2 = paragraph.LIZ;
            c2328541Fyb.LIZ = node2;
            if (c2328541Fyb.prev == null) {
                node2.firstChild = c2328541Fyb;
            }
            String str = c2328541Fyb.LIZLLL;
            if (!this.LJIIL.containsKey(str)) {
                this.LJIIL.put(str, c2328541Fyb);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x011e, code lost:
    
        r6 = (X.C2329111FzW) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0120, code lost:
    
        if (r6 == null) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0122, code lost:
    
        if (r8 != false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0124, code lost:
    
        LJFF(r4);
        r8 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0128, code lost:
    
        r0 = r6.LIZIZ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x012a, code lost:
    
        if (r0 == (-1)) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x012c, code lost:
    
        LJIIJ(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0131, code lost:
    
        if (r6.LIZLLL == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0133, code lost:
    
        r2 = LJII();
        ((java.util.ArrayList) r9.LJIILJJIL).remove(r1.size() - 1);
        r9.LJIILL.remove(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x014b, code lost:
    
        if ((r2 instanceof X.C2328821Fz3) == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x014d, code lost:
    
        LIZIZ((X.C2328821Fz3) r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0153, code lost:
    
        r2.LJ().LJFF();
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x015a, code lost:
    
        r2 = r6.LIZ;
        r1 = r2.length;
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x015e, code lost:
    
        if (r0 >= r1) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0160, code lost:
    
        r3 = r2[r0];
        LIZ(r3);
        r7 = r3.isContainer();
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x016c, code lost:
    
        r0 = r6.LIZJ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x016e, code lost:
    
        if (r0 == (-1)) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0170, code lost:
    
        LJIIIZ(r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(java.lang.CharSequence r10) {
        /*
            Method dump skipped, instructions count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2328811Fz2.LJIIIIZZ(java.lang.CharSequence):void");
    }

    public C2328811Fz2(List<InterfaceC2329181Fzd> list, InterfaceC2328421FyP interfaceC2328421FyP, List<InterfaceC2328361FyJ> list2, InterfaceC2328781Fyz interfaceC2328781Fyz) {
        ArrayList arrayList = new ArrayList();
        this.LJIILJJIL = arrayList;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.LJIILL = linkedHashSet;
        this.LJIIIIZZ = list;
        this.LJIIIZ = interfaceC2328421FyP;
        this.LJIIJ = list2;
        this.LJIILIIL = interfaceC2328781Fyz;
        C2328671Fyo c2328671Fyo = new C2328671Fyo();
        this.LJIIJJI = c2328671Fyo;
        arrayList.add(c2328671Fyo);
        linkedHashSet.add(c2328671Fyo);
    }
}
