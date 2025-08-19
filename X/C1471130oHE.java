package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oHE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1471130oHE {

    @SerializedName("leftIconList")
    public final List<ImageModel> LIZ;

    @SerializedName("leftText")
    public final String LIZIZ;

    @SerializedName("rightText")
    public final String LIZJ;

    @SerializedName("fontSize")
    public final int LIZLLL;

    @SerializedName("fontColor")
    public final String LJ;

    @SerializedName("borderColor")
    public final String LJFF;

    @SerializedName("dividingLine")
    public final boolean LJI;

    @SerializedName("labelType")
    public final int LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1471130oHE)) {
            return false;
        }
        C1471130oHE c1471130oHE = (C1471130oHE) obj;
        return Intrinsics.areEqual(this.LIZ, c1471130oHE.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1471130oHE.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1471130oHE.LIZJ) && this.LIZLLL == c1471130oHE.LIZLLL && Intrinsics.areEqual(this.LJ, c1471130oHE.LJ) && Intrinsics.areEqual(this.LJFF, c1471130oHE.LJFF) && this.LJI == c1471130oHE.LJI && this.LJII == c1471130oHE.LJII;
    }

    public final int hashCode() {
        List<ImageModel> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZLLL) * 31;
        String str3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        return ((((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + (this.LJI ? 1231 : 1237)) * 31) + this.LJII;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MemoryProductLabelInfo(leftIconList=");
        sb.append(this.LIZ);
        sb.append(", leftText=");
        sb.append(this.LIZIZ);
        sb.append(", rightText=");
        sb.append(this.LIZJ);
        sb.append(", fontSize=");
        sb.append(this.LIZLLL);
        sb.append(", fontColor=");
        sb.append(this.LJ);
        sb.append(", borderColor=");
        sb.append(this.LJFF);
        sb.append(", dividingLine=");
        sb.append(this.LJI);
        sb.append(", labelType=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1471130oHE() {
        this(null, null, null, 0, null, null, false, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1471130oHE(List<? extends ImageModel> list, String str, String str2, int i, String str3, String str4, boolean z, int i2) {
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = i;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = z;
        this.LJII = i2;
    }
}
