package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15m7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20660015m7 {

    @SerializedName("st")
    public final int LIZ;

    @SerializedName("msg")
    public final String LIZIZ;

    @SerializedName("data")
    public final C20661015mH LIZJ;

    @SerializedName("data_json")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20660015m7)) {
            return false;
        }
        C20660015m7 c20660015m7 = (C20660015m7) obj;
        return this.LIZ == c20660015m7.LIZ && Intrinsics.areEqual(this.LIZIZ, c20660015m7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20660015m7.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20660015m7.LIZLLL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        C20661015mH c20661015mH = this.LIZJ;
        int iHashCode2 = (iHashCode + (c20661015mH == null ? 0 : c20661015mH.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PromotionShareDTO(st=");
        sb.append(this.LIZ);
        sb.append(", msg=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(", dataJson=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C20661015mH LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C20660015m7() {
        this(-1, null, null, null);
    }

    public C20660015m7(int i, String str, C20661015mH c20661015mH, String str2) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = c20661015mH;
        this.LIZLLL = str2;
    }
}
