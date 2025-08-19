package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UY5, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UY5 {

    @SerializedName("type")
    public final String LIZ;

    @SerializedName("child_nodes")
    public final List<C0UY5> LIZIZ;

    @SerializedName("data")
    public final Map<String, Object> LIZJ;

    @SerializedName("expression_mode")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UY5)) {
            return false;
        }
        C0UY5 c0uy5 = (C0UY5) obj;
        return Intrinsics.areEqual(this.LIZ, c0uy5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0uy5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0uy5.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0uy5.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<C0UY5> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, Object> map = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AtomicTaskExpression(type=");
        sb.append(this.LIZ);
        sb.append(", elements=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(", expressionMode=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Object> LIZ() {
        return this.LIZJ;
    }

    public final List<C0UY5> LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C0UY5() {
        this(null, null, null, null);
    }

    public C0UY5(String str, List<C0UY5> list, Map<String, ? extends Object> map, String str2) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = map;
        this.LIZLLL = str2;
    }
}
