package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nkf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C607020Nkf {

    @SerializedName("latest_info")
    public final C607060Nkj LIZ;

    @SerializedName("product_list")
    public final List<C607040Nkh> LIZIZ;

    @SerializedName("is_fold")
    public final Boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C607020Nkf)) {
            return false;
        }
        C607020Nkf c607020Nkf = (C607020Nkf) obj;
        return Intrinsics.areEqual(this.LIZ, c607020Nkf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c607020Nkf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c607020Nkf.LIZJ);
    }

    public final int hashCode() {
        C607060Nkj c607060Nkj = this.LIZ;
        int iHashCode = (c607060Nkj == null ? 0 : c607060Nkj.hashCode()) * 31;
        List<C607040Nkh> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowLiveHotLatestProductListDTO(latestDTO=");
        sb.append(this.LIZ);
        sb.append(", productList=");
        sb.append(this.LIZIZ);
        sb.append(", fold=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZJ;
    }

    public final C607060Nkj LIZIZ() {
        return this.LIZ;
    }

    public final List<C607040Nkh> LIZJ() {
        return this.LIZIZ;
    }

    public C607020Nkf() {
        this(null, null, null);
    }

    public C607020Nkf(C607060Nkj c607060Nkj, List<C607040Nkh> list, Boolean bool) {
        this.LIZ = c607060Nkj;
        this.LIZIZ = list;
        this.LIZJ = bool;
    }
}
