package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U5s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C770890U5s {

    @SerializedName("author_info")
    public final C1343780kxp LIZ;

    @SerializedName("fragment_count")
    public final Integer LIZIZ;

    @SerializedName("limit")
    public final C0UBG LIZJ;

    @SerializedName("quality_tags")
    public final ArrayList<String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C770890U5s)) {
            return false;
        }
        C770890U5s c770890U5s = (C770890U5s) obj;
        return Intrinsics.areEqual(this.LIZ, c770890U5s.LIZ) && Intrinsics.areEqual(this.LIZIZ, c770890U5s.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c770890U5s.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c770890U5s.LIZLLL);
    }

    public final int hashCode() {
        C1343780kxp c1343780kxp = this.LIZ;
        int iHashCode = (c1343780kxp == null ? 0 : c1343780kxp.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        C0UBG c0ubg = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c0ubg == null ? 0 : c0ubg.hashCode())) * 31;
        ArrayList<String> arrayList = this.LIZLLL;
        return iHashCode3 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageTemplateInfoExt(author_info=");
        sb.append(this.LIZ);
        sb.append(", fragment_count=");
        sb.append(this.LIZIZ);
        sb.append(", limit=");
        sb.append(this.LIZJ);
        sb.append(", quality_tags=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1343780kxp LIZ() {
        return this.LIZ;
    }

    public C770890U5s() {
        this(null, null, null, null);
    }

    public C770890U5s(C1343780kxp c1343780kxp, Integer num, C0UBG c0ubg, ArrayList<String> arrayList) {
        this.LIZ = c1343780kxp;
        this.LIZIZ = num;
        this.LIZJ = c0ubg;
        this.LIZLLL = arrayList;
    }
}
