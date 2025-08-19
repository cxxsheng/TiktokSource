package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b1N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961580b1N {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C961580b1N) {
            return CheckNpe.checkEqual(((C961580b1N) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DeepPreloadOptions:%s", LIZ());
    }

    public C961580b1N() {
        this(3);
    }

    public C961580b1N(int i) {
        this.LIZ = i;
    }
}
