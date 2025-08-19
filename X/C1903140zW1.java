package X;

import com.bytedance.ies.ugc.aweme.dito.data.DitoPage;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.trade.goods.entity.GoodsDetailStringJsonAdapterFactory;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zW1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1903140zW1 extends C1903170zW4 {

    @SerializedName("ProductSerializationData")
    @JsonAdapter(GoodsDetailStringJsonAdapterFactory.class)
    public final DitoPage LIZJ;

    @SerializedName("log_id")
    public final String LIZLLL;

    @SerializedName("server_trace")
    public final Map<String, Object> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1903140zW1)) {
            return false;
        }
        C1903140zW1 c1903140zW1 = (C1903140zW1) obj;
        return Intrinsics.areEqual(this.LIZJ, c1903140zW1.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1903140zW1.LIZLLL) && Intrinsics.areEqual(this.LJ, c1903140zW1.LJ);
    }

    public final int hashCode() {
        DitoPage ditoPage = this.LIZJ;
        int iHashCode = (ditoPage == null ? 0 : ditoPage.hashCode()) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, Object> map = this.LJ;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final DitoPage LIZLLL() {
        return this.LIZJ;
    }

    public final Map<String, Object> LJ() {
        return this.LJ;
    }

    public C1903140zW1() {
        this(null, null, null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProductSerializationData(");
        sb.append(this.LIZJ);
        sb.append(")  ");
        sb.append(super.toString());
        return StringBuilderCache.release(sb);
    }

    public C1903140zW1(DitoPage ditoPage, String str, Map<String, Object> map) {
        super(0, null);
        this.LIZJ = ditoPage;
        this.LIZLLL = str;
        this.LJ = map;
    }
}
