package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ZYB, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZYB extends C0ZYG {
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0ZYB) {
            return CheckNpe.checkEqual(((C0ZYB) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SideEffect$Playing:%s", LIZ());
    }

    public C0ZYB() {
        this(false);
    }

    public C0ZYB(boolean z) {
        this.LIZIZ = z;
    }
}
