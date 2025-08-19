package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cno, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C328690Cno {

    @SerializedName("detail_images")
    public final List<String> LIZ;

    @SerializedName("comment_preload_data")
    public String LIZIZ;

    @SerializedName("supermarket_cart_bar_data")
    public Map<String, ? extends Object> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C328690Cno)) {
            return false;
        }
        C328690Cno c328690Cno = (C328690Cno) obj;
        return Intrinsics.areEqual(this.LIZ, c328690Cno.LIZ) && Intrinsics.areEqual(this.LIZIZ, c328690Cno.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c328690Cno.LIZJ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, ? extends Object> map = this.LIZJ;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Global(detailImages=");
        sb.append(this.LIZ);
        sb.append(", commentPreloadData=");
        sb.append(this.LIZIZ);
        sb.append(", supermarketCartBarData=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZ;
    }

    public final Map<String, Object> LIZJ() {
        return this.LIZJ;
    }

    public C328690Cno() {
        this(null, null, null);
    }

    public C328690Cno(List<String> list, String str, Map<String, ? extends Object> map) {
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = map;
    }
}
