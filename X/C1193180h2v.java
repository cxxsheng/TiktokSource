package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h2v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1193180h2v {
    public final String LIZ;
    public final C894870Yws LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1193180h2v) {
            return CheckNpe.checkEqual(((C1193180h2v) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BulletContainerViewPool$ViewCacheItem:%s,%s", LIZ());
    }

    public C1193180h2v(String schema, C894870Yws cache) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(cache, "cache");
        this.LIZ = schema;
        this.LIZIZ = cache;
    }
}
