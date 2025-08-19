package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vRg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1746690vRg {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("text")
    public final String LIZIZ;

    @SerializedName("stream_status")
    public final int LIZJ;

    @SerializedName("range")
    public final List<Integer> LIZLLL;

    @SerializedName("answer_finish")
    public final boolean LJ;

    @SerializedName("suggestion")
    public final List<C0G2E> LJFF;

    @SerializedName("sub_elements")
    public final List<C1746610vRY> LJI;

    @SerializedName("sub_elements_sign")
    public final String LJII;

    @SerializedName("follow_up_loading")
    public final Boolean LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1746690vRg)) {
            return false;
        }
        C1746690vRg c1746690vRg = (C1746690vRg) obj;
        return this.LIZ == c1746690vRg.LIZ && Intrinsics.areEqual(this.LIZIZ, c1746690vRg.LIZIZ) && this.LIZJ == c1746690vRg.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1746690vRg.LIZLLL) && this.LJ == c1746690vRg.LJ && Intrinsics.areEqual(this.LJFF, c1746690vRg.LJFF) && Intrinsics.areEqual(this.LJI, c1746690vRg.LJI) && Intrinsics.areEqual(this.LJII, c1746690vRg.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1746690vRg.LJIIIIZZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ) * 31;
        List<Integer> list = this.LIZLLL;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        List<C0G2E> list2 = this.LJFF;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<C1746610vRY> list3 = this.LJI;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str2 = this.LJII;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.LJIIIIZZ;
        return iHashCode5 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIStreamResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(", streamStatus=");
        sb.append(this.LIZJ);
        sb.append(", range=");
        sb.append(this.LIZLLL);
        sb.append(", answerFinish=");
        sb.append(this.LJ);
        sb.append(", suggestion=");
        sb.append(this.LJFF);
        sb.append(", subElements=");
        sb.append(this.LJI);
        sb.append(", subElementsSign=");
        sb.append(this.LJII);
        sb.append(", followUpLoading=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LJ;
    }

    public final Boolean LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final List<Integer> LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public final List<C1746610vRY> LJFF() {
        return this.LJI;
    }

    public final String LJI() {
        return this.LJII;
    }

    public final List<C0G2E> LJII() {
        return this.LJFF;
    }

    public final String LJIIIIZZ() {
        return this.LIZIZ;
    }

    public C1746690vRg() {
        this(0, "", 0, null, false, null, null, null, null);
    }

    public C1746690vRg(int i, String str, int i2, List<Integer> list, boolean z, List<C0G2E> list2, List<C1746610vRY> list3, String str2, Boolean bool) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = i2;
        this.LIZLLL = list;
        this.LJ = z;
        this.LJFF = list2;
        this.LJI = list3;
        this.LJII = str2;
        this.LJIIIIZZ = bool;
    }
}
