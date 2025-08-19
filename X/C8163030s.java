package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.030s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8163030s {

    @SerializedName("hide_guessword_froms")
    public final List<String> LIZ;

    @SerializedName("support_category_froms")
    public final List<String> LIZIZ;

    @SerializedName("support_hotlist_froms")
    public final List<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8163030s)) {
            return false;
        }
        C8163030s c8163030s = (C8163030s) obj;
        return Intrinsics.areEqual(this.LIZ, c8163030s.LIZ) && Intrinsics.areEqual(this.LIZIZ, c8163030s.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c8163030s.LIZJ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.LIZJ;
        return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECSearchMiddlePrefetchConfig(hideGuessWordFroms=");
        sb.append(this.LIZ);
        sb.append(", supportCategoryFroms=");
        sb.append(this.LIZIZ);
        sb.append(", supportHotListFroms=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZJ;
    }

    public C8163030s() {
        this(null, null, null);
    }

    public C8163030s(List<String> list, List<String> list2, List<String> list3) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = list3;
    }
}
