package X;

import android.widget.LinearLayout;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YVx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C879620YVx {
    public final Integer LIZ;
    public final LinearLayout.LayoutParams LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public C879640YVz LJI;
    public C0YW0 LJII;
    public C0YW0 LJIIIIZZ;
    public final Function0<Unit> LJIIIZ;

    public C879620YVx() {
        this(null, null, 0, 0, 0, 0, null, 1023);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C879620YVx)) {
            return false;
        }
        C879620YVx c879620YVx = (C879620YVx) obj;
        return Intrinsics.areEqual(this.LIZ, c879620YVx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c879620YVx.LIZIZ) && this.LIZJ == c879620YVx.LIZJ && this.LIZLLL == c879620YVx.LIZLLL && this.LJ == c879620YVx.LJ && this.LJFF == c879620YVx.LJFF && Intrinsics.areEqual(this.LJI, c879620YVx.LJI) && Intrinsics.areEqual(this.LJII, c879620YVx.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c879620YVx.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c879620YVx.LJIIIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (((((((((((num == null ? 0 : num.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31;
        C879640YVz c879640YVz = this.LJI;
        int iHashCode2 = (iHashCode + (c879640YVz == null ? 0 : c879640YVz.hashCode())) * 31;
        C0YW0 c0yw0 = this.LJII;
        int iHashCode3 = (iHashCode2 + (c0yw0 == null ? 0 : c0yw0.hashCode())) * 31;
        C0YW0 c0yw02 = this.LJIIIIZZ;
        int iHashCode4 = (iHashCode3 + (c0yw02 == null ? 0 : c0yw02.hashCode())) * 31;
        Function0<Unit> function0 = this.LJIIIZ;
        return iHashCode4 + (function0 != null ? function0.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Root(bgColor=");
        sb.append(this.LIZ);
        sb.append(", layoutParams=");
        sb.append(this.LIZIZ);
        sb.append(", paddingLeft=");
        sb.append(this.LIZJ);
        sb.append(", paddingTop=");
        sb.append(this.LIZLLL);
        sb.append(", paddingRight=");
        sb.append(this.LJ);
        sb.append(", paddingBottom=");
        sb.append(this.LJFF);
        sb.append(", img=");
        sb.append(this.LJI);
        sb.append(", topText=");
        sb.append(this.LJII);
        sb.append(", bottomText=");
        sb.append(this.LJIIIIZZ);
        sb.append(", click=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C879620YVx(Integer num, LinearLayout.LayoutParams layoutParams, int i, int i2, int i3, int i4, Function0 function0, int i5) {
        num = (i5 & 1) != 0 ? null : num;
        layoutParams = (i5 & 2) != 0 ? new LinearLayout.LayoutParams(-2, -2) : layoutParams;
        i = (i5 & 4) != 0 ? 0 : i;
        i2 = (i5 & 8) != 0 ? 0 : i2;
        i3 = (i5 & 16) != 0 ? 0 : i3;
        i4 = (i5 & 32) != 0 ? 0 : i4;
        function0 = (i5 & 512) != 0 ? null : function0;
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        this.LIZ = num;
        this.LIZIZ = layoutParams;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = i4;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = function0;
    }
}
