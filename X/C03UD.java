package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03UD, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03UD {

    @SerializedName("mode")
    public int LIZ;

    @SerializedName("aspect")
    public String LIZIZ;

    @SerializedName("linear_map")
    public Map<Integer, Integer> LIZJ;

    @SerializedName("caller")
    public String LIZLLL;

    @SerializedName("unique_key")
    public String LJ;

    @SerializedName("use_boe")
    public int LJFF;

    public final Object[] LJ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C03UD) {
            return CheckNpe.checkEqual(((C03UD) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CustomAppLogConfig$CustomAppLogConfigBean:%s,%s,%s,%s,%s,%s", LJ());
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final Map<Integer, Integer> LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public final String LJFF() {
        return this.LJ;
    }

    public final int LJI() {
        return this.LJFF;
    }

    public C03UD() {
        this(0, "", MapsKt__MapsKt.emptyMap(), "", "", 0);
    }

    public C03UD(int i, String aspect, Map<Integer, Integer> linerMap, String caller, String uniqueKey, int i2) {
        Intrinsics.checkNotNullParameter(aspect, "aspect");
        Intrinsics.checkNotNullParameter(linerMap, "linerMap");
        Intrinsics.checkNotNullParameter(caller, "caller");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.LIZ = i;
        this.LIZIZ = aspect;
        this.LIZJ = linerMap;
        this.LIZLLL = caller;
        this.LJ = uniqueKey;
        this.LJFF = i2;
    }
}
