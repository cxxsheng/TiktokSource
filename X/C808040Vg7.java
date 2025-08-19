package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Vg7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C808040Vg7 {

    @SerializedName("offline_cache_enable")
    public final boolean LIZ;

    @SerializedName("offline_data_available_duration")
    public final long LIZIZ;

    @SerializedName("single_tab_init_delay_enable")
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C808040Vg7) {
            return CheckNpe.checkEqual(((C808040Vg7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlayletCinemaFirstAppearOptStrategy:%s,%s,%s", LIZ());
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public C808040Vg7() {
        this(false, 259200L, false);
    }

    public C808040Vg7(boolean z, long j, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = z2;
    }
}
