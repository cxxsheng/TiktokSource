package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZOl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C903160ZOl {
    public final long LIZ;
    public final long LIZIZ;
    public final List<String> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C903160ZOl) {
            return CheckNpe.checkEqual(((C903160ZOl) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DrawableCache:%s,%s,%s", LIZ());
    }

    public C903160ZOl(long j, long j2, List<String> urls) {
        Intrinsics.checkNotNullParameter(urls, "urls");
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = urls;
    }
}
