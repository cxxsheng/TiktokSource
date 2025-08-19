package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.1HnK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2372511HnK {
    public static final C2372511HnK LJ = new C2372511HnK();
    public final char LIZ = '0';
    public final char LIZIZ = '+';
    public final char LIZJ = '-';
    public final char LIZLLL = '.';

    public final int hashCode() {
        return this.LIZ + this.LIZIZ + this.LIZJ + this.LIZLLL;
    }

    static {
        new ConcurrentHashMap(16, 0.75f, 2);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DecimalStyle[");
        sb.append(this.LIZ);
        sb.append(this.LIZIZ);
        sb.append(this.LIZJ);
        sb.append(this.LIZLLL);
        sb.append("]");
        return StringBuilderCache.release(sb);
    }

    public final String LIZ(String str) {
        char c = this.LIZ;
        if (c == '0') {
            return str;
        }
        int i = c - '0';
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            charArray[i2] = (char) (charArray[i2] + i);
        }
        return new String(charArray);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2372511HnK)) {
            return false;
        }
        C2372511HnK c2372511HnK = (C2372511HnK) obj;
        if (this.LIZ == c2372511HnK.LIZ && this.LIZIZ == c2372511HnK.LIZIZ && this.LIZJ == c2372511HnK.LIZJ && this.LIZLLL == c2372511HnK.LIZLLL) {
            return true;
        }
        return false;
    }
}
