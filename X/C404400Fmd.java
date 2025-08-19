package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fmd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404400Fmd {

    @SerializedName("opt_page")
    public final List<String> LIZ;

    @SerializedName("opt_video_play")
    public final Integer LIZIZ;

    @SerializedName("opt_bg")
    public final Integer LIZJ;

    @SerializedName("pre_bind_on_request_end")
    public final Integer LIZLLL;

    @SerializedName("opt_event_report")
    public final List<String> LJ;

    @SerializedName("reserve_event_black")
    public final List<String> LJFF;

    @SerializedName("pre_bind_on_load_more_success_config")
    public final C404390Fmc LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C404400Fmd)) {
            return false;
        }
        C404400Fmd c404400Fmd = (C404400Fmd) obj;
        return Intrinsics.areEqual(this.LIZ, c404400Fmd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c404400Fmd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c404400Fmd.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c404400Fmd.LIZLLL) && Intrinsics.areEqual(this.LJ, c404400Fmd.LJ) && Intrinsics.areEqual(this.LJFF, c404400Fmd.LJFF) && Intrinsics.areEqual(this.LJI, c404400Fmd.LJI);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        List<String> list2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (list3 == null ? 0 : list3.hashCode())) * 31;
        C404390Fmc c404390Fmc = this.LJI;
        return iHashCode6 + (c404390Fmc != null ? c404390Fmc.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallFrameOpt(optPage=");
        sb.append(this.LIZ);
        sb.append(", optVideoPlay=");
        sb.append(this.LIZIZ);
        sb.append(", optBg=");
        sb.append(this.LIZJ);
        sb.append(", preBindOnRequestEnd=");
        sb.append(this.LIZLLL);
        sb.append(", eventReport=");
        sb.append(this.LJ);
        sb.append(", reserveEventBlack=");
        sb.append(this.LJFF);
        sb.append(", preBindOnLoadMoreSuccessConfig=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZIZ() {
        return this.LIZ;
    }

    public final Integer LIZJ() {
        return this.LIZIZ;
    }

    public final C404390Fmc LIZLLL() {
        return this.LJI;
    }

    public final List<String> LJ() {
        return this.LJFF;
    }

    public C404400Fmd() {
        this(null, null, null, null, null, null, null);
    }

    public C404400Fmd(List<String> list, Integer num, Integer num2, Integer num3, List<String> list2, List<String> list3, C404390Fmc c404390Fmc) {
        this.LIZ = list;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = num3;
        this.LJ = list2;
        this.LJFF = list3;
        this.LJI = c404390Fmc;
    }
}
