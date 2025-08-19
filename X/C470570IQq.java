package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IQq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C470570IQq {
    public final String LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), this.LIZJ, Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C470570IQq) {
            return CheckNpe.checkEqual(((C470570IQq) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CacheKey:%s,%s,%s,%s", LIZ());
    }

    public C470570IQq(String path, long j, String tag, boolean z) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = path;
        this.LIZIZ = j;
        this.LIZJ = tag;
        this.LIZLLL = z;
    }
}
