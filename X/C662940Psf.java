package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Psf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C662940Psf extends AbstractC664820Pvh {
    public final boolean LJIIJ;
    public final boolean LJIIJJI;
    public final int LJIIL;
    public final boolean LJIILIIL;
    public final boolean LJIILJJIL;
    public final C663070Pss LJIILL;
    public final C664300Pur LJIILLIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C662940Psf)) {
            return false;
        }
        C662940Psf c662940Psf = (C662940Psf) obj;
        return this.LJIIJ == c662940Psf.LJIIJ && this.LJIIJJI == c662940Psf.LJIIJJI && this.LJIIL == c662940Psf.LJIIL && this.LJIILIIL == c662940Psf.LJIILIIL && this.LJIILJJIL == c662940Psf.LJIILJJIL && Intrinsics.areEqual(this.LJIILL, c662940Psf.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c662940Psf.LJIILLIIL);
    }

    public final int hashCode() {
        int i = (((((((((this.LJIIJ ? 1231 : 1237) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31) + this.LJIIL) * 31) + (this.LJIILIIL ? 1231 : 1237)) * 31) + (this.LJIILJJIL ? 1231 : 1237)) * 31;
        C663070Pss c663070Pss = this.LJIILL;
        int iHashCode = (i + (c663070Pss == null ? 0 : c663070Pss.hashCode())) * 31;
        C664300Pur c664300Pur = this.LJIILLIIL;
        return iHashCode + (c664300Pur != null ? c664300Pur.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FoldButtonData(clickable=");
        sb.append(this.LJIIJ);
        sb.append(", isMicSeatFold=");
        sb.append(this.LJIIJJI);
        sb.append(", guestCount=");
        sb.append(this.LJIIL);
        sb.append(", seatFoldShow=");
        sb.append(this.LJIILIIL);
        sb.append(", lastEmptyShow=");
        sb.append(this.LJIILJJIL);
        sb.append(", emptyItemData=");
        sb.append(this.LJIILL);
        sb.append(", firstItemData=");
        sb.append(this.LJIILLIIL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C662940Psf(boolean z, boolean z2, int i, boolean z3, boolean z4, C663070Pss c663070Pss, C664300Pur c664300Pur) {
        this.LJIIJ = z;
        this.LJIIJJI = z2;
        this.LJIIL = i;
        this.LJIILIIL = z3;
        this.LJIILJJIL = z4;
        this.LJIILL = c663070Pss;
        this.LJIILLIIL = c664300Pur;
    }
}
