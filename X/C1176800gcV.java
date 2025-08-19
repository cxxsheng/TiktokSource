package X;

import android.graphics.drawable.Drawable;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gcV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1176800gcV {
    public final Drawable LIZ;
    public Drawable LIZIZ;
    public Drawable LIZJ;
    public Drawable LIZLLL;
    public Drawable LJ;
    public final Drawable LJFF;
    public final boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1176800gcV)) {
            return false;
        }
        C1176800gcV c1176800gcV = (C1176800gcV) obj;
        return Intrinsics.areEqual(this.LIZ, c1176800gcV.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1176800gcV.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1176800gcV.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1176800gcV.LIZLLL) && Intrinsics.areEqual(this.LJ, c1176800gcV.LJ) && Intrinsics.areEqual(this.LJFF, c1176800gcV.LJFF) && this.LJI == c1176800gcV.LJI;
    }

    public final int hashCode() {
        Drawable drawable = this.LIZ;
        int iHashCode = (drawable == null ? 0 : drawable.hashCode()) * 31;
        Drawable drawable2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (drawable2 == null ? 0 : drawable2.hashCode())) * 31;
        Drawable drawable3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (drawable3 == null ? 0 : drawable3.hashCode())) * 31;
        Drawable drawable4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (drawable4 == null ? 0 : drawable4.hashCode())) * 31;
        Drawable drawable5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (drawable5 == null ? 0 : drawable5.hashCode())) * 31;
        Drawable drawable6 = this.LJFF;
        return ((iHashCode5 + (drawable6 != null ? drawable6.hashCode() : 0)) * 31) + (this.LJI ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EdgePropertyContainer(searchBarBg=");
        sb.append(this.LIZ);
        sb.append(", searchIconDrawable=");
        sb.append(this.LIZIZ);
        sb.append(", btnClearDrawable=");
        sb.append(this.LIZJ);
        sb.append(", btnScanDrawable=");
        sb.append(this.LIZLLL);
        sb.append(", inputContainerDrawable=");
        sb.append(this.LJ);
        sb.append(", searchBackDrawable=");
        sb.append(this.LJFF);
        sb.append(", isOrigin=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1176800gcV() {
        this(null, null, null, null, null, null, false);
    }

    public C1176800gcV(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6, boolean z) {
        this.LIZ = drawable;
        this.LIZIZ = drawable2;
        this.LIZJ = drawable3;
        this.LIZLLL = drawable4;
        this.LJ = drawable5;
        this.LJFF = drawable6;
        this.LJI = z;
    }
}
