package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b0J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960920b0J {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C960920b0J) {
            return CheckNpe.checkEqual(((C960920b0J) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WallpaperAdaptState:%s", LIZ());
    }

    public C960920b0J(boolean z) {
        this.LIZ = z;
    }
}
