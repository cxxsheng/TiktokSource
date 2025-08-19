package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eux, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C384080Eux {
    public final List<Integer> LIZ;
    public final List<Integer> LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C384080Eux) {
            return CheckNpe.checkEqual(((C384080Eux) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EffectResizeParams:%s,%s,%s,%s,%s", LIZ());
    }

    public C384080Eux(int i, int i2, String format, List minSize, List targetSize) {
        Intrinsics.checkNotNullParameter(minSize, "minSize");
        Intrinsics.checkNotNullParameter(targetSize, "targetSize");
        Intrinsics.checkNotNullParameter(format, "format");
        this.LIZ = minSize;
        this.LIZIZ = targetSize;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = format;
    }
}
