package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01P1, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01P1 {

    @SerializedName("micro_game_pkg_size")
    public final Double LIZ;

    @SerializedName("micro_game_list")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01P1)) {
            return false;
        }
        C01P1 c01p1 = (C01P1) obj;
        return Intrinsics.areEqual((Object) this.LIZ, (Object) c01p1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01p1.LIZIZ);
    }

    public final int hashCode() {
        Double d = this.LIZ;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MicroGameConfig(microGamePkgSize=");
        sb.append(this.LIZ);
        sb.append(", microGameList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final Double LIZIZ() {
        return this.LIZ;
    }

    public C01P1() {
        this(Double.valueOf(7.0d), new ArrayList());
    }

    public C01P1(Double d, List<String> list) {
        this.LIZ = d;
        this.LIZIZ = list;
    }
}
