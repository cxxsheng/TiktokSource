package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uww, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C792990Uww {
    public final String LIZ;
    public final long LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C792990Uww) {
            return CheckNpe.checkEqual(((C792990Uww) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CacheKey:%s,%s,%s", LIZ());
    }

    public C792990Uww(String path, long j, String tag) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = path;
        this.LIZIZ = j;
        this.LIZJ = tag;
    }
}
