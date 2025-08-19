package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Hr2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2374811Hr2 implements InterfaceC2374831Hr4 {
    public final char a;

    public final String toString() {
        if (this.a == '\'') {
            return "''";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("'");
        sb.append(this.a);
        sb.append("'");
        return StringBuilderCache.release(sb);
    }

    public C2374811Hr2(char c) {
        this.a = c;
    }

    @Override // X.InterfaceC2374831Hr4
    public final boolean format(C2375041HrP c2375041HrP, StringBuilder sb) {
        sb.append(this.a);
        return true;
    }

    @Override // X.InterfaceC2374831Hr4
    public final int parse(C2374881Hr9 c2374881Hr9, CharSequence charSequence, int i) {
        if (i == charSequence.length()) {
            return ~i;
        }
        char cCharAt = charSequence.charAt(i);
        if (cCharAt != this.a && (c2374881Hr9.LIZIZ || (Character.toUpperCase(cCharAt) != Character.toUpperCase(this.a) && Character.toLowerCase(cCharAt) != Character.toLowerCase(this.a)))) {
            return ~i;
        }
        return i + 1;
    }
}
