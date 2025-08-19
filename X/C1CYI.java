package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CYI, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1CYI {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1CYI) {
            return CheckNpe.checkEqual(((C1CYI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UpdateActivityTopicTabConfigEvent:%s,%s", LIZ());
    }

    public C1CYI(String activityTabId) {
        Intrinsics.checkNotNullParameter(activityTabId, "activityTabId");
        this.LIZ = activityTabId;
        this.LIZIZ = "RealTimeActivityTopicConfig";
    }
}
