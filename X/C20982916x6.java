package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16x6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20982916x6 {
    public final int LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final long LJFF;
    public final int LJI;
    public final int LJII;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Long.valueOf(this.LJFF), Integer.valueOf(this.LJI), Integer.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20982916x6) {
            return CheckNpe.checkEqual(((C20982916x6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SwitchChannelReplyParams:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C20982916x6(int i, String fromAnchorId, long j, long j2, long j3, long j4, int i2, int i3) {
        Intrinsics.checkNotNullParameter(fromAnchorId, "fromAnchorId");
        this.LIZ = i;
        this.LIZIZ = fromAnchorId;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = j3;
        this.LJFF = j4;
        this.LJI = i2;
        this.LJII = i3;
    }
}
