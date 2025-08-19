package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0wVC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1787310wVC {
    public int LIZ;
    public byte[] LIZIZ;
    public int[] LIZJ;
    public long LIZLLL;
    public long LJ;
    public boolean LJFF;
    public boolean LJI;

    public final boolean LIZ() {
        int i = this.LIZ;
        if (i == 17) {
            int[] iArr = this.LIZJ;
            if (iArr != null && iArr.length == 3) {
                return true;
            }
            return false;
        }
        if (i != 16 && i != 14 && i != 15) {
            if (this.LIZIZ != null) {
                return true;
            }
            return false;
        }
        int[] iArr2 = this.LIZJ;
        if (iArr2 != null && iArr2.length > 0) {
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Format: ");
        sb.append(this.LIZ);
        sb.append("; PTS: ");
        sb.append(this.LIZLLL);
        sb.append("; DTS: ");
        sb.append(this.LJ);
        sb.append("; isEOF: ");
        sb.append(this.LJI);
        sb.append("; isKeyFrame: ");
        sb.append(this.LJFF);
        return StringBuilderCache.release(sb);
    }
}
