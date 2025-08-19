package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UT6, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UT6 {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UT6) {
            return CheckNpe.checkEqual(((C0UT6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlayletIncentiveSwitchSeriesEvent:%s,%s", LIZ());
    }

    public C0UT6(String prePlayletId, String currentPlayletId) {
        Intrinsics.checkNotNullParameter(prePlayletId, "prePlayletId");
        Intrinsics.checkNotNullParameter(currentPlayletId, "currentPlayletId");
        this.LIZ = prePlayletId;
        this.LIZIZ = currentPlayletId;
    }
}
