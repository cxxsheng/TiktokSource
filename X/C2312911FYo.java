package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FYo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2312911FYo {

    @SerializedName("show_type")
    public final String LIZ;

    @SerializedName("product_id")
    public final String LIZIZ;

    @SerializedName("expose_round")
    public final int LIZJ;

    @SerializedName("atmosphere_ui_data")
    public final C1919970zxA LIZLLL;

    @SerializedName("atmosphere_info")
    public final Map<String, Object> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2312911FYo)) {
            return false;
        }
        C2312911FYo c2312911FYo = (C2312911FYo) obj;
        return Intrinsics.areEqual(this.LIZ, c2312911FYo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2312911FYo.LIZIZ) && this.LIZJ == c2312911FYo.LIZJ && Intrinsics.areEqual(this.LIZLLL, c2312911FYo.LIZLLL) && Intrinsics.areEqual(this.LJ, c2312911FYo.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZJ) * 31;
        C1919970zxA c1919970zxA = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (c1919970zxA == null ? 0 : c1919970zxA.hashCode())) * 31;
        Map<String, Object> map = this.LJ;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SellAtmosphereUiData(showType=");
        sb.append(this.LIZ);
        sb.append(", productId=");
        sb.append(this.LIZIZ);
        sb.append(", exposeRound=");
        sb.append(this.LIZJ);
        sb.append(", atmosphereUiData=");
        sb.append(this.LIZLLL);
        sb.append(", atmosphereInfo=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1919970zxA LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C2312911FYo() {
        this(null, null, 1, null, new LinkedHashMap());
    }

    public C2312911FYo(String str, String str2, int i, C1919970zxA c1919970zxA, Map<String, ? extends Object> map) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = c1919970zxA;
        this.LJ = map;
    }
}
