package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0ppx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1531100ppx {
    public C1530850ppY LIZ;
    public C1531080ppv LIZIZ;
    public final int LIZJ;

    public final String toString() {
        Integer numValueOf;
        byte[] bArrLIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Meta(buffer_size=");
        C1531080ppv c1531080ppv = this.LIZIZ;
        Integer numValueOf2 = null;
        if (c1531080ppv != null && (bArrLIZIZ = c1531080ppv.LIZIZ()) != null) {
            numValueOf = Integer.valueOf(bArrLIZIZ.length);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", buffer_pos=");
        C1531080ppv c1531080ppv2 = this.LIZIZ;
        if (c1531080ppv2 != null) {
            numValueOf2 = Integer.valueOf(c1531080ppv2.LIZJ());
        }
        sb.append(numValueOf2);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1531100ppx(int i, C1530850ppY c1530850ppY) {
        this.LIZJ = i;
        this.LIZ = c1530850ppY;
        this.LIZIZ = new C1531080ppv(i, c1530850ppY);
    }
}
