package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CYY, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CYY {

    @SerializedName("btm")
    public final String LIZ;

    @SerializedName("btm_list")
    public final List<String> LIZIZ;
    public final Map<String, Object> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CYY)) {
            return false;
        }
        C0CYY c0cyy = (C0CYY) obj;
        return Intrinsics.areEqual(this.LIZ, c0cyy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cyy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0cyy.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        List<String> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, Object> map = this.LIZJ;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ValidConfigItem(btm=");
        sb.append(this.LIZ);
        sb.append(", btmList=");
        sb.append(this.LIZIZ);
        sb.append(", filter=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public C0CYY() {
        this("", CollectionsKt__CollectionsKt.emptyList(), null);
    }

    public C0CYY(String btm, List<String> list, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(btm, "btm");
        this.LIZ = btm;
        this.LIZIZ = list;
        this.LIZJ = map;
    }
}
