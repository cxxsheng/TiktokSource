package X;

import io.noties.markwon.html.jsoup.parser.Token;

/* renamed from: X.1FxQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public /* synthetic */ class C2327811FxQ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[Token.TokenType.values().length];
        LIZ = iArr;
        try {
            iArr[Token.TokenType.StartTag.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            LIZ[Token.TokenType.EndTag.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            LIZ[Token.TokenType.Character.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
