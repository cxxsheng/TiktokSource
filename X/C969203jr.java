package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.03jr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C969203jr {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C969203jr) {
            return CheckNpe.checkEqual(((C969203jr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MomentFeedActionItemVM$ShowBlurState:%s,%s", LIZ());
    }

    public C969203jr(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
