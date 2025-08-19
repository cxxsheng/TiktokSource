package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08jF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2239408jF {
    public final int LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final boolean LJFF;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ), this.LIZLLL, this.LJ, Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2239408jF) {
            return CheckNpe.checkEqual(((C2239408jF) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CollectParam:%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public C2239408jF() {
        this(-1, "", "", false, true, "");
    }

    public static C2239408jF LIZ(C2239408jF c2239408jF, boolean z, int i) {
        int i2;
        String id;
        String enterFrom;
        boolean z2 = z;
        boolean z3 = false;
        if ((i & 1) != 0) {
            i2 = c2239408jF.LIZ;
        } else {
            i2 = 0;
        }
        String jumpCollectTabName = null;
        if ((i & 2) != 0) {
            id = c2239408jF.LIZIZ;
        } else {
            id = null;
        }
        if ((i & 4) != 0) {
            z2 = c2239408jF.LIZJ;
        }
        if ((i & 8) != 0) {
            enterFrom = c2239408jF.LIZLLL;
        } else {
            enterFrom = null;
        }
        if ((i & 16) != 0) {
            jumpCollectTabName = c2239408jF.LJ;
        }
        if ((i & 32) != 0) {
            z3 = c2239408jF.LJFF;
        }
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(jumpCollectTabName, "jumpCollectTabName");
        return new C2239408jF(i2, id, enterFrom, z2, z3, jumpCollectTabName);
    }

    public C2239408jF(int i, String id, String enterFrom, boolean z, boolean z2, String jumpCollectTabName) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(jumpCollectTabName, "jumpCollectTabName");
        this.LIZ = i;
        this.LIZIZ = id;
        this.LIZJ = z;
        this.LIZLLL = enterFrom;
        this.LJ = jumpCollectTabName;
        this.LJFF = z2;
    }
}
