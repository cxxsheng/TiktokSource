package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kP9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1322280kP9 {
    public final String LIZ;
    public final float LIZIZ;
    public final String LIZJ;
    public final float LIZLLL;
    public final int LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Float.valueOf(this.LIZIZ), this.LIZJ, Float.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1322280kP9) {
            return CheckNpe.checkEqual(((C1322280kP9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SliderTextConfig:%s,%s,%s,%s,%s", LIZ());
    }

    public C1322280kP9(float f, float f2, int i, String scaleText, String bubbleText) {
        Intrinsics.checkNotNullParameter(scaleText, "scaleText");
        Intrinsics.checkNotNullParameter(bubbleText, "bubbleText");
        this.LIZ = scaleText;
        this.LIZIZ = f;
        this.LIZJ = bubbleText;
        this.LIZLLL = f2;
        this.LJ = i;
    }
}
