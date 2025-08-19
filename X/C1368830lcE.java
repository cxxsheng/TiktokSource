package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lcE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1368830lcE {
    public final C1368780lc9 LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1368830lcE) {
            return CheckNpe.checkEqual(((C1368830lcE) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FilterBoxMeta:%s,%s,%s", LIZ());
    }

    public C1368830lcE(C1368780lc9 filterMeta, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(filterMeta, "filterMeta");
        this.LIZ = filterMeta;
        this.LIZIZ = z;
        this.LIZJ = z2;
    }
}
