package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08gF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2220808gF {
    public final C2220708gE LIZ;
    public final C2220708gE LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2220808gF) {
            return CheckNpe.checkEqual(((C2220808gF) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchTestEnv$AutoPlayLineInfo:%s,%s", LIZ());
    }

    public C2220808gF(C2220708gE anchor1, C2220708gE anchor2) {
        Intrinsics.checkNotNullParameter(anchor1, "anchor1");
        Intrinsics.checkNotNullParameter(anchor2, "anchor2");
        this.LIZ = anchor1;
        this.LIZIZ = anchor2;
    }
}
