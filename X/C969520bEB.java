package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bEB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969520bEB {
    public final int LIZ;
    public final List<Integer> LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C969520bEB) {
            return CheckNpe.checkEqual(((C969520bEB) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ViewGroupInfo:%s,%s,%s,%s,%s", LIZ());
    }

    public C969520bEB(int i, String className, int i2, int i3, List indexPath) {
        Intrinsics.checkNotNullParameter(indexPath, "indexPath");
        Intrinsics.checkNotNullParameter(className, "className");
        this.LIZ = i;
        this.LIZIZ = indexPath;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = className;
    }
}
