package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yxY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1881770yxY {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1881770yxY) {
            return CheckNpe.checkEqual(((C1881770yxY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniMusicBeatManager$PackBeatInfo:%s,%s,%s,%s", LIZ());
    }

    public C1881770yxY(String packId, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(packId, "packId");
        this.LIZ = packId;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
    }
}
