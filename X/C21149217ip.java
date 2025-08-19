package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17ip, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21149217ip {
    public final boolean LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final boolean LIZLLL;
    public final long LJ;
    public final InterfaceC21147417iX LJFF;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Long.valueOf(this.LJ), this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21149217ip) {
            return CheckNpe.checkEqual(((C21149217ip) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NoPasswordConfig:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C21149217ip(boolean z, long j, long j2, boolean z2, long j3, InterfaceC21147417iX fansClubConfig) {
        Intrinsics.checkNotNullParameter(fansClubConfig, "fansClubConfig");
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = z2;
        this.LJ = j3;
        this.LJFF = fansClubConfig;
    }
}
