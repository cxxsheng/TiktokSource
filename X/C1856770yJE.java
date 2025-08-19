package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yJE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1856770yJE {

    @SerializedName("banner_message")
    public final String LIZ;

    @SerializedName("banner_high_content")
    public final String LIZIZ;

    @SerializedName("banner_description_message")
    public final String LIZJ;

    @SerializedName("banner_icon_url")
    public final String LIZLLL;

    @SerializedName("banner_show_interval_days")
    public final int LJ;

    @SerializedName("dialog_can_show_after_time")
    public final long LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1856770yJE)) {
            return false;
        }
        C1856770yJE c1856770yJE = (C1856770yJE) obj;
        return Intrinsics.areEqual(this.LIZ, c1856770yJE.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1856770yJE.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1856770yJE.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1856770yJE.LIZLLL) && this.LJ == c1856770yJE.LJ && this.LJFF == c1856770yJE.LJFF;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.LJ) * 31;
        long j = this.LJFF;
        return iHashCode4 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(bannerMessage=");
        sb.append(this.LIZ);
        sb.append(", bannerHighContent=");
        sb.append(this.LIZIZ);
        sb.append(", bannerDescriptionMessage=");
        sb.append(this.LIZJ);
        sb.append(", bannerIconUrl=");
        sb.append(this.LIZLLL);
        sb.append(", bannerShowIntervalDays=");
        sb.append(this.LJ);
        sb.append(", dialogCanShowAfterTime=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LJ;
    }

    public final long LJ() {
        return this.LJFF;
    }

    public C1856770yJE() {
        this("当前无法接收新消息通知", "打开提醒", "开启后, 抖音聊天消息优先在多闪发送", null, 30, 0L);
    }

    public C1856770yJE(String str, String str2, String str3, String str4, int i, long j) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = i;
        this.LJFF = j;
    }
}
