package X;

import com.bytedance.android.live.revlink.impl.audience.EnterRoomFirstSeiChecker;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16gf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20881016gf {
    public final EnterRoomFirstSeiChecker.MismatchError LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20881016gf) {
            return CheckNpe.checkEqual(((C20881016gf) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EnterRoomFirstSeiChecker$ErrorInfo:%s,%s,%s,%s,%s", LIZ());
    }

    public C20881016gf(EnterRoomFirstSeiChecker.MismatchError error, String firstSei, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(firstSei, "firstSei");
        this.LIZ = error;
        this.LIZIZ = firstSei;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = z3;
    }
}
