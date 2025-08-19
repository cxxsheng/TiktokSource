package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kLe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1320110kLe extends AbstractC1320130kLg {
    public final int LIZ;
    public final AbstractC1320090kLc LIZIZ;
    public final Throwable LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1320110kLe) {
            return CheckNpe.checkEqual(((C1320110kLe) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FopNodeLoadResult$Fail:%s,%s,%s", LIZ());
    }

    public C1320110kLe(AbstractC1320090kLc node, Throwable e, int i) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(e, "e");
        this.LIZ = i;
        this.LIZIZ = node;
        this.LIZJ = e;
    }
}
