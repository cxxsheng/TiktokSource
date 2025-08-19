package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* renamed from: X.0iWJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249840iWJ {

    @SerializedName("bridge_name")
    public final List<String> LIZ;

    @SerializedName("module")
    public final List<String> LIZIZ;

    @SerializedName("namespace")
    public final List<String> LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1249840iWJ) {
            return CheckNpe.checkEqual(((C1249840iWJ) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BridgeInterceptRule:%s,%s,%s", LIZLLL());
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZJ;
    }

    public C1249840iWJ() {
        this(null, null, null);
    }

    public C1249840iWJ(List<String> list, List<String> list2, List<String> list3) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = list3;
    }
}
