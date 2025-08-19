package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1141, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1141 {

    @SerializedName("type1_first")
    public final String LIZ;

    @SerializedName("type1_second")
    public final String LIZIZ;

    @SerializedName("type2_first")
    public final String LIZJ;

    @SerializedName("type2_second")
    public final String LIZLLL;

    @SerializedName("type4_first")
    public final String LJ;

    @SerializedName("type4_second")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass1141)) {
            return false;
        }
        AnonymousClass1141 anonymousClass1141 = (AnonymousClass1141) obj;
        return Intrinsics.areEqual(this.LIZ, anonymousClass1141.LIZ) && Intrinsics.areEqual(this.LIZIZ, anonymousClass1141.LIZIZ) && Intrinsics.areEqual(this.LIZJ, anonymousClass1141.LIZJ) && Intrinsics.areEqual(this.LIZLLL, anonymousClass1141.LIZLLL) && Intrinsics.areEqual(this.LJ, anonymousClass1141.LJ) && Intrinsics.areEqual(this.LJFF, anonymousClass1141.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LikeTabConfig(type1First=");
        sb.append(this.LIZ);
        sb.append(", type1Second=");
        sb.append(this.LIZIZ);
        sb.append(", type2First=");
        sb.append(this.LIZJ);
        sb.append(", type2Second=");
        sb.append(this.LIZLLL);
        sb.append(", type4First=");
        sb.append(this.LJ);
        sb.append(", type4Second=");
        sb.append(this.LJFF);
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

    public final String LJ() {
        return this.LJ;
    }

    public final String LJFF() {
        return this.LJFF;
    }

    public AnonymousClass1141() {
        this("点赞信息仅你可见，", "\n私密、被拉黑等状态的账号信息会被隐藏", "点赞信息公开可见，", "\n私密、被拉黑等状态的账号信息会被隐藏", "点赞信息你的互关朋友可见，", "\n私密、被拉黑等状态的账号信息会被隐藏");
    }

    public AnonymousClass1141(String str, String str2, String str3, String str4, String str5, String str6) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
    }
}
