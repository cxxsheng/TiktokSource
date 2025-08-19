package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.12Dq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19762312Dq {

    @SerializedName("sticky_message_enable")
    public boolean LIZ;

    @SerializedName("open_memory_cache")
    public boolean LIZIZ;

    @SerializedName("memory_cache_max_count")
    public int LIZJ;

    @SerializedName("open_disk_cache")
    public boolean LIZLLL;

    @SerializedName("disk_cache_max_count")
    public int LJ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19762312Dq) {
            return CheckNpe.checkEqual(((C19762312Dq) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GameWsConfig:%s,%s,%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        return this.LIZLLL;
    }

    public final boolean LJ() {
        return this.LIZIZ;
    }

    public final boolean LJFF() {
        return this.LIZ;
    }

    public C19762312Dq() {
        this(true, true, 10, true, 10);
    }

    public C19762312Dq(boolean z, boolean z2, int i, boolean z3, int i2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = z3;
        this.LJ = i2;
    }
}
