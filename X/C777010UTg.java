package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UTg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777010UTg {

    @SerializedName("like")
    public final List<String> LIZ;

    @SerializedName("play_finish")
    public final List<String> LIZIZ;

    @SerializedName("share")
    public final List<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C777010UTg)) {
            return false;
        }
        C777010UTg c777010UTg = (C777010UTg) obj;
        return Intrinsics.areEqual(this.LIZ, c777010UTg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c777010UTg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c777010UTg.LIZJ);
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
        sb.append("FamiliarRecommendEntranceActionBlock(likeList=");
        sb.append(this.LIZ);
        sb.append(", playFinishList=");
        sb.append(this.LIZIZ);
        sb.append(", shareList=");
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

    public C777010UTg() {
        this(null, null, null);
    }

    public C777010UTg(List<String> list, List<String> list2, List<String> list3) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = list3;
    }
}
