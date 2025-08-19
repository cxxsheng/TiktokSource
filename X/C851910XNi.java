package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XNi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C851910XNi {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final long LIZLLL;
    public final C468730IJo LJ;
    public final boolean LJFF;

    public C851910XNi() {
        this(false, null, false, 63);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), this.LJ, Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C851910XNi) {
            return CheckNpe.checkEqual(((C851910XNi) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReplayTriggerConfig:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C851910XNi(boolean z, C468730IJo shotConfig, boolean z2, int i) {
        boolean z3;
        boolean z4;
        long j;
        if ((i & 1) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((i & 2) != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        z = (i & 4) != 0 ? false : z;
        if ((i & 8) != 0) {
            j = 1800000;
        } else {
            j = 0;
        }
        shotConfig = (i & 16) != 0 ? new C468730IJo(false, 0L, 7) : shotConfig;
        z2 = (i & 32) != 0 ? true : z2;
        Intrinsics.checkNotNullParameter(shotConfig, "shotConfig");
        this.LIZ = z3;
        this.LIZIZ = z4;
        this.LIZJ = z;
        this.LIZLLL = j;
        this.LJ = shotConfig;
        this.LJFF = z2;
    }
}
