package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0yxV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1881740yxV {
    public final int LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1881740yxV) {
            return CheckNpe.checkEqual(((C1881740yxV) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniMusicBeatManager$BeatPoint:%s,%s,%s,%s", LIZ());
    }

    public C1881740yxV(int i, int i2, boolean z, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = z;
        this.LIZLLL = i3;
    }
}
