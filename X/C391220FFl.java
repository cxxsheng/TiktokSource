package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0FFl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C391220FFl {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C391220FFl) {
            return CheckNpe.checkEqual(((C391220FFl) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MateGuideView$State:%s", LIZ());
    }

    public C391220FFl() {
        this(false);
    }

    public C391220FFl(boolean z) {
        this.LIZ = z;
    }
}
