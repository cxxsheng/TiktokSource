package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12E6, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12E6 {

    @SerializedName("type")
    public final int LIZ;

    @SerializedName("perf_level")
    public final int LIZIZ;

    @SerializedName("conditions")
    public final List<C12CY> LIZJ;

    @SerializedName("dynamic_config")
    public final C12E5 LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12E6)) {
            return false;
        }
        C12E6 c12e6 = (C12E6) obj;
        return this.LIZ == c12e6.LIZ && this.LIZIZ == c12e6.LIZIZ && Intrinsics.areEqual(this.LIZJ, c12e6.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c12e6.LIZLLL);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        List<C12CY> list = this.LIZJ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        C12E5 c12e5 = this.LIZLLL;
        return iHashCode + (c12e5 != null ? c12e5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedAdPythiaPreloadConfig(type=");
        sb.append(this.LIZ);
        sb.append(", perfLevel=");
        sb.append(this.LIZIZ);
        sb.append(", conditions=");
        sb.append(this.LIZJ);
        sb.append(", dynamicConfig=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C12CY> LIZ() {
        return this.LIZJ;
    }

    public final C12E5 LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public C12E6() {
        this(0, 2, null, null);
    }

    public C12E6(int i, int i2, List<C12CY> list, C12E5 c12e5) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = list;
        this.LIZLLL = c12e5;
    }
}
