package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ehe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1103110ehe {

    @SerializedName("video_type")
    public List<String> LIZ;

    @SerializedName("page")
    public List<String> LIZIZ;

    @SerializedName("show_view")
    public final List<String> LIZJ;

    @SerializedName("video_state")
    public C1101940efl LIZLLL;

    @SerializedName("over_time")
    public Long LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1103110ehe)) {
            return false;
        }
        C1103110ehe c1103110ehe = (C1103110ehe) obj;
        return Intrinsics.areEqual(this.LIZ, c1103110ehe.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1103110ehe.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1103110ehe.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1103110ehe.LIZLLL) && Intrinsics.areEqual(this.LJ, c1103110ehe.LJ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        C1101940efl c1101940efl = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1101940efl == null ? 0 : c1101940efl.hashCode())) * 31;
        Long l = this.LJ;
        return iHashCode4 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MatchRule(videoType=");
        sb.append(this.LIZ);
        sb.append(", page=");
        sb.append(this.LIZIZ);
        sb.append(", show_view=");
        sb.append(this.LIZJ);
        sb.append(", videoState=");
        sb.append(this.LIZLLL);
        sb.append(", overTime=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LJ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZJ;
    }

    public final C1101940efl LIZLLL() {
        return this.LIZLLL;
    }

    public final List<String> LJ() {
        return this.LIZ;
    }

    public C1103110ehe() {
        this(null, null, null, null, null);
    }

    public final void LJFF(List<String> list) {
        this.LIZIZ = list;
    }

    public final void LJI(C1101940efl c1101940efl) {
        this.LIZLLL = c1101940efl;
    }

    public C1103110ehe(List<String> list, List<String> list2, List<String> list3, C1101940efl c1101940efl, Long l) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = list3;
        this.LIZLLL = c1101940efl;
        this.LJ = l;
    }
}
