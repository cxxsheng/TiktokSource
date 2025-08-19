package X;

import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextPaint;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kPe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1322590kPe {
    public final Drawable LIZ;
    public final TextPaint LIZIZ;
    public final Drawable LIZJ;
    public final TextPaint LIZLLL;
    public final TextPaint LJ;
    public final int LJFF;
    public final List<C1322300kPB> LJI;
    public final GradientDrawable LJII;
    public final GradientDrawable LJIIIIZZ;
    public final Paint LJIIIZ;
    public final Paint LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1322590kPe)) {
            return false;
        }
        C1322590kPe c1322590kPe = (C1322590kPe) obj;
        return Intrinsics.areEqual(this.LIZ, c1322590kPe.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1322590kPe.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1322590kPe.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1322590kPe.LIZLLL) && Intrinsics.areEqual(this.LJ, c1322590kPe.LJ) && this.LJFF == c1322590kPe.LJFF && Intrinsics.areEqual(this.LJI, c1322590kPe.LJI) && Intrinsics.areEqual(this.LJII, c1322590kPe.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1322590kPe.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1322590kPe.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1322590kPe.LJIIJ);
    }

    public final int hashCode() {
        Drawable drawable = this.LIZ;
        int iHashCode = (((drawable == null ? 0 : drawable.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        Drawable drawable2 = this.LIZJ;
        return ((((((((((((((((iHashCode + (drawable2 != null ? drawable2.hashCode() : 0)) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ.hashCode()) * 31) + this.LJIIJ.hashCode();
    }

    public final String toString() {
        return "HalfPopupSliderConfig(bubbleDrawable=" + this.LIZ + ", bubbleTextPaint=" + this.LIZIZ + ", scaleButtonDrawable=" + this.LIZJ + ", selectedTextPaint=" + this.LIZLLL + ", unSelectedTextPaint=" + this.LJ + ", defaultScale=" + this.LJFF + ", sliderScaleConfigs=" + this.LJI + ", sliderBackground=" + this.LJII + ", sliderForeground=" + this.LJIIIIZZ + ", sliderScaleLeftPaint=" + this.LJIIIZ + ", sliderScaleRightPaint=" + this.LJIIJ + ')';
    }

    public C1322590kPe(Drawable drawable, TextPaint bubbleTextPaint, Drawable drawable2, TextPaint selectedTextPaint, TextPaint unSelectedTextPaint, int i, List<C1322300kPB> sliderScaleConfigs, GradientDrawable sliderBackground, GradientDrawable sliderForeground, Paint sliderScaleLeftPaint, Paint sliderScaleRightPaint) {
        Intrinsics.checkNotNullParameter(bubbleTextPaint, "bubbleTextPaint");
        Intrinsics.checkNotNullParameter(selectedTextPaint, "selectedTextPaint");
        Intrinsics.checkNotNullParameter(unSelectedTextPaint, "unSelectedTextPaint");
        Intrinsics.checkNotNullParameter(sliderScaleConfigs, "sliderScaleConfigs");
        Intrinsics.checkNotNullParameter(sliderBackground, "sliderBackground");
        Intrinsics.checkNotNullParameter(sliderForeground, "sliderForeground");
        Intrinsics.checkNotNullParameter(sliderScaleLeftPaint, "sliderScaleLeftPaint");
        Intrinsics.checkNotNullParameter(sliderScaleRightPaint, "sliderScaleRightPaint");
        this.LIZ = drawable;
        this.LIZIZ = bubbleTextPaint;
        this.LIZJ = drawable2;
        this.LIZLLL = selectedTextPaint;
        this.LJ = unSelectedTextPaint;
        this.LJFF = i;
        this.LJI = sliderScaleConfigs;
        this.LJII = sliderBackground;
        this.LJIIIIZZ = sliderForeground;
        this.LJIIIZ = sliderScaleLeftPaint;
        this.LJIIJ = sliderScaleRightPaint;
    }
}
