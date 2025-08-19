package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xAm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1813090xAm {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    public C1813090xAm() {
        this(false, 31);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1813090xAm) {
            return CheckNpe.checkEqual(((C1813090xAm) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("XRBaseStickerPanel$Config:%s,%s,%s,%s,%s", LIZ());
    }

    public C1813090xAm(boolean z, int i) {
        String enterFrom;
        if ((i & 4) != 0) {
            enterFrom = "";
        } else {
            enterFrom = null;
        }
        z = (i & 8) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = 0;
        this.LIZIZ = 0;
        this.LIZJ = enterFrom;
        this.LIZLLL = z;
        this.LJ = false;
    }
}
