package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import io.noties.markwon.html.jsoup.parser.ParseErrorList;
import io.noties.markwon.html.jsoup.parser.Token;
import io.noties.markwon.html.jsoup.parser.TokeniserState;
import java.util.Arrays;

/* renamed from: X.1Fzj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2329241Fzj {
    public static final char[] LJIIZILJ;
    public static final int[] LJIJ = {8364, 129, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, 143, 144, AVMDLDataLoader.KeyIsLoaderFactoryP2PLevel, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};
    public final C2329251Fzk LIZ;
    public final ParseErrorList LIZIZ;
    public Token LIZLLL;
    public boolean LJ;
    public String LJFF;
    public AbstractC2327951Fxe LJIIIIZZ;
    public String LJIILJJIL;
    public TokeniserState LIZJ = TokeniserState.Data;
    public final StringBuilder LJI = new StringBuilder(1024);
    public final StringBuilder LJII = new StringBuilder(1024);
    public final C2327841FxT LJIIIZ = new AbstractC2327951Fxe() { // from class: X.1FxT
        @Override // X.AbstractC2327951Fxe, io.noties.markwon.html.jsoup.parser.Token
        public final /* bridge */ /* synthetic */ Token LIZ() {
            LJIIIZ();
            return this;
        }

        {
            Token.TokenType tokenType = Token.TokenType.StartTag;
            this.LJIIIZ = new C2272321Dq7();
        }

        @Override // X.AbstractC2327951Fxe
        public final AbstractC2327951Fxe LJIIIZ() {
            super.LJIIIZ();
            this.LJIIIZ = new C2272321Dq7();
            return this;
        }

        public final String toString() {
            C2272321Dq7 c2272321Dq7 = this.LJIIIZ;
            if (c2272321Dq7 != null && c2272321Dq7.a > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("<");
                sb.append(LJII());
                sb.append(" ");
                sb.append(this.LJIIIZ.toString());
                sb.append(">");
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("<");
            sb2.append(LJII());
            sb2.append(">");
            return StringBuilderCache.release(sb2);
        }
    };
    public final C2327851FxU LJIIJ = new AbstractC2327951Fxe() { // from class: X.1FxU
        {
            Token.TokenType tokenType = Token.TokenType.EndTag;
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("</");
            sb.append(LJII());
            sb.append(">");
            return StringBuilderCache.release(sb);
        }
    };
    public final C2327821FxR LJIIJJI = new C2327821FxR();
    public final C2327941Fxd LJIIL = new C2327941Fxd();
    public final C2327931Fxc LJIILIIL = new C2327931Fxc();
    public final int[] LJIILL = new int[1];
    public final int[] LJIILLIIL = new int[2];

    public final void LJ() {
        Token.LIZIZ(this.LJII);
    }

    public final void LJIIIIZZ() {
        LJI(this.LJIILIIL);
    }

    public final void LJIIIZ() {
        LJI(this.LJIIL);
    }

    public final void LJIIJ() {
        AbstractC2327951Fxe abstractC2327951Fxe = this.LJIIIIZZ;
        if (abstractC2327951Fxe.LIZLLL != null) {
            abstractC2327951Fxe.LJIIIIZZ();
        }
        LJI(this.LJIIIIZZ);
    }

    public final boolean LJIILIIL() {
        if (this.LJIILJJIL != null && this.LJIIIIZZ.LJII().equalsIgnoreCase(this.LJIILJJIL)) {
            return true;
        }
        return false;
    }

    public final Token LJIILJJIL() {
        while (!this.LJ) {
            this.LIZJ.read(this, this.LIZ);
        }
        if (this.LJI.length() > 0) {
            String string = this.LJI.toString();
            StringBuilder sb = this.LJI;
            sb.delete(0, sb.length());
            this.LJFF = null;
            C2327821FxR c2327821FxR = this.LJIIJJI;
            c2327821FxR.LIZIZ = string;
            return c2327821FxR;
        }
        String str = this.LJFF;
        if (str != null) {
            C2327821FxR c2327821FxR2 = this.LJIIJJI;
            c2327821FxR2.LIZIZ = str;
            this.LJFF = null;
            return c2327821FxR2;
        }
        this.LJ = false;
        return this.LIZLLL;
    }

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        LJIIZILJ = cArr;
        Arrays.sort(cArr);
    }

    public final void LIZ(TokeniserState tokeniserState) {
        this.LIZ.LIZ();
        this.LIZJ = tokeniserState;
    }

    public final void LJFF(char c) {
        LJII(String.valueOf(c));
    }

    public final AbstractC2327951Fxe LIZLLL(boolean z) {
        AbstractC2327951Fxe abstractC2327951Fxe;
        if (z) {
            abstractC2327951Fxe = this.LJIIIZ;
            abstractC2327951Fxe.LJIIIZ();
        } else {
            abstractC2327951Fxe = this.LJIIJ;
            abstractC2327951Fxe.LJIIIZ();
        }
        this.LJIIIIZZ = abstractC2327951Fxe;
        return abstractC2327951Fxe;
    }

    public final void LJII(String str) {
        if (this.LJFF == null) {
            this.LJFF = str;
            return;
        }
        if (this.LJI.length() == 0) {
            this.LJI.append(this.LJFF);
        }
        this.LJI.append(str);
    }

    public final void LIZIZ(String str) {
        if (this.LIZIZ.canAddError()) {
            ParseErrorList parseErrorList = this.LIZIZ;
            C2329251Fzk c2329251Fzk = this.LIZ;
            parseErrorList.add(new C2048907tc(c2329251Fzk.LJFF + c2329251Fzk.LJ, "Invalid character reference: %s", str));
        }
    }

    public final void LJIIJJI(TokeniserState tokeniserState) {
        if (this.LIZIZ.canAddError()) {
            ParseErrorList parseErrorList = this.LIZIZ;
            C2329251Fzk c2329251Fzk = this.LIZ;
            parseErrorList.add(new C2048907tc(c2329251Fzk.LJFF + c2329251Fzk.LJ, "Unexpectedly reached end of file (EOF) in input state [%s]", tokeniserState));
        }
    }

    public final void LJIIL(TokeniserState tokeniserState) {
        if (this.LIZIZ.canAddError()) {
            ParseErrorList parseErrorList = this.LIZIZ;
            C2329251Fzk c2329251Fzk = this.LIZ;
            parseErrorList.add(new C2048907tc(c2329251Fzk.LJFF + c2329251Fzk.LJ, "Unexpected character '%s' in input state [%s]", Character.valueOf(c2329251Fzk.LJIIIIZZ()), tokeniserState));
        }
    }

    public final void LJI(Token token) {
        if (!this.LJ) {
            this.LIZLLL = token;
            this.LJ = true;
            Token.TokenType tokenType = token.LIZ;
            if (tokenType == Token.TokenType.StartTag) {
                this.LJIILJJIL = ((AbstractC2327951Fxe) token).LIZIZ;
                return;
            }
            if (tokenType != Token.TokenType.EndTag || ((AbstractC2327951Fxe) token).LJIIIZ == null || !this.LIZIZ.canAddError()) {
                return;
            }
            ParseErrorList parseErrorList = this.LIZIZ;
            C2329251Fzk c2329251Fzk = this.LIZ;
            parseErrorList.add(new C2048907tc(c2329251Fzk.LJFF + c2329251Fzk.LJ));
            return;
        }
        throw new IllegalArgumentException("There is an unread token pending!");
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.1FxT] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.1FxU] */
    public C2329241Fzj(C2329251Fzk c2329251Fzk, ParseErrorList parseErrorList) {
        this.LIZ = c2329251Fzk;
        this.LIZIZ = parseErrorList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x01b6, code lost:
    
        if (r15.LIZ.LJIILIIL('=', '-', '_') == false) goto L119;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int[] LIZJ(java.lang.Character r16, boolean r17) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 541
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2329241Fzj.LIZJ(java.lang.Character, boolean):int[]");
    }
}
