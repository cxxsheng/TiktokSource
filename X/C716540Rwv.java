package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Rwv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C716540Rwv {
    public final long LIZ;
    public final long LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C716540Rwv) {
            return CheckNpe.checkEqual(((C716540Rwv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ILyricStickerDependenciesDelegate$MusicPlayInfo:%s,%s,%s", LIZ());
    }

    public C716540Rwv(long j, long j2, boolean z) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = z;
    }
}
