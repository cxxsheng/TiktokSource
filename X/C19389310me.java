package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10me, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19389310me {

    @SerializedName("title_text")
    public final String LIZ;

    @SerializedName("subtitle_text")
    public final String LIZIZ;

    @SerializedName("cancel_btn_text")
    public final String LIZJ;

    @SerializedName("add_btn_text")
    public final String LIZLLL;

    @SerializedName("icon_url")
    public final String LJ;

    @SerializedName("slide_hint_text")
    public final String LJFF;

    @SerializedName("insert_const_pos")
    public final int LJI;

    @SerializedName("max_count_per_hour")
    public final int LJII;

    @SerializedName("show_duration_hours")
    public final int LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19389310me)) {
            return false;
        }
        C19389310me c19389310me = (C19389310me) obj;
        return Intrinsics.areEqual(this.LIZ, c19389310me.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19389310me.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19389310me.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19389310me.LIZLLL) && Intrinsics.areEqual(this.LJ, c19389310me.LJ) && Intrinsics.areEqual(this.LJFF, c19389310me.LJFF) && this.LJI == c19389310me.LJI && this.LJII == c19389310me.LJII && this.LJIIIIZZ == c19389310me.LJIIIIZZ;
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
        return ((((((iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.LJI) * 31) + this.LJII) * 31) + this.LJIIIIZZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedCardConfig(titleText=");
        sb.append(this.LIZ);
        sb.append(", subTitleText=");
        sb.append(this.LIZIZ);
        sb.append(", cancelBtnText=");
        sb.append(this.LIZJ);
        sb.append(", addBtnText=");
        sb.append(this.LIZLLL);
        sb.append(", iconUrl=");
        sb.append(this.LJ);
        sb.append(", slideHintText=");
        sb.append(this.LJFF);
        sb.append(", insertConstPos=");
        sb.append(this.LJI);
        sb.append(", maxCountPerHour=");
        sb.append(this.LJII);
        sb.append(", showDurationHours=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final int LIZLLL() {
        return this.LJI;
    }

    public final int LJ() {
        return this.LJIIIIZZ;
    }

    public final String LJFF() {
        return this.LJFF;
    }

    public final String LJI() {
        return this.LIZIZ;
    }

    public final String LJII() {
        return this.LIZ;
    }

    public C19389310me() {
        this("添加新朋友", "成为朋友需要双方都确认\n你发的内容 朋友会先看到\n试试从互关中选择你想添加的朋友", "忽略", "去添加朋友", "", "", 2, 1, 24);
    }

    public C19389310me(String str, String str2, String str3, String str4, String str5, String str6, int i, int i2, int i3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = i;
        this.LJII = i2;
        this.LJIIIIZZ = i3;
    }
}
