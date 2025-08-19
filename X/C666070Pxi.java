package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pxi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C666070Pxi {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final C666190Pxu LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C666070Pxi)) {
            return false;
        }
        C666070Pxi c666070Pxi = (C666070Pxi) obj;
        return this.LIZ == c666070Pxi.LIZ && this.LIZIZ == c666070Pxi.LIZIZ && this.LIZJ == c666070Pxi.LIZJ && this.LIZLLL == c666070Pxi.LIZLLL && this.LJ == c666070Pxi.LJ && Intrinsics.areEqual(this.LJFF, c666070Pxi.LJFF);
    }

    public final int hashCode() {
        int i = ((((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        C666190Pxu c666190Pxu = this.LJFF;
        return i + (c666190Pxu == null ? 0 : c666190Pxu.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DynamicSeatItemFrameInfo(position=");
        sb.append(this.LIZ);
        sb.append(", x=");
        sb.append(this.LIZIZ);
        sb.append(", y=");
        sb.append(this.LIZJ);
        sb.append(", width=");
        sb.append(this.LIZLLL);
        sb.append(", height=");
        sb.append(this.LJ);
        sb.append(", avatar=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C666070Pxi(int i, int i2, int i3, int i4, int i5, C666190Pxu c666190Pxu) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = c666190Pxu;
    }
}
