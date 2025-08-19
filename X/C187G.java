package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.187G, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C187G {
    public final List<C429200GlX> LIZ;
    public final List<C187G> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C187G) {
            return CheckNpe.checkEqual(((C187G) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ClassFieldCollection:%s,%s", LIZ());
    }

    public C187G(List<C429200GlX> curNodeFields, List<C187G> subNodeCollection) {
        Intrinsics.checkNotNullParameter(curNodeFields, "curNodeFields");
        Intrinsics.checkNotNullParameter(subNodeCollection, "subNodeCollection");
        this.LIZ = curNodeFields;
        this.LIZIZ = subNodeCollection;
    }
}
