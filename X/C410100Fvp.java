package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fvp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C410100Fvp {
    public final List<String> LIZ;
    public final List<String> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C410100Fvp) {
            return CheckNpe.checkEqual(((C410100Fvp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VerifyConfig$ConditionOption:%s,%s", LIZ());
    }

    public C410100Fvp(List<String> conditionList, List<String> conditionDisableList) {
        Intrinsics.checkNotNullParameter(conditionList, "conditionList");
        Intrinsics.checkNotNullParameter(conditionDisableList, "conditionDisableList");
        this.LIZ = conditionList;
        this.LIZIZ = conditionDisableList;
    }
}
