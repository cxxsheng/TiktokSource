package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.12my, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19900912my {
    public final boolean LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19900912my) {
            return CheckNpe.checkEqual(((C19900912my) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FormatPromotionCardStatus:%s,%s", LIZ());
    }

    public C19900912my(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
