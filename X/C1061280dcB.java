package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dcB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1061280dcB {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1061280dcB) {
            return CheckNpe.checkEqual(((C1061280dcB) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CmtClearConfirmParams:%s,%s,%s,%s,%s", LIZ());
    }

    public C1061280dcB(String enterFrom, String groupId, String authorId, boolean z, String action) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = enterFrom;
        this.LIZIZ = groupId;
        this.LIZJ = authorId;
        this.LIZLLL = z;
        this.LJ = action;
    }
}
