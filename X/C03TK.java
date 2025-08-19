package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03TK, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03TK {

    @SerializedName("operate")
    public final String LIZ;

    @SerializedName("value_type")
    public final String LIZIZ;

    @SerializedName("value")
    public final Object LIZJ;

    @SerializedName("target")
    public final String LIZLLL;

    @SerializedName("params_list")
    public final List<String> LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C03TK) {
            return CheckNpe.checkEqual(((C03TK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MobOperationExt:%s,%s,%s,%s,%s", LIZ());
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final List<String> LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final Object LJ() {
        return this.LIZJ;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public C03TK(String operate, String valueType, Object value, String target, List<String> paramsList) {
        Intrinsics.checkNotNullParameter(operate, "operate");
        Intrinsics.checkNotNullParameter(valueType, "valueType");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(paramsList, "paramsList");
        this.LIZ = operate;
        this.LIZIZ = valueType;
        this.LIZJ = value;
        this.LIZLLL = target;
        this.LJ = paramsList;
    }
}
