package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.19Ce, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21542119Ce {
    public final boolean LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C21542119Ce() {
        this(false, (int) (0 == true ? 1 : 0), 7);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21542119Ce) {
            return CheckNpe.checkEqual(((C21542119Ce) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IRewardAdPendentCallback$CallbackParams:%s,%s,%s", LIZ());
    }

    public /* synthetic */ C21542119Ce(boolean z, int i, int i2) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? 0 : i, false);
    }

    public C21542119Ce(boolean z, int i, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = z2;
    }
}
