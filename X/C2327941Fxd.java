package X;

import io.noties.markwon.html.jsoup.parser.Token;

/* renamed from: X.1Fxd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2327941Fxd extends Token {
    public final StringBuilder LIZIZ;
    public final StringBuilder LIZJ;
    public final StringBuilder LIZLLL;

    @Override // io.noties.markwon.html.jsoup.parser.Token
    public final Token LIZ() {
        Token.LIZIZ(this.LIZIZ);
        Token.LIZIZ(this.LIZJ);
        Token.LIZIZ(this.LIZLLL);
        return this;
    }

    public C2327941Fxd() {
        super(Token.TokenType.Doctype);
        this.LIZIZ = new StringBuilder();
        this.LIZJ = new StringBuilder();
        this.LIZLLL = new StringBuilder();
    }
}
