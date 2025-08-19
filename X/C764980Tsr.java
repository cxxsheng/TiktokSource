package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tsr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C764980Tsr {
    public final boolean LIZ;
    public final Object LIZIZ;
    public final float LIZJ;
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZIZ, Float.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C764980Tsr) {
            return CheckNpe.checkEqual(((C764980Tsr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ProgressCalculator$Progress:%s,%s,%s", LIZ());
    }

    public C764980Tsr(float f, int i, Object tag) {
        boolean z;
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZIZ = tag;
        this.LIZJ = f;
        this.LIZLLL = i;
        if (f >= 1.0f) {
            z = true;
        } else {
            z = false;
        }
        this.LIZ = z;
    }
}
