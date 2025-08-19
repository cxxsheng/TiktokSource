package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ZYA, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZYA extends C0ZYG {
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0ZYA) {
            return CheckNpe.checkEqual(((C0ZYA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SideEffect$Background:%s", LIZ());
    }

    public C0ZYA() {
        this(false);
    }

    public C0ZYA(boolean z) {
        this.LIZIZ = z;
    }
}
