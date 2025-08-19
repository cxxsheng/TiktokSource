package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0awn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C958740awn {
    public final float LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C958740awn) {
            return CheckNpe.checkEqual(((C958740awn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("XrPerformanceVideoStats:%s,%s", LIZ());
    }

    public C958740awn(float f, int i) {
        this.LIZ = f;
        this.LIZIZ = i;
    }
}
