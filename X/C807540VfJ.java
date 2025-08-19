package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VfJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C807540VfJ {

    @SerializedName("entrance_key")
    public final String LIZ;

    @SerializedName("text")
    public final String LIZIZ;

    @SerializedName("prompt_type")
    public final Integer LIZJ;

    @SerializedName("link")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C807540VfJ)) {
            return false;
        }
        C807540VfJ c807540VfJ = (C807540VfJ) obj;
        return Intrinsics.areEqual(this.LIZ, c807540VfJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c807540VfJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c807540VfJ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c807540VfJ.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedDotConfig(entranceKey=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(", promptType=");
        sb.append(this.LIZJ);
        sb.append(", link=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C807540VfJ() {
        this("", "", 0, "");
    }

    public C807540VfJ(String str, String str2, Integer num, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
        this.LIZLLL = str3;
    }
}
