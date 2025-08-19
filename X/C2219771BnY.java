package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BnY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2219771BnY {
    public final C1EGV LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2219771BnY) {
            return CheckNpe.checkEqual(((C2219771BnY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BlenderCacheResponse:%s,%s", LIZ());
    }

    public C2219771BnY(C1EGV apiResponse, long j) {
        Intrinsics.checkNotNullParameter(apiResponse, "apiResponse");
        this.LIZ = apiResponse;
        this.LIZIZ = j;
    }
}
