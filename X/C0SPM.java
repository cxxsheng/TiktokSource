package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SPM, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SPM {
    public final boolean LIZ;
    public final Set<String> LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0SPM) {
            return CheckNpe.checkEqual(((C0SPM) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniWindowsPreviewApi$PackFocusData:%s,%s,%s", LIZ());
    }

    public C0SPM(String from, Set packFocusedSet, boolean z) {
        Intrinsics.checkNotNullParameter(packFocusedSet, "packFocusedSet");
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ = z;
        this.LIZIZ = packFocusedSet;
        this.LIZJ = from;
    }
}
