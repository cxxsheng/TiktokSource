package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fUs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1133630fUs {

    @SerializedName("ui_conf")
    public final C1134260fVt LIZ;

    @SerializedName("safe_pos_conf")
    public final C1131550fRW LIZIZ;

    @SerializedName("available_pos_list")
    public final List<String> LIZJ;

    @SerializedName("widget_style")
    public final Integer LIZLLL;

    @SerializedName("bubble_info")
    public final C1132340fSn LJ;

    @SerializedName("unlogin_task")
    public final C1133770fV6 LJFF;

    @SerializedName("pendant_task_conf")
    public final C1135060fXB LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1133630fUs)) {
            return false;
        }
        C1133630fUs c1133630fUs = (C1133630fUs) obj;
        return Intrinsics.areEqual(this.LIZ, c1133630fUs.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1133630fUs.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1133630fUs.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1133630fUs.LIZLLL) && Intrinsics.areEqual(this.LJ, c1133630fUs.LJ) && Intrinsics.areEqual(this.LJFF, c1133630fUs.LJFF) && Intrinsics.areEqual(this.LJI, c1133630fUs.LJI);
    }

    public final int hashCode() {
        C1134260fVt c1134260fVt = this.LIZ;
        int iHashCode = (c1134260fVt == null ? 0 : c1134260fVt.hashCode()) * 31;
        C1131550fRW c1131550fRW = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1131550fRW == null ? 0 : c1131550fRW.hashCode())) * 31;
        List<String> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        C1132340fSn c1132340fSn = this.LJ;
        int iHashCode5 = (iHashCode4 + (c1132340fSn == null ? 0 : c1132340fSn.hashCode())) * 31;
        C1133770fV6 c1133770fV6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c1133770fV6 == null ? 0 : c1133770fV6.hashCode())) * 31;
        C1135060fXB c1135060fXB = this.LJI;
        return iHashCode6 + (c1135060fXB != null ? c1135060fXB.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GoldWidgetConf(uiConf=");
        sb.append(this.LIZ);
        sb.append(", safePosConfig=");
        sb.append(this.LIZIZ);
        sb.append(", availShowList=");
        sb.append(this.LIZJ);
        sb.append(", widgetStyle=");
        sb.append(this.LIZLLL);
        sb.append(", bubbleInfo=");
        sb.append(this.LJ);
        sb.append(", unloginTask=");
        sb.append(this.LJFF);
        sb.append(", pendantTask=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZJ;
    }

    public final C1132340fSn LIZIZ() {
        return this.LJ;
    }

    public final C1135060fXB LIZJ() {
        return this.LJI;
    }

    public final C1131550fRW LIZLLL() {
        return this.LIZIZ;
    }

    public final C1133770fV6 LJ() {
        return this.LJFF;
    }

    public final Integer LJFF() {
        return this.LIZLLL;
    }

    public C1133630fUs() {
        this(null, null, null, -1, null, null, null);
    }

    public C1133630fUs(C1134260fVt c1134260fVt, C1131550fRW c1131550fRW, List<String> list, Integer num, C1132340fSn c1132340fSn, C1133770fV6 c1133770fV6, C1135060fXB c1135060fXB) {
        this.LIZ = c1134260fVt;
        this.LIZIZ = c1131550fRW;
        this.LIZJ = list;
        this.LIZLLL = num;
        this.LJ = c1132340fSn;
        this.LJFF = c1133770fV6;
        this.LJI = c1135060fXB;
    }
}
