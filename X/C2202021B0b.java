package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1B0b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2202021B0b {

    @SerializedName("cpu_boost_and_block_gc_enable")
    public final boolean LIZ;

    @SerializedName("offline_cache_preload_enable")
    public final boolean LIZIZ;

    @SerializedName("view_preload_enable")
    public final boolean LIZJ;

    @SerializedName("cinema_tab_init_delay_enable")
    public final boolean LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2202021B0b) {
            return CheckNpe.checkEqual(((C2202021B0b) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlayletSingleTabFirstFrameConfig:%s,%s,%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZIZ;
    }

    public final boolean LJ() {
        return this.LIZJ;
    }

    public C2202021B0b() {
        this(false, false, false, false);
    }

    public C2202021B0b(boolean z, boolean z2, boolean z3, boolean z4) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
    }
}
