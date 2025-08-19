package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b5T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964120b5T {

    @SerializedName("amount")
    public final List<Integer> LIZ;

    @SerializedName("unit")
    public final List<String> LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C964120b5T) {
            return CheckNpe.checkEqual(((C964120b5T) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BaseRewardInfo:%s,%s", LIZIZ());
    }

    public final List<Integer> LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZIZ;
    }

    public C964120b5T(List<Integer> amountList, List<String> unitList) {
        Intrinsics.checkNotNullParameter(amountList, "amountList");
        Intrinsics.checkNotNullParameter(unitList, "unitList");
        this.LIZ = amountList;
        this.LIZIZ = unitList;
    }
}
