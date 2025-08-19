package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0T7q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C745910T7q {

    @SerializedName("segment_size")
    public final int LIZ;

    @SerializedName("segment_count")
    public final long LIZIZ;

    @SerializedName("enable_segment_opt")
    public final boolean LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C745910T7q) {
            return CheckNpe.checkEqual(((C745910T7q) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ResponseReadSegmentExp$SegmentConfig:%s,%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public C745910T7q() {
        this(8, 2L, false);
    }

    public C745910T7q(int i, long j, boolean z) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = z;
    }
}
