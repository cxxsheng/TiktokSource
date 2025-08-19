package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.069b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C16024069b {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final int LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ), this.LIZLLL, this.LJ, Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C16024069b) {
            return CheckNpe.checkEqual(((C16024069b) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShareFansParams:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C16024069b() {
        this(0, "0", 0L, "", "", "");
    }

    public C16024069b(int i, String anchorId, long j, String secAnchorId, String enterFromMerge, String enterMethod) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(secAnchorId, "secAnchorId");
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ = anchorId;
        this.LIZIZ = secAnchorId;
        this.LIZJ = j;
        this.LIZLLL = enterFromMerge;
        this.LJ = enterMethod;
        this.LJFF = i;
    }
}
