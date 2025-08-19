package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VwB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C818000VwB {

    @SerializedName("enable_recording_guidance")
    public final boolean LIZ;

    @SerializedName("loop_times")
    public final int LIZIZ;

    @SerializedName("sticker_hint_text")
    public final String LIZJ;

    @SerializedName("mv_hint_text")
    public final String LIZLLL;

    @SerializedName("reverse_time_interval")
    public final int LJ;

    @SerializedName("direct_shoot")
    public final boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C818000VwB)) {
            return false;
        }
        C818000VwB c818000VwB = (C818000VwB) obj;
        return this.LIZ == c818000VwB.LIZ && this.LIZIZ == c818000VwB.LIZIZ && Intrinsics.areEqual(this.LIZJ, c818000VwB.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c818000VwB.LIZLLL) && this.LJ == c818000VwB.LJ && this.LJFF == c818000VwB.LJFF;
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LJ) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorGuidanceConfig(enableGuidance=");
        sb.append(this.LIZ);
        sb.append(", playCompleteThreshold=");
        sb.append(this.LIZIZ);
        sb.append(", stickerText=");
        sb.append(this.LIZJ);
        sb.append(", mvText=");
        sb.append(this.LIZLLL);
        sb.append(", internalHours=");
        sb.append(this.LJ);
        sb.append(", nextToRecord=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LJFF;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public C818000VwB() {
        this(false, 1, "", "", 0, false);
    }

    public C818000VwB(boolean z, int i, String str, String str2, int i2, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = i2;
        this.LJFF = z2;
    }
}
