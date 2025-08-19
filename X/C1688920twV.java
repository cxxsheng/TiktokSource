package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0twV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1688920twV {

    @SerializedName("pre_time")
    public final long LIZ;

    @SerializedName("panel_open_block_enabled")
    public final boolean LIZIZ;

    @SerializedName("background_block_enabled")
    public final boolean LIZJ;

    @SerializedName("insert_landscape_video_enabled")
    public final boolean LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{Long.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1688920twV) {
            return CheckNpe.checkEqual(((C1688920twV) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LongVideoAutoPlayNextConfig:%s,%s,%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LIZIZ;
    }

    public final long LJ() {
        return this.LIZ;
    }

    public C1688920twV() {
        this(15L, true, true, true);
    }

    public C1688920twV(long j, boolean z, boolean z2, boolean z3) {
        this.LIZ = j;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z3;
    }
}
