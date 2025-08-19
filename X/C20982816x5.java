package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16x5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20982816x5 {
    public final List<String> LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final String LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ), this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20982816x5) {
            return CheckNpe.checkEqual(((C20982816x5) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SwitchChannelInviteParams:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C20982816x5(List inviteeAnchorIds, int i, int i2, long j, long j2) {
        Intrinsics.checkNotNullParameter(inviteeAnchorIds, "inviteeAnchorIds");
        this.LIZ = inviteeAnchorIds;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = j;
        this.LJ = j2;
        this.LJFF = "";
    }
}
