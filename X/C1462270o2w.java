package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o2w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1462270o2w {

    @SerializedName("show_max_count")
    public final int LIZ;

    @SerializedName("initial_time")
    public final long LIZIZ;

    @SerializedName("deadline")
    public final long LIZJ;

    @SerializedName("priority")
    public final int LIZLLL;

    @SerializedName("delay_show")
    public final int LJ;

    @SerializedName("tip_text")
    public final String LJFF;

    public final Object[] LIZLLL() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1462270o2w) {
            return CheckNpe.checkEqual(((C1462270o2w) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BubbleConfig:%s,%s,%s,%s,%s,%s", LIZLLL());
    }

    public final long LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LJ;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LIZLLL;
    }

    public final int LJFF() {
        return this.LIZ;
    }

    public final String LJI() {
        return this.LJFF;
    }

    public C1462270o2w(int i, long j, long j2, int i2, int i3, String tipText) {
        Intrinsics.checkNotNullParameter(tipText, "tipText");
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = tipText;
    }
}
