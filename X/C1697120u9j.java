package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.aweme.RecommendEntranceStruct;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u9j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1697120u9j {
    public final RecommendEntranceStruct LIZ;
    public boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1697120u9j) {
            return CheckNpe.checkEqual(((C1697120u9j) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecommendEntranceData:%s,%s", LIZ());
    }

    public C1697120u9j(RecommendEntranceStruct recommendEntrance) {
        Intrinsics.checkNotNullParameter(recommendEntrance, "recommendEntrance");
        this.LIZ = recommendEntrance;
        this.LIZIZ = false;
    }
}
