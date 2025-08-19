package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c7q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1004030c7q {
    public final String LIZ;
    public final long LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1004030c7q) {
            return CheckNpe.checkEqual(((C1004030c7q) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyFeedCardShowMobGapRecorder$CardShowInfo:%s,%s", LIZ());
    }

    public C1004030c7q(String id, long j) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = id;
        this.LIZIZ = j;
        this.LIZJ = -1;
    }
}
