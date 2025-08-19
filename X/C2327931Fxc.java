package X;

import com.bytedance.memoryx.StringBuilderCache;
import io.noties.markwon.html.jsoup.parser.Token;

/* renamed from: X.1Fxc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2327931Fxc extends Token {
    public final StringBuilder LIZIZ;

    @Override // io.noties.markwon.html.jsoup.parser.Token
    public final Token LIZ() {
        Token.LIZIZ(this.LIZIZ);
        return this;
    }

    public C2327931Fxc() {
        super(Token.TokenType.Comment);
        this.LIZIZ = new StringBuilder();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("<!--");
        sb.append(this.LIZIZ.toString());
        sb.append("-->");
        return StringBuilderCache.release(sb);
    }
}
