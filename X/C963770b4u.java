package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b4u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963770b4u {

    @SerializedName("hasMore")
    public final Boolean LIZ;

    @SerializedName("isError")
    public final Boolean LIZIZ;

    @SerializedName("totalChapter")
    public final Integer LIZJ;

    @SerializedName("chapterList")
    public final List<C2217181BjN> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C963770b4u)) {
            return false;
        }
        C963770b4u c963770b4u = (C963770b4u) obj;
        return Intrinsics.areEqual(this.LIZ, c963770b4u.LIZ) && Intrinsics.areEqual(this.LIZIZ, c963770b4u.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c963770b4u.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c963770b4u.LIZLLL);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        List<C2217181BjN> list = this.LIZLLL;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RenderMoreChapter(hasMore=");
        sb.append(this.LIZ);
        sb.append(", isError=");
        sb.append(this.LIZIZ);
        sb.append(", totalChapter=");
        sb.append(this.LIZJ);
        sb.append(", chapterList=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C963770b4u() {
        this(Boolean.FALSE, Boolean.FALSE, 0, null);
    }

    public C963770b4u(Boolean bool, Boolean bool2, Integer num, List<C2217181BjN> list) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
        this.LIZJ = num;
        this.LIZLLL = list;
    }
}
