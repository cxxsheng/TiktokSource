package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08jq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2243108jq {
    public final int LIZ;
    public final String LIZIZ;
    public boolean LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2243108jq) {
            return CheckNpe.checkEqual(((C2243108jq) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChallengeFilterOptionStruct:%s,%s,%s,%s", LIZ());
    }

    public C2243108jq(int i, String name, boolean z, String mobValue) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(mobValue, "mobValue");
        this.LIZ = i;
        this.LIZIZ = name;
        this.LIZJ = z;
        this.LIZLLL = mobValue;
    }
}
