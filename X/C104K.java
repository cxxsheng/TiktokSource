package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.104K, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C104K extends C104I {
    public final boolean LIZIZ;
    public final List<C100K> LIZJ;
    public final boolean LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZIZ), this.LIZJ, Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C104K) {
            return CheckNpe.checkEqual(((C104K) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecUserState$Success:%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C104K(boolean z, List<? extends C100K> list, boolean z2) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZIZ = z;
        this.LIZJ = list;
        this.LIZLLL = z2;
    }
}
