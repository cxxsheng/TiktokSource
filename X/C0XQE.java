package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XQE, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XQE {

    @SerializedName("version")
    public final long LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("start_time")
    public final long LIZJ;

    @SerializedName("end_time")
    public final long LIZLLL;

    @SerializedName("strengthen_icon")
    public final C0XQR LJ;

    @SerializedName("schema")
    public final String LJFF;

    @SerializedName("need_login")
    public final boolean LJI;

    @SerializedName("business_id")
    public final String LJII;

    @SerializedName("delay_show_time")
    public final long LJIIIIZZ;

    @SerializedName("tab_ids")
    public final List<String> LJIIIZ;

    @SerializedName("necessary_open_sidebar")
    public final boolean LJIIJ;

    @SerializedName("enter_from")
    public final String LJIIJJI;

    @SerializedName("component_id")
    public final String LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0XQE)) {
            return false;
        }
        C0XQE c0xqe = (C0XQE) obj;
        return this.LIZ == c0xqe.LIZ && Intrinsics.areEqual(this.LIZIZ, c0xqe.LIZIZ) && this.LIZJ == c0xqe.LIZJ && this.LIZLLL == c0xqe.LIZLLL && Intrinsics.areEqual(this.LJ, c0xqe.LJ) && Intrinsics.areEqual(this.LJFF, c0xqe.LJFF) && this.LJI == c0xqe.LJI && Intrinsics.areEqual(this.LJII, c0xqe.LJII) && this.LJIIIIZZ == c0xqe.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c0xqe.LJIIIZ) && this.LJIIJ == c0xqe.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c0xqe.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c0xqe.LJIIL);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.LIZIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j2 = this.LIZJ;
        int i2 = (((i + iHashCode) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LIZLLL;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        C0XQR c0xqr = this.LJ;
        int iHashCode2 = (i3 + (c0xqr == null ? 0 : c0xqr.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        String str3 = this.LJII;
        int iHashCode4 = str3 == null ? 0 : str3.hashCode();
        long j4 = this.LJIIIIZZ;
        int i4 = (((iHashCode3 + iHashCode4) * 31) + ((int) ((j4 >>> 32) ^ j4))) * 31;
        List<String> list = this.LJIIIZ;
        int iHashCode5 = (((((i4 + (list == null ? 0 : list.hashCode())) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31) + this.LJIIJJI.hashCode()) * 31;
        String str4 = this.LJIIL;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        return "EntryCaptionBubbleConfig(version=" + this.LIZ + ", title=" + this.LIZIZ + ", startTime=" + this.LIZJ + ", endTime=" + this.LIZLLL + ", strengthenIcon=" + this.LJ + ", schema=" + this.LJFF + ", needLogin=" + this.LJI + ", businessId=" + this.LJII + ", delayShowTime=" + this.LJIIIIZZ + ", tabIds=" + this.LJIIIZ + ", necessaryOpenSidebar=" + this.LJIIJ + ", enterFrom=" + this.LJIIJJI + ", componentId=" + this.LJIIL + ')';
    }

    public final String LIZ() {
        return this.LJII;
    }

    public final String LIZIZ() {
        return this.LJIIL;
    }

    public final long LIZJ() {
        return this.LJIIIIZZ;
    }

    public final long LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LJIIJJI;
    }

    public final boolean LJFF() {
        return this.LJIIJ;
    }

    public final boolean LJI() {
        return this.LJI;
    }

    public final String LJII() {
        return this.LJFF;
    }

    public final long LJIIIIZZ() {
        return this.LIZJ;
    }

    public final C0XQR LJIIIZ() {
        return this.LJ;
    }

    public final List<String> LJIIJ() {
        return this.LJIIIZ;
    }

    public final String LJIIJJI() {
        return this.LIZIZ;
    }

    public final long LJIIL() {
        return this.LIZ;
    }

    public C0XQE() {
        this(0L, "", 0L, 0L, null, null, false, null, 60L, null, false, "", null);
    }

    public C0XQE(long j, String str, long j2, long j3, C0XQR c0xqr, String str2, boolean z, String str3, long j4, List<String> list, boolean z2, String enterFrom, String str4) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = j2;
        this.LIZLLL = j3;
        this.LJ = c0xqr;
        this.LJFF = str2;
        this.LJI = z;
        this.LJII = str3;
        this.LJIIIIZZ = j4;
        this.LJIIIZ = list;
        this.LJIIJ = z2;
        this.LJIIJJI = enterFrom;
        this.LJIIL = str4;
    }
}
