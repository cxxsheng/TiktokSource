package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19gK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21643319gK {

    @SerializedName("activity_type")
    public String LIZ;

    @SerializedName("activity_tag")
    public String LIZIZ;

    @SerializedName("delay_show_time")
    public Integer LIZJ;

    @SerializedName("button_data")
    public C1067860dmn[] LIZLLL;

    @SerializedName("token")
    public String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21643319gK)) {
            return false;
        }
        C21643319gK c21643319gK = (C21643319gK) obj;
        return Intrinsics.areEqual(this.LIZ, c21643319gK.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21643319gK.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21643319gK.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21643319gK.LIZLLL) && Intrinsics.areEqual(this.LJ, c21643319gK.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        C1067860dmn[] c1067860dmnArr = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1067860dmnArr == null ? 0 : Arrays.hashCode(c1067860dmnArr))) * 31;
        String str3 = this.LJ;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final C1067860dmn[] LIZJ() {
        return this.LIZLLL;
    }

    public final Integer LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LJ;
    }

    public C21643319gK() {
        this("", "", 0, null, null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("activity_type = ");
        sb.append(this.LIZ);
        sb.append(", activity_tag = ");
        sb.append(this.LIZIZ);
        sb.append(", token = ");
        sb.append(this.LJ);
        sb.append(", delayShowTime = ");
        sb.append(this.LIZJ);
        sb.append(", buttonData = ");
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }

    public C21643319gK(String str, String str2, Integer num, C1067860dmn[] c1067860dmnArr, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
        this.LIZLLL = c1067860dmnArr;
        this.LJ = str3;
    }
}
