package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Pg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C370501Pg {

    @SerializedName("height")
    public final Integer LIZ;

    @SerializedName("width")
    public final Integer LIZIZ;

    @SerializedName("uri")
    public final String LIZJ;

    @SerializedName("url_list")
    public final List<String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C370501Pg)) {
            return false;
        }
        C370501Pg c370501Pg = (C370501Pg) obj;
        return Intrinsics.areEqual(this.LIZ, c370501Pg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c370501Pg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c370501Pg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c370501Pg.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.LIZLLL;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TagIconInfoDTO(height=");
        sb.append(this.LIZ);
        sb.append(", width=");
        sb.append(this.LIZIZ);
        sb.append(", uri=");
        sb.append(this.LIZJ);
        sb.append(", urlList=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final Integer LIZJ() {
        return this.LIZIZ;
    }

    public C370501Pg() {
        this(null, null, null, null);
    }

    public C370501Pg(Integer num, Integer num2, String str, List<String> list) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = str;
        this.LIZLLL = list;
    }
}
