package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cL4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1012230cL4 {

    @SerializedName("accept_bits_of_scenes")
    public final HashMap<String, C037D> LIZ;

    @SerializedName("report_accept_bits_rate")
    public final Double LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1012230cL4)) {
            return false;
        }
        C1012230cL4 c1012230cL4 = (C1012230cL4) obj;
        return Intrinsics.areEqual(this.LIZ, c1012230cL4.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c1012230cL4.LIZIZ);
    }

    public final int hashCode() {
        HashMap<String, C037D> map = this.LIZ;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Double d = this.LIZIZ;
        return iHashCode + (d != null ? d.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DCardRecommendFeedsSettings(acceptBitsOfScenes=");
        sb.append(this.LIZ);
        sb.append(", reportAcceptBitsRate=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final HashMap<String, C037D> LIZ() {
        return this.LIZ;
    }

    public final Double LIZIZ() {
        return this.LIZIZ;
    }

    public C1012230cL4() {
        this(null, Double.valueOf(0.0d));
    }

    public C1012230cL4(HashMap<String, C037D> map, Double d) {
        this.LIZ = map;
        this.LIZIZ = d;
    }
}
