package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LLQ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LLQ {
    public final String LIZ;
    public final Pair<Integer, Integer> LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0LLQ) {
            return CheckNpe.checkEqual(((C0LLQ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GeneralPostBuzData:%s,%s,%s,%s", LIZ());
    }

    public C0LLQ(long j, String resourcePath, String themeId, Pair resourceSize) {
        Intrinsics.checkNotNullParameter(resourcePath, "resourcePath");
        Intrinsics.checkNotNullParameter(resourceSize, "resourceSize");
        Intrinsics.checkNotNullParameter(themeId, "themeId");
        this.LIZ = resourcePath;
        this.LIZIZ = resourceSize;
        this.LIZJ = themeId;
        this.LIZLLL = j;
    }
}
