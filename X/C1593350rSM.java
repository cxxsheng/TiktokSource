package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0rSM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1593350rSM {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public C1593350rSM() {
        this(0, 0, 7);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WidthInfo(width=");
        sb.append(this.LIZ);
        sb.append(", leftMargin=");
        sb.append(this.LIZIZ);
        sb.append(", rightMargin=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1593350rSM(int i, int i2, int i3) {
        int i4;
        i = (i3 & 1) != 0 ? -10086 : i;
        if ((i3 & 2) != 0) {
            i4 = -10086;
        } else {
            i4 = 0;
        }
        i2 = (i3 & 4) != 0 ? -10086 : i2;
        this.LIZ = i;
        this.LIZIZ = i4;
        this.LIZJ = i2;
    }
}
