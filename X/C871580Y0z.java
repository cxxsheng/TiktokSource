package X;

import android.text.TextPaint;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y0z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C871580Y0z {
    public final TextPaint LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final float LJ;
    public final float LJFF;
    public final float LJI;
    public final boolean LJII;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Float.valueOf(this.LJ), Float.valueOf(this.LJFF), Float.valueOf(this.LJI), Boolean.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C871580Y0z) {
            return CheckNpe.checkEqual(((C871580Y0z) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GradientUnderlineSpan$UnderlineParams:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C871580Y0z(TextPaint textPaint, boolean z, int i, int i2, float f, float f2) {
        this(textPaint, z, i, i2, f, f2, 0.0f, false);
    }

    public C871580Y0z(TextPaint textPaint, boolean z, int i, int i2, float f, float f2, float f3, boolean z2) {
        Intrinsics.checkNotNullParameter(textPaint, "textPaint");
        this.LIZ = textPaint;
        this.LIZIZ = z;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = f;
        this.LJFF = f2;
        this.LJI = f3;
        this.LJII = z2;
    }
}
