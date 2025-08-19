package X;

import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cSD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1016660cSD {
    public final int LIZ;
    public final SsResponse<?> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1016660cSD) {
            return CheckNpe.checkEqual(((C1016660cSD) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PrefetchResult:%s,%s", LIZ());
    }

    public C1016660cSD(int i, SsResponse<?> SsResponse) {
        Intrinsics.checkNotNullParameter(SsResponse, "SsResponse");
        this.LIZ = i;
        this.LIZIZ = SsResponse;
    }
}
