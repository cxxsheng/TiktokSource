package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D0j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C336340D0j {
    public static final /* synthetic */ int LJ = 0;

    @SerializedName("update_params")
    public final Map<String, Object> LIZ;

    @SerializedName("update_pass_through")
    public final List<Map<String, Object>> LIZIZ;

    @SerializedName("sku_schema")
    public final String LIZJ;

    @SerializedName("btm_fields")
    public final C330710Cr4 LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C336340D0j)) {
            return false;
        }
        C336340D0j c336340D0j = (C336340D0j) obj;
        return Intrinsics.areEqual(this.LIZ, c336340D0j.LIZ) && Intrinsics.areEqual(this.LIZIZ, c336340D0j.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c336340D0j.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c336340D0j.LIZLLL);
    }

    public final int hashCode() {
        Map<String, Object> map = this.LIZ;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        List<Map<String, Object>> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        C330710Cr4 c330710Cr4 = this.LIZLLL;
        return iHashCode3 + (c330710Cr4 != null ? c330710Cr4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SchemaUniqueParams2(updateSchemaParams=");
        sb.append(this.LIZ);
        sb.append(", updatePassThroughParams=");
        sb.append(this.LIZIZ);
        sb.append(", schema=");
        sb.append(this.LIZJ);
        sb.append(", btmFields=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C330710Cr4 LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final List<Map<String, Object>> LIZJ() {
        return this.LIZIZ;
    }

    public final Map<String, Object> LIZLLL() {
        return this.LIZ;
    }

    public C336340D0j() {
        this(null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C336340D0j(Map<String, ? extends Object> map, List<? extends Map<String, ? extends Object>> list, String str, C330710Cr4 c330710Cr4) {
        this.LIZ = map;
        this.LIZIZ = list;
        this.LIZJ = str;
        this.LIZLLL = c330710Cr4;
    }
}
