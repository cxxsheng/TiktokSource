package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eAr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1082780eAr {

    @SerializedName("conv_type")
    public Integer LIZ;

    @SerializedName("sec_uid")
    public String LIZIZ;

    @SerializedName("conv_id")
    public String LIZJ;

    @SerializedName("biz_type")
    public int LIZLLL;

    public final void LJ() {
        this.LIZLLL = 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1082780eAr)) {
            return false;
        }
        C1082780eAr c1082780eAr = (C1082780eAr) obj;
        return Intrinsics.areEqual(this.LIZ, c1082780eAr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1082780eAr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1082780eAr.LIZJ) && this.LIZLLL == c1082780eAr.LIZLLL;
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RemoveSharePanel(convType=");
        sb.append(this.LIZ);
        sb.append(", secUid=");
        sb.append(this.LIZIZ);
        sb.append(", convId=");
        sb.append(this.LIZJ);
        sb.append(", bizType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C1082780eAr() {
        this(null, null, null, 0);
    }

    public final void LJFF(String str) {
        this.LIZJ = str;
    }

    public final void LJI(Integer num) {
        this.LIZ = num;
    }

    public final void LJII(String str) {
        this.LIZIZ = str;
    }

    public C1082780eAr(Integer num, String str, String str2, int i) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = i;
    }
}
