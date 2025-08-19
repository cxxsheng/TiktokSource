package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G5Z, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G5Z {

    @SerializedName("author_tag_v1")
    public String LIZ;

    @SerializedName("author_tag_v2")
    public String LIZIZ;

    @SerializedName("item_tag_v1")
    public String LIZJ;

    @SerializedName("item_tag_v2")
    public String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0G5Z)) {
            return false;
        }
        C0G5Z c0g5z = (C0G5Z) obj;
        return Intrinsics.areEqual(this.LIZ, c0g5z.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0g5z.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0g5z.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0g5z.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SortInfo(authorTagV1=");
        sb.append(this.LIZ);
        sb.append(", authorTagV2=");
        sb.append(this.LIZIZ);
        sb.append(", itemTagV1=");
        sb.append(this.LIZJ);
        sb.append(", itemTagV2=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public C0G5Z() {
        this(null, null, null, null);
    }

    public C0G5Z(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
