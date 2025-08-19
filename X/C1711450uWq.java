package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uWq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1711450uWq {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1711450uWq) {
            return CheckNpe.checkEqual(((C1711450uWq) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SingleDoubleAIDetailParams:%s,%s", LIZ());
    }

    public C1711450uWq(String creatorSecUid) {
        Intrinsics.checkNotNullParameter(creatorSecUid, "creatorSecUid");
        this.LIZ = creatorSecUid;
        this.LIZIZ = "chat";
    }
}
