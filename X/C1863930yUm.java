package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yUm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1863930yUm {

    @SerializedName("message")
    public final String LIZ;

    @SerializedName("message5k")
    public final String LIZIZ;

    @SerializedName("service")
    public final String LIZJ;

    @SerializedName("unread")
    public final String LIZLLL;

    @SerializedName("high_intention")
    public final String LJ;

    @SerializedName("get_info")
    public final String LJFF;

    @SerializedName("rubbish")
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1863930yUm)) {
            return false;
        }
        C1863930yUm c1863930yUm = (C1863930yUm) obj;
        return Intrinsics.areEqual(this.LIZ, c1863930yUm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1863930yUm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1863930yUm.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1863930yUm.LIZLLL) && Intrinsics.areEqual(this.LJ, c1863930yUm.LJ) && Intrinsics.areEqual(this.LJFF, c1863930yUm.LJFF) && Intrinsics.areEqual(this.LJI, c1863930yUm.LJI);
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
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJI;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMNewTabNameConfig(tabMessage=");
        sb.append(this.LIZ);
        sb.append(", tabAll=");
        sb.append(this.LIZIZ);
        sb.append(", tabService=");
        sb.append(this.LIZJ);
        sb.append(", tabUnread=");
        sb.append(this.LIZLLL);
        sb.append(", tabHighIntention=");
        sb.append(this.LJ);
        sb.append(", tabGetInfo=");
        sb.append(this.LJFF);
        sb.append(", tabRubbish=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LJI;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public final String LJI() {
        return this.LIZLLL;
    }

    public C1863930yUm() {
        this("聊天", "全部", "服务", "未读", "待跟进", "已留资", "无效消息");
    }

    public C1863930yUm(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
    }
}
