package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Objects;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jdA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1292530jdA {

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public final Set<String> LIZ;

    @SerializedName("socket_connect_timeout")
    public final long LIZIZ;

    @SerializedName("socket_read_timeout")
    public final long LIZJ;

    @SerializedName("socket_write_timeout")
    public final long LIZLLL;

    @SerializedName("protect_timeout")
    public final long LJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1292530jdA) {
            return CheckNpe.checkEqual(((C1292530jdA) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NetTimeOutExperiment$NetTimeOutConfig:%s,%s,%s,%s,%s", LIZIZ());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final Set<String> LIZJ() {
        return this.LIZ;
    }

    public final long LIZLLL() {
        return this.LJ;
    }

    public final long LJ() {
        return this.LIZJ;
    }

    public final long LJFF() {
        return this.LIZLLL;
    }

    public C1292530jdA() {
        this(SetsKt__SetsKt.emptySet(), 15000L, 15000L, 15000L, 45000L);
    }

    public C1292530jdA(Set<String> pathList, long j, long j2, long j3, long j4) {
        Intrinsics.checkNotNullParameter(pathList, "pathList");
        this.LIZ = pathList;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = j3;
        this.LJ = j4;
    }
}
