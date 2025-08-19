package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kFy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1316590kFy {

    @SerializedName("tag")
    public final String LIZ;

    @SerializedName("timestamp")
    public final long LIZIZ;

    @SerializedName("usageMillis")
    public long LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1316590kFy) {
            return CheckNpe.checkEqual(((C1316590kFy) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UsageSession:%s,%s,%s", LIZIZ());
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final long LIZLLL() {
        return this.LIZIZ;
    }

    public final long LJ() {
        return this.LIZJ;
    }

    public C1316590kFy() {
        this("", 0L, 0L);
    }

    public final void LJFF(long j) {
        this.LIZJ = j;
    }

    public static C1316590kFy LIZ(C1316590kFy c1316590kFy) {
        String tag = c1316590kFy.LIZ;
        long j = c1316590kFy.LIZIZ;
        long j2 = c1316590kFy.LIZJ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        return new C1316590kFy(tag, j, j2);
    }

    public C1316590kFy(String tag, long j, long j2) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = tag;
        this.LIZIZ = j;
        this.LIZJ = j2;
    }
}
