package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fPS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1130270fPS {

    @SerializedName("show_style")
    public final Integer LIZ;

    @SerializedName("landing_type")
    public final String LIZIZ;

    @SerializedName("jump_schema")
    public final String LIZJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LIZLLL;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LJ;

    @SerializedName("icon_url")
    public final String LJFF;

    @SerializedName("sub_title")
    public final String LJI;

    @SerializedName("show_second")
    public final Long LJII;

    @SerializedName("task_id")
    public final Long LJIIIIZZ;

    @SerializedName("task_key")
    public final String LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1130270fPS)) {
            return false;
        }
        C1130270fPS c1130270fPS = (C1130270fPS) obj;
        return Intrinsics.areEqual(this.LIZ, c1130270fPS.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1130270fPS.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1130270fPS.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1130270fPS.LIZLLL) && Intrinsics.areEqual(this.LJ, c1130270fPS.LJ) && Intrinsics.areEqual(this.LJFF, c1130270fPS.LJFF) && Intrinsics.areEqual(this.LJI, c1130270fPS.LJI) && Intrinsics.areEqual(this.LJII, c1130270fPS.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1130270fPS.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1130270fPS.LJIIIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Long l = this.LJII;
        int iHashCode8 = (iHashCode7 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str7 = this.LJIIIZ;
        return iHashCode9 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskRedirect(showStyle=");
        sb.append(this.LIZ);
        sb.append(", landingType=");
        sb.append(this.LIZIZ);
        sb.append(", jumpSchema=");
        sb.append(this.LIZJ);
        sb.append(", extra=");
        sb.append(this.LIZLLL);
        sb.append(", title=");
        sb.append(this.LJ);
        sb.append(", iconUrl=");
        sb.append(this.LJFF);
        sb.append(", subTitle=");
        sb.append(this.LJI);
        sb.append(", showTime=");
        sb.append(this.LJII);
        sb.append(", taskId=");
        sb.append(this.LJIIIIZZ);
        sb.append(", taskKey=");
        sb.append(this.LJIIIZ);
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
        return this.LIZIZ;
    }

    public final Integer LIZLLL() {
        return this.LIZ;
    }

    public final Long LJ() {
        return this.LJII;
    }

    public final String LJFF() {
        return this.LJI;
    }

    public final Long LJI() {
        return this.LJIIIIZZ;
    }

    public final String LJII() {
        return this.LJIIIZ;
    }

    public final String LJIIIIZZ() {
        return this.LJ;
    }

    public C1130270fPS() {
        this(0, "", "", null, null, null, null, null, null, null);
    }

    public C1130270fPS(Integer num, String str, String str2, String str3, String str4, String str5, String str6, Long l, Long l2, String str7) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = l;
        this.LJIIIIZZ = l2;
        this.LJIIIZ = str7;
    }
}
