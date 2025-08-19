package X;

import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b7R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965340b7R {

    @SerializedName("show_in_feed")
    public Integer LIZ;

    @SerializedName("max_show_times")
    public Integer LIZIZ;

    @SerializedName("seconds_cancelable")
    public int LIZJ;

    @SerializedName("max_times_one_day")
    public Integer LIZLLL;

    @SerializedName("storage_limit_message")
    public Map<String, Object> LJ;

    @SerializedName("storage_icon")
    public Map<String, String> LJFF;

    @SerializedName("storage_text")
    public Map<String, String> LJI;

    @SerializedName("plana_storage_size")
    public Long LJII;

    @SerializedName("planb_storage_size")
    public Long LJIIIIZZ;

    @SerializedName("plana_can_clean_size")
    public Long LJIIIZ;

    @SerializedName("exp_version")
    public Integer LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C965340b7R)) {
            return false;
        }
        C965340b7R c965340b7R = (C965340b7R) obj;
        return Intrinsics.areEqual(this.LIZ, c965340b7R.LIZ) && Intrinsics.areEqual(this.LIZIZ, c965340b7R.LIZIZ) && this.LIZJ == c965340b7R.LIZJ && Intrinsics.areEqual(this.LIZLLL, c965340b7R.LIZLLL) && Intrinsics.areEqual(this.LJ, c965340b7R.LJ) && Intrinsics.areEqual(this.LJFF, c965340b7R.LJFF) && Intrinsics.areEqual(this.LJI, c965340b7R.LJI) && Intrinsics.areEqual(this.LJII, c965340b7R.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c965340b7R.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c965340b7R.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c965340b7R.LJIIJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31) + this.LIZJ) * 31;
        Integer num3 = this.LIZLLL;
        int iHashCode3 = (((((((iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31;
        Long l = this.LJII;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LJIIIIZZ;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LJIIIZ;
        int iHashCode6 = (iHashCode5 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Integer num4 = this.LJIIJ;
        return iHashCode6 + (num4 != null ? num4.hashCode() : 0);
    }

    public final String toString() {
        return "UninstallPreventModel(showInFeed=" + this.LIZ + ", maxShowTimes=" + this.LIZIZ + ", secondsCancelable=" + this.LIZJ + ", maxTimesOneDay=" + this.LIZLLL + ", storageLimitMessage=" + this.LJ + ", storageIcon=" + this.LJFF + ", storageText=" + this.LJI + ", aStorgaeSize=" + this.LJII + ", bStorgaeSize=" + this.LJIIIIZZ + ", aCleanSize=" + this.LJIIIZ + ", expVersion=" + this.LJIIJ + ')';
    }

    public final Long LIZ() {
        return this.LJIIIZ;
    }

    public final Long LIZIZ() {
        return this.LJII;
    }

    public final Long LIZJ() {
        return this.LJIIIIZZ;
    }

    public final Integer LIZLLL() {
        return this.LIZIZ;
    }

    public final Integer LJ() {
        return this.LIZLLL;
    }

    public final Integer LJFF() {
        return this.LIZ;
    }

    public final Map<String, String> LJI() {
        return this.LJFF;
    }

    public final Map<String, String> LJII() {
        return this.LJI;
    }

    public C965340b7R() {
        this(0, 0, 0, 0, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), 4611686018427387903L, 4611686018427387903L, 4611686018427387903L, -1);
    }

    public C965340b7R(Integer num, Integer num2, int i, Integer num3, Map<String, Object> storageLimitMessage, Map<String, String> storageIcon, Map<String, String> storageText, Long l, Long l2, Long l3, Integer num4) {
        Intrinsics.checkNotNullParameter(storageLimitMessage, "storageLimitMessage");
        Intrinsics.checkNotNullParameter(storageIcon, "storageIcon");
        Intrinsics.checkNotNullParameter(storageText, "storageText");
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = i;
        this.LIZLLL = num3;
        this.LJ = storageLimitMessage;
        this.LJFF = storageIcon;
        this.LJI = storageText;
        this.LJII = l;
        this.LJIIIIZZ = l2;
        this.LJIIIZ = l3;
        this.LJIIJ = num4;
    }
}
