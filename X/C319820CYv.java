package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CYv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319820CYv {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("recommend_feeds_schemas")
    public final List<C967810bBQ> LIZIZ;

    @SerializedName("groupon_feeds_schemas")
    public final List<C967810bBQ> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319820CYv)) {
            return false;
        }
        C319820CYv c319820CYv = (C319820CYv) obj;
        return this.LIZ == c319820CYv.LIZ && Intrinsics.areEqual(this.LIZIZ, c319820CYv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c319820CYv.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        List<C967810bBQ> list = this.LIZIZ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<C967810bBQ> list2 = this.LIZJ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(enable=");
        sb.append(this.LIZ);
        sb.append(", recommendLynxConfig=");
        sb.append(this.LIZIZ);
        sb.append(", grouponLynxConfig=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final List<C967810bBQ> LIZIZ() {
        return this.LIZJ;
    }

    public final List<C967810bBQ> LIZJ() {
        return this.LIZIZ;
    }

    public C319820CYv() {
        this(0, null, null);
    }

    public C319820CYv(int i, List<C967810bBQ> list, List<C967810bBQ> list2) {
        this.LIZ = i;
        this.LIZIZ = list;
        this.LIZJ = list2;
    }
}
