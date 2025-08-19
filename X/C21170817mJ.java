package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17mJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21170817mJ {
    public final long LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Map<String, String> LJ;
    public final String LJFF;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21170817mJ) {
            return CheckNpe.checkEqual(((C21170817mJ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PayService$PayResult$Extra:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C21170817mJ(long j, long j2, String rebateMessage, String cjParams, String oneStepScene, Map extra) {
        Intrinsics.checkNotNullParameter(rebateMessage, "rebateMessage");
        Intrinsics.checkNotNullParameter(cjParams, "cjParams");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(oneStepScene, "oneStepScene");
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = rebateMessage;
        this.LIZLLL = cjParams;
        this.LJ = extra;
        this.LJFF = oneStepScene;
    }
}
