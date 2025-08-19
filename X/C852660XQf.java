package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XQf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C852660XQf {

    @SerializedName("cmd")
    public final int LIZ;

    @SerializedName("res")
    public final String LIZIZ;

    @SerializedName("act")
    public final int LIZJ;

    @SerializedName("data")
    public final Map<Object, Object> LIZLLL;

    @SerializedName("version")
    public long LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C852660XQf)) {
            return false;
        }
        C852660XQf c852660XQf = (C852660XQf) obj;
        return this.LIZ == c852660XQf.LIZ && Intrinsics.areEqual(this.LIZIZ, c852660XQf.LIZIZ) && this.LIZJ == c852660XQf.LIZJ && Intrinsics.areEqual(this.LIZLLL, c852660XQf.LIZLLL) && this.LJ == c852660XQf.LJ;
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31;
        Map<Object, Object> map = this.LIZLLL;
        int iHashCode2 = map == null ? 0 : map.hashCode();
        long j = this.LJ;
        return ((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomeSyncMsg(cmd=");
        sb.append(this.LIZ);
        sb.append(", res=");
        sb.append(this.LIZIZ);
        sb.append(", act=");
        sb.append(this.LIZJ);
        sb.append(", data=");
        sb.append(this.LIZLLL);
        sb.append(", version=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final Map<Object, Object> LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final long LJ() {
        return this.LJ;
    }

    public final void LJFF(long j) {
        this.LJ = j;
    }

    public C852660XQf(int i, String res, int i2, Map<Object, ? extends Object> map, long j) {
        Intrinsics.checkNotNullParameter(res, "res");
        this.LIZ = i;
        this.LIZIZ = res;
        this.LIZJ = i2;
        this.LIZLLL = map;
        this.LJ = j;
    }
}
