package X;

import android.graphics.drawable.GradientDrawable;
import android.text.TextPaint;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kPd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1322580kPd {
    public final List<C1322280kP9> LIZ;
    public final int LIZIZ;
    public final GradientDrawable LIZJ;
    public final GradientDrawable LIZLLL;
    public final TextPaint LJ;
    public final TextPaint LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1322580kPd) {
            return CheckNpe.checkEqual(((C1322580kPd) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SliderConfig:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1322580kPd(List<C1322280kP9> sliderTextConfigs, int i, GradientDrawable sliderBackground, GradientDrawable sliderForeground, TextPaint bubbleTextPaint, TextPaint scaleTextPaint) {
        Intrinsics.checkNotNullParameter(sliderTextConfigs, "sliderTextConfigs");
        Intrinsics.checkNotNullParameter(sliderBackground, "sliderBackground");
        Intrinsics.checkNotNullParameter(sliderForeground, "sliderForeground");
        Intrinsics.checkNotNullParameter(bubbleTextPaint, "bubbleTextPaint");
        Intrinsics.checkNotNullParameter(scaleTextPaint, "scaleTextPaint");
        this.LIZ = sliderTextConfigs;
        this.LIZIZ = i;
        this.LIZJ = sliderBackground;
        this.LIZLLL = sliderForeground;
        this.LJ = bubbleTextPaint;
        this.LJFF = scaleTextPaint;
    }
}
