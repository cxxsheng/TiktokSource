package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eny, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1107030eny {
    public final String LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1107030eny) {
            return CheckNpe.checkEqual(((C1107030eny) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlayerBufferingEvent:%s,%s,%s", LIZ());
    }

    public C1107030eny(String sourceId, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        this.LIZ = sourceId;
        this.LIZIZ = z;
        this.LIZJ = z2;
    }
}
