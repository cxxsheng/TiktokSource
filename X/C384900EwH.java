package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EwH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C384900EwH {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C384900EwH) {
            return CheckNpe.checkEqual(((C384900EwH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveTabOperationLogParams:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C384900EwH() {
        this(0L, "", "", "", "", "");
    }

    public C384900EwH(long j, String anchorId, String requestId, String recommendReason, String layoutType, String supplyType) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(recommendReason, "recommendReason");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        Intrinsics.checkNotNullParameter(supplyType, "supplyType");
        this.LIZ = j;
        this.LIZIZ = anchorId;
        this.LIZJ = requestId;
        this.LIZLLL = recommendReason;
        this.LJ = layoutType;
        this.LJFF = supplyType;
    }
}
