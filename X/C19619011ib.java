package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11ib, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19619011ib {

    @SerializedName("id")
    public final String LIZ;

    @SerializedName("name")
    public final String LIZIZ;

    @SerializedName("tags")
    public final List<String> LIZJ;

    @SerializedName("avg_score")
    public final Double LIZLLL;

    @SerializedName("evaluation_score")
    public final Double LJ;

    @SerializedName("download_info")
    public final C19619211id LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19619011ib)) {
            return false;
        }
        C19619011ib c19619011ib = (C19619011ib) obj;
        return Intrinsics.areEqual(this.LIZ, c19619011ib.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19619011ib.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19619011ib.LIZJ) && Intrinsics.areEqual((Object) this.LIZLLL, (Object) c19619011ib.LIZLLL) && Intrinsics.areEqual((Object) this.LJ, (Object) c19619011ib.LJ) && Intrinsics.areEqual(this.LJFF, c19619011ib.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Double d = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (d2 == null ? 0 : d2.hashCode())) * 31;
        C19619211id c19619211id = this.LJFF;
        return iHashCode5 + (c19619211id != null ? c19619211id.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RelativeBigGameDownloadBtnData(id=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(", tags=");
        sb.append(this.LIZJ);
        sb.append(", avgScore=");
        sb.append(this.LIZLLL);
        sb.append(", evaluationScore=");
        sb.append(this.LJ);
        sb.append(", downloadInfo=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Double LIZ() {
        return this.LIZLLL;
    }

    public final C19619211id LIZIZ() {
        return this.LJFF;
    }

    public final Double LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final List<String> LJFF() {
        return this.LIZJ;
    }

    public C19619011ib() {
        this("", "", null, Double.valueOf(0.0d), Double.valueOf(0.0d), null);
    }

    public C19619011ib(String str, String str2, List<String> list, Double d, Double d2, C19619211id c19619211id) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
        this.LIZLLL = d;
        this.LJ = d2;
        this.LJFF = c19619211id;
    }
}
