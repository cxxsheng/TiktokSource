package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0exq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1113150exq {

    @SerializedName("currency_amount")
    public final Long LIZ;

    @SerializedName("bg_image_url")
    public final String LIZIZ;

    @SerializedName("jump_schema")
    public final String LIZJ;

    @SerializedName("task_list")
    public final List<C0AAA> LIZLLL;

    @SerializedName("upper_left_image_url")
    public final String LJ;

    @SerializedName("bubble_image_url")
    public final String LJFF;

    @SerializedName("coin_image_url")
    public final String LJI;

    @SerializedName("text_color")
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1113150exq)) {
            return false;
        }
        C1113150exq c1113150exq = (C1113150exq) obj;
        return Intrinsics.areEqual(this.LIZ, c1113150exq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1113150exq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1113150exq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1113150exq.LIZLLL) && Intrinsics.areEqual(this.LJ, c1113150exq.LJ) && Intrinsics.areEqual(this.LJFF, c1113150exq.LJFF) && Intrinsics.areEqual(this.LJI, c1113150exq.LJI) && Intrinsics.areEqual(this.LJII, c1113150exq.LJII);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<C0AAA> list = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJII;
        return iHashCode7 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskCardSpecific(currencyAmount=");
        sb.append(this.LIZ);
        sb.append(", bgImageUrl=");
        sb.append(this.LIZIZ);
        sb.append(", jumpSchema=");
        sb.append(this.LIZJ);
        sb.append(", taskList=");
        sb.append(this.LIZLLL);
        sb.append(", upperLeftImageUrl=");
        sb.append(this.LJ);
        sb.append(", bubbleImageUrl=");
        sb.append(this.LJFF);
        sb.append(", coinImgUrl=");
        sb.append(this.LJI);
        sb.append(", textColor=");
        sb.append(this.LJII);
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
        return this.LIZJ;
    }

    public final List<C0AAA> LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LJII;
    }

    public final String LJFF() {
        return this.LJ;
    }

    public C1113150exq() {
        this(null, null, null, null, null, null, null, null);
    }

    public C1113150exq(Long l, String str, String str2, List<C0AAA> list, String str3, String str4, String str5, String str6) {
        this.LIZ = l;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = list;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = str5;
        this.LJII = str6;
    }
}
