package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0FFo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C391250FFo {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C391250FFo) {
            return CheckNpe.checkEqual(((C391250FFo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MateListEmptyView$State:%s", LIZ());
    }

    public C391250FFo() {
        this(false);
    }

    public C391250FFo(boolean z) {
        this.LIZ = z;
    }
}
