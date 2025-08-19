package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0uyv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1728860uyv {

    @SerializedName("add")
    public final long LIZ;

    @SerializedName("remove")
    public final long LIZIZ;

    @SerializedName("move")
    public final long LIZJ;

    @SerializedName("change")
    public final long LIZLLL;

    @SerializedName("s_speed")
    public final long LJ;

    @SerializedName("s_alpha")
    public final float LJFF;

    public final Object[] LIZJ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Float.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1728860uyv) {
            return CheckNpe.checkEqual(((C1728860uyv) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OptReadStateConfig:%s,%s,%s,%s,%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public C1728860uyv() {
        this(0L, 60L, 0L, 120L, 0L, 0.4f);
    }

    public C1728860uyv(long j, long j2, long j3, long j4, long j5, float f) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LIZLLL = j4;
        this.LJ = j5;
        this.LJFF = f;
    }
}
