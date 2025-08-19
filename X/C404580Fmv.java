package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Fmv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404580Fmv {

    @SerializedName("digg_time_out")
    public final int LIZ;

    @SerializedName("double_click_record_times")
    public final int LIZIZ;

    @SerializedName("play_icon_anim_duration")
    public final long LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C404580Fmv) {
            return CheckNpe.checkEqual(((C404580Fmv) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DefaultConfig:%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public C404580Fmv() {
        this(0, 0, 100L);
    }

    public C404580Fmv(int i, int i2, long j) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = j;
    }
}
