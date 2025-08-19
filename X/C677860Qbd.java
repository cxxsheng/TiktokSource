package X;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qbd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C677860Qbd {
    public String LIZ;
    public View LIZIZ;
    public C676260QXt LIZJ;
    public Drawable LIZLLL;
    public final Drawable LJ;
    public int LJFF;
    public boolean LJI;
    public Function1<? super Boolean, Unit> LJII;
    public boolean LJIIIIZZ;

    public C677860Qbd() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C677860Qbd)) {
            return false;
        }
        C677860Qbd c677860Qbd = (C677860Qbd) obj;
        return Intrinsics.areEqual(this.LIZ, c677860Qbd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c677860Qbd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c677860Qbd.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c677860Qbd.LIZLLL) && Intrinsics.areEqual(this.LJ, c677860Qbd.LJ) && this.LJFF == c677860Qbd.LJFF && this.LJI == c677860Qbd.LJI && Intrinsics.areEqual(this.LJII, c677860Qbd.LJII) && this.LJIIIIZZ == c677860Qbd.LJIIIIZZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        View view = this.LIZIZ;
        int iHashCode2 = (iHashCode + (view == null ? 0 : view.hashCode())) * 31;
        C676260QXt c676260QXt = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c676260QXt == null ? 0 : c676260QXt.hashCode())) * 31;
        Drawable drawable = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (drawable == null ? 0 : drawable.hashCode())) * 31;
        Drawable drawable2 = this.LJ;
        return ((((((((iHashCode4 + (drawable2 != null ? drawable2.hashCode() : 0)) * 31) + this.LJFF) * 31) + (this.LJI ? 1231 : 1237)) * 31) + this.LJII.hashCode()) * 31) + (this.LJIIIIZZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ToastConfig(message=");
        sb.append(this.LIZ);
        sb.append(", contentView=");
        sb.append(this.LIZIZ);
        sb.append(", location=");
        sb.append(this.LIZJ);
        sb.append(", topIconDrawable=");
        sb.append(this.LIZLLL);
        sb.append(", leftIconDrawable=");
        sb.append(this.LJ);
        sb.append(", duration=");
        sb.append(this.LJFF);
        sb.append(", autoCloseLatestToast=");
        sb.append(this.LJI);
        sb.append(", isToastShowing=");
        sb.append(this.LJII);
        sb.append(", allowClickable=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C677860Qbd(Object obj) {
        AFLambdaS371S0000000_16 isToastShowing = AFLambdaS371S0000000_16.get$arr$(329);
        Intrinsics.checkNotNullParameter(isToastShowing, "isToastShowing");
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = 1;
        this.LJI = true;
        this.LJII = isToastShowing;
        this.LJIIIIZZ = false;
    }
}
