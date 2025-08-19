package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wjj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C835760Wjj {

    @SerializedName("key")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("text")
    public final String LIZJ;

    @SerializedName("cancel_text")
    public final String LIZLLL;

    @SerializedName("accept_text")
    public final String LJ;

    @SerializedName("accept_url")
    public final String LJFF;

    @SerializedName("call_back_url")
    public final String LJI;

    @SerializedName("limit_times")
    public final Integer LJII;

    @SerializedName("popup")
    public final Boolean LJIIIIZZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final C362101Ma LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C835760Wjj)) {
            return false;
        }
        C835760Wjj c835760Wjj = (C835760Wjj) obj;
        return Intrinsics.areEqual(this.LIZ, c835760Wjj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c835760Wjj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c835760Wjj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c835760Wjj.LIZLLL) && Intrinsics.areEqual(this.LJ, c835760Wjj.LJ) && Intrinsics.areEqual(this.LJFF, c835760Wjj.LJFF) && Intrinsics.areEqual(this.LJI, c835760Wjj.LJI) && Intrinsics.areEqual(this.LJII, c835760Wjj.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c835760Wjj.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c835760Wjj.LJIIIZ);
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
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num = this.LJII;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        C362101Ma c362101Ma = this.LJIIIZ;
        return iHashCode9 + (c362101Ma != null ? c362101Ma.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RetainDialogModel(key=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", content=");
        sb.append(this.LIZJ);
        sb.append(", cancelText=");
        sb.append(this.LIZLLL);
        sb.append(", acceptText=");
        sb.append(this.LJ);
        sb.append(", acceptUrl=");
        sb.append(this.LJFF);
        sb.append(", callBackUrl=");
        sb.append(this.LJI);
        sb.append(", limitTimes=");
        sb.append(this.LJII);
        sb.append(", popup=");
        sb.append(this.LJIIIIZZ);
        sb.append(", extra=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LJI;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public C835760Wjj() {
        this(null, null, null, null, null, null, null, 1, Boolean.FALSE, null);
    }

    public C835760Wjj(String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, Boolean bool, C362101Ma c362101Ma) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = num;
        this.LJIIIIZZ = bool;
        this.LJIIIZ = c362101Ma;
    }
}
