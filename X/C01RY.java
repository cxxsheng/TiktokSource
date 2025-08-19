package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01RY, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01RY {

    @SerializedName("url_list")
    public final List<String> LIZ;

    @SerializedName("width")
    public final Integer LIZIZ;

    @SerializedName("uri")
    public final String LIZJ;

    @SerializedName("height")
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01RY)) {
            return false;
        }
        C01RY c01ry = (C01RY) obj;
        return Intrinsics.areEqual(this.LIZ, c01ry.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01ry.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c01ry.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c01ry.LIZLLL);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UrlStruct(url=");
        sb.append(this.LIZ);
        sb.append(", width=");
        sb.append(this.LIZIZ);
        sb.append(", uri=");
        sb.append(this.LIZJ);
        sb.append(", height=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01RY() {
        this(null, null, null, null);
    }

    public C01RY(List<String> list, Integer num, String str, Integer num2) {
        this.LIZ = list;
        this.LIZIZ = num;
        this.LIZJ = str;
        this.LIZLLL = num2;
    }
}
