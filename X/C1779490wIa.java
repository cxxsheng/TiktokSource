package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0wIa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1779490wIa {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public int LJ = -1;

    public final boolean LIZ() {
        int i = this.LJ;
        if (i != -1 && this.LIZJ == (i % 3) * 3) {
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJ);
        sb.append("|");
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }

    public C1779490wIa(int i, int i2, int i3, int i4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
    }
}
