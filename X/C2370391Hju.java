package X;

import android.graphics.Rect;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Hju, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2370391Hju {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public String LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append("  ");
        sb.append(this.LIZJ);
        sb.append("  ");
        sb.append(this.LIZLLL);
        sb.append("  ");
        sb.append(this.LIZIZ);
        sb.append(" ");
        sb.append(this.LJ);
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ(C2370391Hju c2370391Hju, float f) {
        int i = this.LIZJ;
        int i2 = c2370391Hju.LIZ;
        if (i >= i2) {
            int i3 = this.LIZ;
            int i4 = c2370391Hju.LIZJ;
            if (i3 <= i4) {
                int i5 = this.LIZIZ;
                int i6 = c2370391Hju.LIZLLL;
                if (i5 <= i6) {
                    int i7 = this.LIZLLL;
                    int i8 = c2370391Hju.LIZIZ;
                    if (i7 >= i8) {
                        int i9 = i4 - i2;
                        int i10 = i6 - i8;
                        new Rect(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL).intersect(new Rect(c2370391Hju.LIZ, c2370391Hju.LIZIZ, c2370391Hju.LIZJ, c2370391Hju.LIZLLL));
                        if (r7.height() * r7.width() < i10 * i9 * f) {
                            return false;
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
