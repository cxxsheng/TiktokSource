package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rNR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1590300rNR {
    public final C1589840rMh LIZ;
    public final C1589840rMh LIZIZ;
    public final C1590320rNT LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1590300rNR) {
            return CheckNpe.checkEqual(((C1590300rNR) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MultiPriorityQueue$Config:%s,%s,%s", LIZ());
    }

    public C1590300rNR(C1589840rMh scrollPollConfig, C1589840rMh foldPollConfig, C1590320rNT sizeLimitConfig) {
        Intrinsics.checkNotNullParameter(scrollPollConfig, "scrollPollConfig");
        Intrinsics.checkNotNullParameter(foldPollConfig, "foldPollConfig");
        Intrinsics.checkNotNullParameter(sizeLimitConfig, "sizeLimitConfig");
        this.LIZ = scrollPollConfig;
        this.LIZIZ = foldPollConfig;
        this.LIZJ = sizeLimitConfig;
    }
}
