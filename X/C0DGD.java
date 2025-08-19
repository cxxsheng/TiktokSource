package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DGD, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DGD {

    @SerializedName("girdle_type")
    public final String LIZ;

    @SerializedName("background_image")
    public final ECUrlModel LIZIZ;

    @SerializedName("name_image")
    public final ECUrlModel LIZJ;

    @SerializedName("slogan")
    public final C0A4E LIZLLL;

    @SerializedName("count_down")
    public final C0DGF LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0DGD)) {
            return false;
        }
        C0DGD c0dgd = (C0DGD) obj;
        return Intrinsics.areEqual(this.LIZ, c0dgd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0dgd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0dgd.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0dgd.LIZLLL) && Intrinsics.areEqual(this.LJ, c0dgd.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ECUrlModel eCUrlModel = this.LIZIZ;
        int iHashCode2 = (iHashCode + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        ECUrlModel eCUrlModel2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (eCUrlModel2 == null ? 0 : eCUrlModel2.hashCode())) * 31;
        C0A4E c0a4e = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c0a4e == null ? 0 : c0a4e.hashCode())) * 31;
        C0DGF c0dgf = this.LJ;
        return iHashCode4 + (c0dgf != null ? c0dgf.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GirdleData(girdleType=");
        sb.append(this.LIZ);
        sb.append(", backgroundImage=");
        sb.append(this.LIZIZ);
        sb.append(", nameImage=");
        sb.append(this.LIZJ);
        sb.append(", slogan=");
        sb.append(this.LIZLLL);
        sb.append(", countDown=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECUrlModel LIZ() {
        return this.LIZIZ;
    }

    public final C0DGF LIZIZ() {
        return this.LJ;
    }

    public final ECUrlModel LIZJ() {
        return this.LIZJ;
    }

    public final C0A4E LIZLLL() {
        return this.LIZLLL;
    }

    public C0DGD() {
        this(null, null, null, null, null);
    }

    public C0DGD(String str, ECUrlModel eCUrlModel, ECUrlModel eCUrlModel2, C0A4E c0a4e, C0DGF c0dgf) {
        this.LIZ = str;
        this.LIZIZ = eCUrlModel;
        this.LIZJ = eCUrlModel2;
        this.LIZLLL = c0a4e;
        this.LJ = c0dgf;
    }
}
