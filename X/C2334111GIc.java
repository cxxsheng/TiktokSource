package X;

import com.bytedance.locallife.tempo2.expr.api.error.TempoExprException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GIc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2334111GIc {
    public final String LIZ;
    public int LIZIZ;
    public int LIZJ;

    public final char LIZ() {
        if (this.LIZJ >= this.LIZ.length()) {
            return (char) 65535;
        }
        String str = this.LIZ;
        int i = this.LIZJ;
        this.LIZJ = i + 1;
        return str.charAt(i);
    }

    public final char LIZLLL() {
        if (this.LIZJ >= this.LIZ.length()) {
            return (char) 65535;
        }
        return this.LIZ.charAt(this.LIZJ);
    }

    public C2334111GIc(String expr) {
        Intrinsics.checkNotNullParameter(expr, "expr");
        this.LIZ = expr;
    }

    public final boolean LIZIZ(char c) {
        if (LIZLLL() == c) {
            LIZ();
            return true;
        }
        return false;
    }

    public final C1ITH LIZJ(boolean z) {
        int i;
        boolean z2 = !z;
        while (true) {
            char cLIZLLL = LIZLLL();
            if ('0' > cLIZLLL || cLIZLLL >= ':') {
                break;
            }
            LIZ();
        }
        char cLIZLLL2 = LIZLLL();
        if (!z) {
            if (cLIZLLL2 == '.') {
                LIZ();
                while (true) {
                    char cLIZLLL3 = LIZLLL();
                    if ('0' > cLIZLLL3 || cLIZLLL3 >= ':') {
                        break;
                    }
                    LIZ();
                }
                z2 = false;
            }
            cLIZLLL2 = LIZLLL();
        }
        if (cLIZLLL2 != 'E' && cLIZLLL2 != 'e') {
            if (z2) {
                i = 31;
            }
            String str = this.LIZ;
            int i2 = this.LIZIZ;
            int i3 = this.LIZJ;
            Intrinsics.checkNotNull(str, "null cannot be cast to non-null type java.lang.String");
            String strSubstring = str.substring(i2, i3);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return new C1ITH(i, strSubstring);
        }
        LIZ();
        char cLIZLLL4 = LIZLLL();
        if (cLIZLLL4 == '+' || cLIZLLL4 == '-') {
            LIZ();
        }
        char cLIZLLL5 = LIZLLL();
        if ('0' > cLIZLLL5 || cLIZLLL5 >= ':') {
            throw new TempoExprException("lexer_invalid_number", "科学计数法e后续必须跟随一个数字");
        }
        while (true) {
            char cLIZLLL6 = LIZLLL();
            if ('0' > cLIZLLL6 || cLIZLLL6 >= ':') {
                break;
            }
            LIZ();
        }
        i = 2;
        String str2 = this.LIZ;
        int i22 = this.LIZIZ;
        int i32 = this.LIZJ;
        Intrinsics.checkNotNull(str2, "null cannot be cast to non-null type java.lang.String");
        String strSubstring2 = str2.substring(i22, i32);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
        return new C1ITH(i, strSubstring2);
    }
}
