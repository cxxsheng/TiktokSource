package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EtI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2299771EtI {
    public final int LIZ;
    public final int LIZIZ;
    public final Integer LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2299771EtI)) {
            return false;
        }
        C2299771EtI c2299771EtI = (C2299771EtI) obj;
        return this.LIZ == c2299771EtI.LIZ && this.LIZIZ == c2299771EtI.LIZIZ && Intrinsics.areEqual(this.LIZJ, c2299771EtI.LIZJ) && this.LIZLLL == c2299771EtI.LIZLLL && this.LJ == c2299771EtI.LJ && this.LJFF == c2299771EtI.LJFF && this.LJI == c2299771EtI.LJI && this.LJII == c2299771EtI.LJII;
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        Integer num = this.LIZJ;
        return ((((((((((i + (num == null ? 0 : num.hashCode())) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CodeBlockTitleStyleConfig(titleVerticalPadding=");
        sb.append(this.LIZ);
        sb.append(", copyButton=");
        sb.append(this.LIZIZ);
        sb.append(", fullScreenButton=");
        sb.append(this.LIZJ);
        sb.append(", copyButtonPaddingEnd=");
        sb.append(this.LIZLLL);
        sb.append(", copyButtonPaddingStart=");
        sb.append(this.LJ);
        sb.append(", fullScreenButtonPaddingEnd=");
        sb.append(this.LJFF);
        sb.append(", fullScreenButtonPaddingStart=");
        sb.append(this.LJI);
        sb.append(", titlePaddingEnd=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2299771EtI(int i, int i2, Integer num, int i3, int i4, int i5, int i6, int i7) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = num;
        this.LIZLLL = i3;
        this.LJ = i4;
        this.LJFF = i5;
        this.LJI = i6;
        this.LJII = i7;
    }
}
