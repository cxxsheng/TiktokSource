package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kPB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1322300kPB {
    public final int LIZ;
    public final String LIZIZ;
    public final float LIZJ;
    public final String LIZLLL;
    public final float LJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Float.valueOf(this.LIZJ), this.LIZLLL, Float.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1322300kPB) {
            return CheckNpe.checkEqual(((C1322300kPB) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HalfPopupSliderScaleConfig:%s,%s,%s,%s,%s", LIZ());
    }

    public C1322300kPB(float f, float f2, int i, String bubbleText, String scaleText) {
        Intrinsics.checkNotNullParameter(bubbleText, "bubbleText");
        Intrinsics.checkNotNullParameter(scaleText, "scaleText");
        this.LIZ = i;
        this.LIZIZ = bubbleText;
        this.LIZJ = f;
        this.LIZLLL = scaleText;
        this.LJ = f2;
    }
}
