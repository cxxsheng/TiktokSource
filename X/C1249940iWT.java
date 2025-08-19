package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* renamed from: X.0iWT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249940iWT {

    @SerializedName("namespace")
    public final List<String> LIZ;

    @SerializedName("module")
    public final List<String> LIZIZ;

    @SerializedName("bridge_name")
    public final List<String> LIZJ;

    @SerializedName("in_param_name")
    public final List<String> LIZLLL;

    @SerializedName("out_param_name")
    public final List<String> LJ;

    public final Object[] LJ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1249940iWT) {
            return CheckNpe.checkEqual(((C1249940iWT) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BridgeParamsReport:%s,%s,%s,%s,%s", LJ());
    }

    public final List<String> LIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZIZ() {
        return this.LIZLLL;
    }

    public final List<String> LIZJ() {
        return this.LIZIZ;
    }

    public final List<String> LIZLLL() {
        return this.LIZ;
    }

    public final List<String> LJFF() {
        return this.LJ;
    }

    public C1249940iWT() {
        this(null, null, null, null, null);
    }

    public C1249940iWT(List<String> list, List<String> list2, List<String> list3, List<String> list4, List<String> list5) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = list3;
        this.LIZLLL = list4;
        this.LJ = list5;
    }
}
