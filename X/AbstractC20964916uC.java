package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.16uC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC20964916uC {
    public final boolean LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final int LJ;

    public abstract String LIZ();

    public final String toString() {
        if (this.LIZ && C20964416u7.LJI(this.LIZIZ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TeamPk");
            sb.append(LIZ());
            return StringBuilderCache.release(sb);
        }
        return LIZ();
    }

    public AbstractC20964916uC(boolean z, boolean z2, boolean z3, int i, int i2) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = i2;
    }

    public /* synthetic */ AbstractC20964916uC(boolean z, int i, boolean z2, boolean z3, int i2, int i3) {
        this(z, (i3 & 4) != 0 ? false : z2, (i3 & 8) != 0 ? false : z3, i, (i3 & 16) != 0 ? 0 : i2);
    }
}
