package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16x4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20982716x4 {
    public final List<String> LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final String LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20982716x4) {
            return CheckNpe.checkEqual(((C20982716x4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SwitchChannelCancelParams:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C20982716x4(long j, long j2, int i, int i2, List inviteeAnchorIds, String reqSrc) {
        Intrinsics.checkNotNullParameter(inviteeAnchorIds, "inviteeAnchorIds");
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        this.LIZ = inviteeAnchorIds;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = reqSrc;
    }
}
