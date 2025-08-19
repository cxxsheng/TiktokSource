package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Acn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C270900Acn {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;

    public C270900Acn() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C270900Acn) {
            return CheckNpe.checkEqual(((C270900Acn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RoomInfo:%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C270900Acn(int i) {
        this(0L, "", "", false);
    }

    public C270900Acn(long j, String anchorId, String currentUserId, boolean z) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(currentUserId, "currentUserId");
        this.LIZ = j;
        this.LIZIZ = anchorId;
        this.LIZJ = currentUserId;
        this.LIZLLL = z;
    }
}
