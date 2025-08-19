package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.07rC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2033907rC {

    @SerializedName("last_show_timestamp")
    public final Map<String, Long> LIZ;

    @SerializedName("accum_show_count")
    public final Map<String, Integer> LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2033907rC) {
            return CheckNpe.checkEqual(((C2033907rC) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PushPermissionBootHistory:%s,%s", LIZJ());
    }

    public final Map<String, Integer> LIZ() {
        return this.LIZIZ;
    }

    public final Map<String, Long> LIZIZ() {
        return this.LIZ;
    }

    public C2033907rC() {
        this(new LinkedHashMap(), new LinkedHashMap());
    }

    public C2033907rC(Map<String, Long> map, Map<String, Integer> map2) {
        this.LIZ = map;
        this.LIZIZ = map2;
    }
}
