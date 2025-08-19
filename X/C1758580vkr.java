package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vkr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758580vkr {
    public final String LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1758580vkr) {
            return CheckNpe.checkEqual(((C1758580vkr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AuthAndTimestamp:%s,%s", LIZ());
    }

    public C1758580vkr(String authInfo, long j) {
        Intrinsics.checkNotNullParameter(authInfo, "authInfo");
        this.LIZ = authInfo;
        this.LIZIZ = j;
    }
}
