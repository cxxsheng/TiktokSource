package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Gr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2386609Gr {
    public final Aweme LIZ;
    public final long LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2386609Gr) {
            return CheckNpe.checkEqual(((C2386609Gr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AwemeData:%s,%s,%s", LIZ());
    }

    public C2386609Gr(long j, Aweme aweme, boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = aweme;
        this.LIZIZ = j;
        this.LIZJ = z;
    }
}
