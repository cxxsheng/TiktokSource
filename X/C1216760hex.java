package X;

import android.graphics.drawable.Drawable;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hex, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1216760hex {
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public Integer LJ;
    public Integer LJFF;
    public Integer LJI;
    public Drawable LJII;
    public Drawable LJIIIIZZ;

    public C1216760hex() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1216760hex)) {
            return false;
        }
        C1216760hex c1216760hex = (C1216760hex) obj;
        return this.LIZ == c1216760hex.LIZ && this.LIZIZ == c1216760hex.LIZIZ && this.LIZJ == c1216760hex.LIZJ && this.LIZLLL == c1216760hex.LIZLLL && Intrinsics.areEqual(this.LJ, c1216760hex.LJ) && Intrinsics.areEqual(this.LJFF, c1216760hex.LJFF) && Intrinsics.areEqual(this.LJI, c1216760hex.LJI) && Intrinsics.areEqual(this.LJII, c1216760hex.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1216760hex.LJIIIIZZ);
    }

    public final int hashCode() {
        int i = (((((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        Integer num = this.LJ;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJFF;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJI;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Drawable drawable = this.LJII;
        int iHashCode4 = (iHashCode3 + (drawable == null ? 0 : drawable.hashCode())) * 31;
        Drawable drawable2 = this.LJIIIIZZ;
        return iHashCode4 + (drawable2 != null ? drawable2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DecorationInfo(topPositionInParent=");
        sb.append(this.LIZ);
        sb.append(", bottomPositionInParent=");
        sb.append(this.LIZIZ);
        sb.append(", shouldShowBottom=");
        sb.append(this.LIZJ);
        sb.append(", shouldShowTop=");
        sb.append(this.LIZLLL);
        sb.append(", top=");
        sb.append(this.LJ);
        sb.append(", bottom=");
        sb.append(this.LJFF);
        sb.append(", endTranslationY=");
        sb.append(this.LJI);
        sb.append(", beginDrawable=");
        sb.append(this.LJII);
        sb.append(", endDrawable=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ() {
        this.LJ = null;
        this.LJFF = null;
        this.LIZ = false;
        this.LIZIZ = false;
        this.LIZJ = true;
        this.LIZLLL = true;
        this.LJI = null;
    }

    public C1216760hex(int i) {
        this.LIZ = false;
        this.LIZIZ = false;
        this.LIZJ = true;
        this.LIZLLL = true;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
    }
}
