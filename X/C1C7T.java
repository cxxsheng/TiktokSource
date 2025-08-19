package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1C7T, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C7T {

    @SerializedName("thumb")
    public final List<String> LIZ;

    @SerializedName("medium")
    public final List<String> LIZIZ;

    @SerializedName("large")
    public final List<String> LIZJ;

    @SerializedName("hd")
    public final List<String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1C7T)) {
            return false;
        }
        C1C7T c1c7t = (C1C7T) obj;
        return Intrinsics.areEqual(this.LIZ, c1c7t.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1c7t.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1c7t.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1c7t.LIZLLL);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.LIZLLL;
        return iHashCode3 + (list4 != null ? list4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicCover(thumb=");
        sb.append(this.LIZ);
        sb.append(", medium=");
        sb.append(this.LIZIZ);
        sb.append(", large=");
        sb.append(this.LIZJ);
        sb.append(", hd=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1C7T() {
        this(null, null, null, null);
    }

    public C1C7T(List<String> list, List<String> list2, List<String> list3, List<String> list4) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = list3;
        this.LIZLLL = list4;
    }
}
