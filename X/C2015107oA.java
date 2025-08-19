package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.07oA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2015107oA {

    @SerializedName("dep_labels")
    public final List<String> LIZ;

    @SerializedName("group_size")
    public final Map<String, Integer> LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2015107oA) {
            return CheckNpe.checkEqual(((C2015107oA) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PoolOption:%s,%s", LIZJ());
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final Map<String, Integer> LIZIZ() {
        return this.LIZIZ;
    }

    public C2015107oA(List<String> list, Map<String, Integer> map) {
        this.LIZ = list;
        this.LIZIZ = map;
    }
}
