package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Fp1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405880Fp1 {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C405880Fp1) {
            return CheckNpe.checkEqual(((C405880Fp1) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LikeOperationHandleExtra:%s", LIZ());
    }

    public C405880Fp1() {
        this(false);
    }

    public C405880Fp1(boolean z) {
        this.LIZ = z;
    }
}
