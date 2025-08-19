package X;

import android.graphics.drawable.Drawable;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleSnackBarType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EPu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2285151EPu {
    public final boolean LIZ;
    public final Drawable LIZIZ;
    public final Function1<ImageView, Unit> LIZJ;
    public final ImageView LIZLLL;
    public final String LJ;
    public final Function1<TextView, Unit> LJFF;
    public final boolean LJI;
    public final String LJII;
    public final Function1<Button, Unit> LJIIIIZZ;
    public final Drawable LJIIIZ;
    public final Function1<ImageView, Unit> LJIIJ;
    public final boolean LJIIJJI;
    public final long LJIIL;
    public final Function0<Unit> LJIILIIL;
    public final C0TTD LJIILJJIL;
    public final CreativeStyleSnackBarType LJIILL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2285151EPu)) {
            return false;
        }
        C2285151EPu c2285151EPu = (C2285151EPu) obj;
        return this.LIZ == c2285151EPu.LIZ && Intrinsics.areEqual(this.LIZIZ, c2285151EPu.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2285151EPu.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2285151EPu.LIZLLL) && Intrinsics.areEqual(this.LJ, c2285151EPu.LJ) && Intrinsics.areEqual(this.LJFF, c2285151EPu.LJFF) && this.LJI == c2285151EPu.LJI && Intrinsics.areEqual(this.LJII, c2285151EPu.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2285151EPu.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c2285151EPu.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c2285151EPu.LJIIJ) && this.LJIIJJI == c2285151EPu.LJIIJJI && this.LJIIL == c2285151EPu.LJIIL && Intrinsics.areEqual(this.LJIILIIL, c2285151EPu.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c2285151EPu.LJIILJJIL) && this.LJIILL == c2285151EPu.LJIILL;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Drawable drawable = this.LIZIZ;
        int iHashCode = (i + (drawable == null ? 0 : drawable.hashCode())) * 31;
        Function1<ImageView, Unit> function1 = this.LIZJ;
        int iHashCode2 = (iHashCode + (function1 == null ? 0 : function1.hashCode())) * 31;
        ImageView imageView = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (imageView == null ? 0 : imageView.hashCode())) * 31;
        String str = this.LJ;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Function1<TextView, Unit> function12 = this.LJFF;
        int iHashCode5 = (((iHashCode4 + (function12 == null ? 0 : function12.hashCode())) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        String str2 = this.LJII;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Function1<Button, Unit> function13 = this.LJIIIIZZ;
        int iHashCode7 = (iHashCode6 + (function13 == null ? 0 : function13.hashCode())) * 31;
        Drawable drawable2 = this.LJIIIZ;
        int iHashCode8 = (iHashCode7 + (drawable2 == null ? 0 : drawable2.hashCode())) * 31;
        Function1<ImageView, Unit> function14 = this.LJIIJ;
        int iHashCode9 = (((iHashCode8 + (function14 == null ? 0 : function14.hashCode())) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31;
        long j = this.LJIIL;
        int i2 = (iHashCode9 + ((int) (j ^ (j >>> 32)))) * 31;
        Function0<Unit> function0 = this.LJIILIIL;
        int iHashCode10 = (i2 + (function0 == null ? 0 : function0.hashCode())) * 31;
        C0TTD c0ttd = this.LJIILJJIL;
        return ((iHashCode10 + (c0ttd != null ? c0ttd.hashCode() : 0)) * 31) + this.LJIILL.hashCode();
    }

    public final String toString() {
        return "CreativeStyleSnackBarConfig(useCircleView=" + this.LIZ + ", leftIcon=" + this.LIZIZ + ", leftIconAttrs=" + this.LIZJ + ", leftView=" + this.LIZLLL + ", leftTitle=" + this.LJ + ", leftTextAttrs=" + this.LJFF + ", useButtonStyle=" + this.LJI + ", rightTitle=" + this.LJII + ", rightTextAttrs=" + this.LJIIIIZZ + ", rightIcon=" + this.LJIIIZ + ", rightIconAttrs=" + this.LJIIJ + ", isOutsideTouchable=" + this.LJIIJJI + ", duration=" + this.LJIIL + ", clickAction=" + this.LJIILIIL + ", callBack=" + this.LJIILJJIL + ", type=" + this.LJIILL + ')';
    }

    public C2285151EPu(boolean z, Drawable drawable, String str, String str2, Drawable drawable2, Function0 function0, C0TTD c0ttd, CreativeStyleSnackBarType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = z;
        this.LIZIZ = drawable;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = str;
        this.LJFF = null;
        this.LJI = false;
        this.LJII = str2;
        this.LJIIIIZZ = null;
        this.LJIIIZ = drawable2;
        this.LJIIJ = null;
        this.LJIIJJI = true;
        this.LJIIL = 0L;
        this.LJIILIIL = function0;
        this.LJIILJJIL = c0ttd;
        this.LJIILL = type;
    }
}
