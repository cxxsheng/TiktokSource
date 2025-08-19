package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0yz7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1882740yz7 {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1882740yz7) {
            return CheckNpe.checkEqual(((C1882740yz7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StyleRecommendTextManager$StyleRecommendConfig:%s,%s", LIZ());
    }

    public C1882740yz7() {
        this(true, false);
    }

    public C1882740yz7(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
