package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NR3, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NR3 {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("text_color")
    public final String LIZIZ;

    @SerializedName("font_size")
    public final Integer LIZJ;

    @SerializedName("font_width")
    public final Integer LIZLLL;

    @SerializedName("icon")
    public final ECUrlModel LJ;

    @SerializedName("select_params")
    public final String LJFF;

    @SerializedName("bubble_config")
    public final C0NR4 LJI;

    @SerializedName("force_selected")
    public final boolean LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0NR3)) {
            return false;
        }
        C0NR3 c0nr3 = (C0NR3) obj;
        return Intrinsics.areEqual(this.LIZ, c0nr3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0nr3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0nr3.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0nr3.LIZLLL) && Intrinsics.areEqual(this.LJ, c0nr3.LJ) && Intrinsics.areEqual(this.LJFF, c0nr3.LJFF) && Intrinsics.areEqual(this.LJI, c0nr3.LJI) && this.LJII == c0nr3.LJII;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.LJ;
        int iHashCode5 = (iHashCode4 + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C0NR4 c0nr4 = this.LJI;
        return ((iHashCode6 + (c0nr4 != null ? c0nr4.hashCode() : 0)) * 31) + (this.LJII ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SwitchButtonConfig(text=");
        sb.append(this.LIZ);
        sb.append(", textColor=");
        sb.append(this.LIZIZ);
        sb.append(", fontSize=");
        sb.append(this.LIZJ);
        sb.append(", fontWidth=");
        sb.append(this.LIZLLL);
        sb.append(", icon=");
        sb.append(this.LJ);
        sb.append(", selectParams=");
        sb.append(this.LJFF);
        sb.append(", bubbleConfig=");
        sb.append(this.LJI);
        sb.append(", forceSelected=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0NR4 LIZ() {
        return this.LJI;
    }

    public final boolean LIZIZ() {
        return this.LJII;
    }

    public final ECUrlModel LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public C0NR3() {
        this(null, null, null, null, null, null, null, false);
    }

    public C0NR3(String str, String str2, Integer num, Integer num2, ECUrlModel eCUrlModel, String str3, C0NR4 c0nr4, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
        this.LIZLLL = num2;
        this.LJ = eCUrlModel;
        this.LJFF = str3;
        this.LJI = c0nr4;
        this.LJII = z;
    }
}
