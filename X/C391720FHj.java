package X;

import androidx.compose.ui.text.AndroidParagraph;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0FHj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C391720FHj {
    public final InterfaceC391710FHi LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final float LJFF;
    public final float LJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Float.valueOf(this.LJFF), Float.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C391720FHj) {
            return CheckNpe.checkEqual(((C391720FHj) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ParagraphInfo:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final int LIZIZ(int i) {
        return RangesKt___RangesKt.coerceIn(i, this.LIZIZ, this.LIZJ) - this.LIZIZ;
    }

    public C391720FHj(AndroidParagraph androidParagraph, int i, int i2, int i3, int i4, float f, float f2) {
        this.LIZ = androidParagraph;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
        this.LJFF = f;
        this.LJI = f2;
    }
}
