package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ti8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C758330Ti8 {
    public final int LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C758330Ti8) {
            return CheckNpe.checkEqual(((C758330Ti8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CreationCoverParams:%s,%s", LIZ());
    }

    public C758330Ti8(int i, String coverTextPath) {
        Intrinsics.checkNotNullParameter(coverTextPath, "coverTextPath");
        this.LIZ = i;
        this.LIZIZ = coverTextPath;
    }
}
