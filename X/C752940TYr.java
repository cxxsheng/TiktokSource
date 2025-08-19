package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0TYr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C752940TYr {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("min_video_duration_us")
    public final int LIZIZ;

    @SerializedName("ignore_slot_size")
    public final boolean LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C752940TYr) {
            return CheckNpe.checkEqual(((C752940TYr) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TrimVideoVerify$Model:%s,%s,%s", LIZLLL());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C752940TYr() {
        this(false, 600000, true);
    }

    public C752940TYr(boolean z, int i, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = z2;
    }
}
