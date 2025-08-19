package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LVq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C548310LVq {
    public final String LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C548310LVq) {
            return CheckNpe.checkEqual(((C548310LVq) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CacheKey:%s,%s", LIZ());
    }

    public C548310LVq(String path, int i) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZ = path;
        this.LIZIZ = i;
    }
}
