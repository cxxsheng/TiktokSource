package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.104H, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C104H extends C104I {
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C104H) {
            return CheckNpe.checkEqual(((C104H) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecUserState$Loading:%s", LIZ());
    }

    public C104H(boolean z) {
        this.LIZIZ = z;
    }
}
